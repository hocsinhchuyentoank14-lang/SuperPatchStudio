#!/usr/bin/env python3
"""
SuperPatch Studio — APK / XAPK / APKS Bundle Inspector & Preset Validator.

Zero-dependency Python 3.10+ CLI utility to inspect Android application packages
before patching with SuperPatch Studio, verify ZIP archive health, detect ABI
compatibility (preferring arm64-v8a / Universal), and validate JSON presets.
"""

from __future__ import annotations

import argparse
import hashlib
import io
import json
import re
import struct
import sys
import zipfile
from dataclasses import asdict, dataclass, field
from pathlib import Path
from typing import Any

SUPPORTED_META_APPS: dict[str, str] = {
    "com.facebook.katana": "Facebook",
    "com.facebook.orca": "Messenger",
    "com.instagram.android": "Instagram",
    "com.instagram.barcelona": "Threads",
    "com.fbpatcher.android": "SuperPatch Studio",
}

KNOWN_ABIS = ("arm64-v8a", "armeabi-v7a", "x86_64", "x86")

REQUIRED_PRESET_TOP_KEYS = {
    "schemaVersion",
    "targetApp",
    "packageName",
    "preset",
    "deviceProfile",
    "installMode",
    "forceDynamicDexScan",
}


@dataclass
class InspectionReport:
    file_name: str
    file_path: str
    size_bytes: int
    sha256: str
    container_format: str
    zip_integrity_ok: bool
    corrupt_entry: str | None = None
    detected_package: str | None = None
    detected_app_name: str | None = None
    version_name: str | None = None
    version_code: str | None = None
    abis: list[str] = field(default_factory=list)
    dex_count: int = 0
    split_apks: list[str] = field(default_factory=list)
    recommended_install_mode: str = "Standalone APK"
    compatibility_notes: list[str] = field(default_factory=list)


def compute_sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as fh:
        for chunk in iter(lambda: fh.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def _decode_axml_len_utf8(buf: bytes, pos: int) -> tuple[int, int]:
    first = buf[pos]
    if first & 0x80:
        if pos + 1 >= len(buf):
            return 0, pos + 1
        second = buf[pos + 1]
        return ((first & 0x7F) << 8) | second, pos + 2
    return first, pos + 1


def _decode_axml_len_utf16(buf: bytes, pos: int) -> tuple[int, int]:
    if pos + 2 > len(buf):
        return 0, len(buf)
    first = struct.unpack_from("<H", buf, pos)[0]
    if first & 0x8000:
        if pos + 4 > len(buf):
            return 0, len(buf)
        second = struct.unpack_from("<H", buf, pos + 2)[0]
        return ((first & 0x7FFF) << 16) | second, pos + 4
    return first, pos + 2


def parse_axml_manifest(data: bytes) -> tuple[str | None, str | None, str | None, list[str]]:
    """
    Parses Android binary AXML (AndroidManifest.xml) to extract exact
    (package, versionName, versionCode) from the `<manifest>` element, or falls
    back cleanly for plaintext XML test manifests.
    """
    if not data:
        return None, None, None, []

    if data.lstrip().startswith(b"<") or data.lstrip().startswith(b"{"):
        text = data.decode("utf-8", errors="ignore")
        pkg_m = re.search(r'package=["\']([^"\']+)["\']', text)
        ver_m = re.search(r'versionName=["\']([^"\']+)["\']', text)
        vc_m = re.search(r'versionCode=["\']([^"\']+)["\']', text)
        tokens = re.findall(r"[A-Za-z0-9_.+-]{2,}", text)
        return (
            pkg_m.group(1) if pkg_m else None,
            ver_m.group(1) if ver_m else None,
            vc_m.group(1) if vc_m else None,
            tokens,
        )

    strings: list[str] = []
    pkg: str | None = None
    ver_name: str | None = None
    ver_code: str | None = None

    if len(data) >= 36:
        chunk_type, header_size = struct.unpack_from("<HH", data, 0)
        # RES_XML_TYPE == 0x0003
        if chunk_type == 0x0003 and header_size < len(data):
            offset = header_size
            while offset + 8 <= len(data):
                c_type, c_hdr, c_size = struct.unpack_from("<HHI", data, offset)
                if c_size < 8 or offset + c_size > len(data):
                    break

                # RES_STRING_POOL_TYPE == 0x0001
                if c_type == 0x0001 and offset + 28 <= len(data) and not strings:
                    str_count, _, flags, str_start, _ = struct.unpack_from("<IIIII", data, offset + 8)
                    is_utf8 = (flags & 0x100) != 0
                    offsets_base = offset + c_hdr
                    pool_base = offset + str_start
                    for idx in range(min(str_count, 5000)):
                        off_pos = offsets_base + idx * 4
                        if off_pos + 4 > offset + c_size:
                            break
                        rel = struct.unpack_from("<I", data, off_pos)[0]
                        pos = pool_base + rel
                        if pos >= offset + c_size:
                            strings.append("")
                            continue
                        if is_utf8:
                            _, pos = _decode_axml_len_utf8(data, pos)
                            byte_len, pos = _decode_axml_len_utf8(data, pos)
                            strings.append(data[pos : pos + byte_len].decode("utf-8", errors="ignore"))
                        else:
                            char_len, pos = _decode_axml_len_utf16(data, pos)
                            strings.append(data[pos : pos + char_len * 2].decode("utf-16-le", errors="ignore"))

                # RES_XML_START_ELEMENT_TYPE == 0x0102
                elif c_type == 0x0102 and strings and offset + 36 <= len(data):
                    _, name_idx, attr_start, attr_size, attr_count = struct.unpack_from("<iiHHH", data, offset + 16)
                    elem_name = strings[name_idx] if 0 <= name_idx < len(strings) else ""
                    if elem_name == "manifest" and attr_size >= 20:
                        attr_pos = offset + c_hdr + (attr_start - 20 if attr_start >= 20 else 0)
                        for _ in range(min(attr_count, 64)):
                            if attr_pos + 20 > offset + c_size:
                                break
                            _, a_name_idx, a_raw_idx, _, _, a_type, a_data = struct.unpack_from(
                                "<iiiHBBI", data, attr_pos
                            )
                            a_name = strings[a_name_idx] if 0 <= a_name_idx < len(strings) else ""
                            if a_name == "package" and 0 <= a_raw_idx < len(strings):
                                pkg = strings[a_raw_idx]
                            elif a_name == "versionName" and 0 <= a_raw_idx < len(strings):
                                ver_name = strings[a_raw_idx]
                            elif a_name == "versionCode":
                                if a_type in (0x10, 0x11):
                                    ver_code = str(a_data)
                                elif 0 <= a_raw_idx < len(strings):
                                    ver_code = strings[a_raw_idx]
                            attr_pos += attr_size
                        if pkg:
                            break

                offset += c_size

    if not strings:
        utf16_text = data.decode("utf-16-le", errors="ignore")
        utf8_text = data.decode("utf-8", errors="ignore")
        strings = re.findall(r"[A-Za-z0-9_.+-]{3,}", utf8_text) + re.findall(
            r"[A-Za-z0-9_.+-]{3,}", utf16_text
        )

    if pkg is None:
        pkg, fallback_ver = _detect_package_and_version_from_strings(strings)
        ver_name = ver_name or fallback_ver

    return pkg, ver_name, ver_code, strings


def extract_axml_strings(data: bytes) -> list[str]:
    """Convenience helper returning the decoded string pool entries from AXML."""
    _, _, _, strings = parse_axml_manifest(data)
    return strings


def _detect_package_and_version_from_strings(strings: list[str]) -> tuple[str | None, str | None]:
    pkg: str | None = None
    ver: str | None = None
    for s in strings:
        if s in SUPPORTED_META_APPS:
            pkg = s
            break
    if pkg is None:
        for s in strings:
            for known in SUPPORTED_META_APPS:
                if known in s:
                    pkg = known
                    break
            if pkg:
                break

    version_pat = re.compile(r"^\d+(?:\.\d+){1,4}$")
    for s in strings:
        if version_pat.match(s) and not s.startswith("0."):
            ver = s
            break
    return pkg, ver


def _scan_apk_zip_members(
    zf: zipfile.ZipFile,
) -> tuple[set[str], int, str | None, str | None, str | None]:
    abis: set[str] = set()
    dex_count = 0
    pkg: str | None = None
    ver: str | None = None
    ver_code: str | None = None

    for name in zf.namelist():
        if name.startswith("lib/"):
            parts = name.split("/")
            if len(parts) >= 2 and parts[1] in KNOWN_ABIS:
                abis.add(parts[1])
        if "/" not in name and re.fullmatch(r"classes\d*\.dex", name):
            dex_count += 1
        if name == "AndroidManifest.xml":
            try:
                raw_manifest = zf.read(name)
                pkg, ver, ver_code, _ = parse_axml_manifest(raw_manifest)
            except Exception:
                pass
    return abis, dex_count, pkg, ver, ver_code


def inspect_bundle(path: Path) -> InspectionReport:
    if not path.is_file():
        raise FileNotFoundError(f"File not found: {path}")

    size_bytes = path.stat().st_size
    sha256 = compute_sha256(path)
    ext = path.suffix.lower()

    if not zipfile.is_zipfile(path):
        raise ValueError(f"Not a valid APK/ZIP archive: {path}")

    abis: set[str] = set()
    dex_count = 0
    split_apks: list[str] = []
    detected_pkg: str | None = None
    version_name: str | None = None
    version_code: str | None = None
    container_format = "STANDALONE_APK"
    corrupt_entry: str | None = None

    with zipfile.ZipFile(path, "r") as outer:
        corrupt_entry = outer.testzip()
        names = set(outer.namelist())
        top_level_splits = sorted(n for n in names if "/" not in n and n.lower().endswith(".apk"))

        if "AndroidManifest.xml" in names:
            container_format = "STANDALONE_APK"
            abis, dex_count, detected_pkg, version_name, version_code = _scan_apk_zip_members(outer)
        elif "manifest.json" in names or ext == ".xapk":
            container_format = "SPLIT_XAPK"
            split_apks = sorted(n for n in names if n.lower().endswith(".apk"))
            if "manifest.json" in names:
                try:
                    manifest = json.loads(outer.read("manifest.json").decode("utf-8"))
                    detected_pkg = manifest.get("package_name") or detected_pkg
                    version_name = manifest.get("version_name") or version_name
                    vc = manifest.get("version_code")
                    if vc is not None:
                        version_code = str(vc)
                    for sp in manifest.get("split_apks", []):
                        fid = str(sp.get("id", ""))
                        for abi in KNOWN_ABIS:
                            if abi.replace("-", "_") in fid or abi in fid:
                                abis.add(abi)
                except Exception:
                    pass
        else:
            container_format = "SPLIT_APKS"
            split_apks = top_level_splits or sorted(n for n in names if n.lower().endswith(".apk"))

        if container_format != "STANDALONE_APK":
            for sp_name in split_apks:
                for abi in KNOWN_ABIS:
                    if abi.replace("-", "_") in sp_name or abi in sp_name:
                        abis.add(abi)
                try:
                    inner_bytes = outer.read(sp_name)
                    with zipfile.ZipFile(io.BytesIO(inner_bytes), "r") as inner:
                        s_abis, s_dex, s_pkg, s_ver, s_vc = _scan_apk_zip_members(inner)
                        abis.update(s_abis)
                        dex_count += s_dex
                        if not detected_pkg and s_pkg:
                            detected_pkg = s_pkg
                        if not version_name and s_ver:
                            version_name = s_ver
                        if not version_code and s_vc:
                            version_code = s_vc
                except Exception:
                    pass

    sorted_abis = sorted(abis)
    app_name = SUPPORTED_META_APPS.get(detected_pkg) if detected_pkg else None
    notes: list[str] = []

    if corrupt_entry:
        notes.append(f"Archive CRC check failed on entry: {corrupt_entry}")
    else:
        notes.append("ZIP structure & CRC checksums verified cleanly.")

    if "arm64-v8a" in abis:
        notes.append("Contains 64-bit arm64-v8a native libraries (recommended).")
    elif abis == {"armeabi-v7a"}:
        notes.append("Warning: 32-bit armeabi-v7a only — prefer arm64-v8a or Universal builds.")
    elif not abis and container_format == "STANDALONE_APK":
        notes.append("Pure bytecode / ABI-agnostic package (Universal).")

    if container_format == "STANDALONE_APK":
        rec_mode = "Standalone APK (or Root Mount if preserving Play Store signature)"
    elif container_format == "SPLIT_XAPK":
        rec_mode = "Split .xapk / Standalone APK"
    else:
        rec_mode = "Split .apks / Standalone APK"

    if detected_pkg == "com.fbpatcher.android":
        notes.append("Identified official SuperPatch Studio installer package.")
    elif detected_pkg in SUPPORTED_META_APPS:
        notes.append(f"Supported Meta target app detected: {app_name} ({detected_pkg}).")
    else:
        notes.append("Package is not one of the 4 Meta target apps or manifest metadata was stripped.")

    return InspectionReport(
        file_name=path.name,
        file_path=str(path),
        size_bytes=size_bytes,
        sha256=sha256,
        container_format=container_format,
        zip_integrity_ok=corrupt_entry is None,
        corrupt_entry=corrupt_entry,
        detected_package=detected_pkg,
        detected_app_name=app_name,
        version_name=version_name,
        version_code=version_code,
        abis=sorted_abis,
        dex_count=dex_count,
        split_apks=split_apks,
        recommended_install_mode=rec_mode,
        compatibility_notes=notes,
    )


def validate_preset_file(path: Path) -> tuple[bool, list[str]]:
    errors: list[str] = []
    try:
        data: Any = json.loads(path.read_text(encoding="utf-8"))
    except Exception as exc:
        return False, [f"Invalid JSON ({exc})"]

    if not isinstance(data, dict):
        return False, ["Root JSON value must be an object."]

    missing = sorted(k for k in REQUIRED_PRESET_TOP_KEYS if k not in data)
    if missing:
        errors.append(f"Missing required keys: {', '.join(missing)}")

    pkg = data.get("packageName")
    if pkg not in {"com.facebook.katana", "com.facebook.orca", "com.instagram.android", "com.instagram.barcelona"}:
        errors.append(f"Unexpected packageName: {pkg!r}")

    if data.get("forceDynamicDexScan") is not True:
        errors.append("Recommended v2.0.10 default requires forceDynamicDexScan = true.")

    return len(errors) == 0, errors


def _format_size(num_bytes: int) -> str:
    mb = num_bytes / (1024 * 1024)
    return f"{mb:.2f} MB ({num_bytes:,} bytes)"


def _print_human_report(rep: InspectionReport) -> None:
    print("┌──────────────────────────────────────────────────────────────────────┐")
    print(f"│ SuperPatch Studio Bundle Inspector  •  {rep.file_name:<29.29} │")
    print("├──────────────────────────────────────────────────────────────────────┤")
    print(f"│ Format        : {rep.container_format}")
    print(f"│ Size          : {_format_size(rep.size_bytes)}")
    print(f"│ SHA-256       : {rep.sha256}")
    print(f"│ ZIP Health    : {'OK' if rep.zip_integrity_ok else f'CORRUPT ({rep.corrupt_entry})'}")
    pkg_disp = f"{rep.detected_app_name} ({rep.detected_package})" if rep.detected_app_name else (rep.detected_package or "Unknown")
    print(f"│ Detected App  : {pkg_disp}")
    if rep.version_name or rep.version_code:
        print(f"│ Version       : {rep.version_name or '?'} (code: {rep.version_code or '?'})")
    print(f"│ ABIs          : {', '.join(rep.abis) if rep.abis else 'None / Universal'}")
    print(f"│ DEX Files     : {rep.dex_count}")
    if rep.split_apks:
        print(f"│ Split APKs    : {len(rep.split_apks)} ({', '.join(rep.split_apks[:5])}{'...' if len(rep.split_apks) > 5 else ''})")
    print(f"│ Recommended   : {rep.recommended_install_mode}")
    print("├──────────────────────────────────────────────────────────────────────┤")
    for note in rep.compatibility_notes:
        print(f"│ • {note}")
    print("└──────────────────────────────────────────────────────────────────────┘")


def build_arg_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(
        prog="apk_inspector.py",
        description="Inspect .apk/.xapk/.apks bundles or validate SuperPatch Studio preset JSON files.",
    )
    parser.add_argument("target", nargs="?", help="Path to an .apk, .xapk, .apks, or .zip file.")
    parser.add_argument("--json", action="store_true", help="Output inspection report as JSON.")
    parser.add_argument(
        "--validate-presets",
        metavar="PATH",
        help="Validate a preset JSON file or directory containing *.json presets.",
    )
    return parser


def main(argv: list[str] | None = None) -> int:
    parser = build_arg_parser()
    args = parser.parse_args(argv)

    if args.validate_presets:
        target = Path(args.validate_presets)
        files = sorted(target.glob("*.json")) if target.is_dir() else [target]
        if not files:
            print(f"No JSON preset files found at {target}", file=sys.stderr)
            return 2
        all_ok = True
        for f in files:
            ok, errs = validate_preset_file(f)
            status = "PASS" if ok else "FAIL"
            print(f"[{status}] {f.name}")
            for e in errs:
                print(f"       - {e}")
            all_ok = all_ok and ok
        return 0 if all_ok else 1

    if not args.target:
        parser.print_help()
        return 2

    try:
        report = inspect_bundle(Path(args.target))
    except Exception as exc:
        if args.json:
            print(json.dumps({"error": str(exc)}, indent=2))
        else:
            print(f"Error: {exc}", file=sys.stderr)
        return 1

    if args.json:
        print(json.dumps(asdict(report), indent=2, ensure_ascii=False))
    else:
        _print_human_report(report)
    return 0 if report.zip_integrity_ok else 1


if __name__ == "__main__":
    raise SystemExit(main())
