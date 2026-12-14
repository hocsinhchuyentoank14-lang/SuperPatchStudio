#!/usr/bin/env python3
"""Unit tests for tools/apk_inspector.py."""

from __future__ import annotations

import io
import json
import sys
import tempfile
import unittest
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import apk_inspector as inspector  # noqa: E402


def _make_apk_bytes(package_name: str, version_name: str = "589.0.0.103.55", abi: str = "arm64-v8a", dex_count: int = 2) -> bytes:
    buf = io.BytesIO()
    with zipfile.ZipFile(buf, "w") as zf:
        zf.writestr(
            "AndroidManifest.xml",
            f'<manifest package="{package_name}" android:versionName="{version_name}" />',
        )
        zf.writestr(f"lib/{abi}/libdummy.so", b"\x7fELF")
        for i in range(dex_count):
            name = "classes.dex" if i == 0 else f"classes{i + 1}.dex"
            zf.writestr(name, b"dex\n035\x00")
    return buf.getvalue()


class ApkInspectorTests(unittest.TestCase):
    def test_standalone_apk_detection(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apk_path = Path(tmp) / "facebook.apk"
            apk_path.write_bytes(_make_apk_bytes("com.facebook.katana", abi="arm64-v8a", dex_count=3))

            report = inspector.inspect_bundle(apk_path)
            self.assertEqual(report.container_format, "STANDALONE_APK")
            self.assertTrue(report.zip_integrity_ok)
            self.assertEqual(report.detected_package, "com.facebook.katana")
            self.assertEqual(report.detected_app_name, "Facebook")
            self.assertEqual(report.abis, ["arm64-v8a"])
            self.assertEqual(report.dex_count, 3)

    def test_xapk_bundle_detection(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            xapk_path = Path(tmp) / "messenger.xapk"
            manifest = {
                "xapk_version": 2,
                "package_name": "com.facebook.orca",
                "version_name": "490.0.0.60.109",
                "version_code": "490000109",
                "split_apks": [
                    {"file": "com.facebook.orca.apk", "id": "base"},
                    {"file": "config.arm64_v8a.apk", "id": "config.arm64_v8a"},
                ],
            }
            with zipfile.ZipFile(xapk_path, "w") as zf:
                zf.writestr("manifest.json", json.dumps(manifest))
                zf.writestr("com.facebook.orca.apk", _make_apk_bytes("com.facebook.orca", "490.0.0.60.109"))
                zf.writestr("config.arm64_v8a.apk", _make_apk_bytes("com.facebook.orca", abi="arm64-v8a", dex_count=0))

            report = inspector.inspect_bundle(xapk_path)
            self.assertEqual(report.container_format, "SPLIT_XAPK")
            self.assertTrue(report.zip_integrity_ok)
            self.assertEqual(report.detected_package, "com.facebook.orca")
            self.assertEqual(report.detected_app_name, "Messenger")
            self.assertEqual(report.version_code, "490000109")
            self.assertIn("arm64-v8a", report.abis)
            self.assertEqual(len(report.split_apks), 2)

    def test_apks_split_bundle_detection(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apks_path = Path(tmp) / "threads.apks"
            with zipfile.ZipFile(apks_path, "w") as zf:
                zf.writestr("base-master.apk", _make_apk_bytes("com.instagram.barcelona", "360.0.0.40.100", dex_count=1))
                zf.writestr("base-arm64_v8a.apk", _make_apk_bytes("com.instagram.barcelona", abi="arm64-v8a", dex_count=0))

            report = inspector.inspect_bundle(apks_path)
            self.assertEqual(report.container_format, "SPLIT_APKS")
            self.assertEqual(report.detected_package, "com.instagram.barcelona")
            self.assertEqual(report.detected_app_name, "Threads")
            self.assertEqual(report.abis, ["arm64-v8a"])

    def test_cli_json_and_invalid_archive(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            bad = Path(tmp) / "broken.apk"
            bad.write_bytes(b"not a zip archive")
            rc = inspector.main(["--json", str(bad)])
            self.assertEqual(rc, 1)

            good = Path(tmp) / "ig.apk"
            good.write_bytes(_make_apk_bytes("com.instagram.android", "355.0.0.46.103", dex_count=2))
            rc_good = inspector.main(["--json", str(good)])
            self.assertEqual(rc_good, 0)

    def test_validate_repository_presets(self) -> None:
        presets_dir = Path(__file__).resolve().parent.parent / "presets"
        self.assertTrue(presets_dir.is_dir())
        rc = inspector.main(["--validate-presets", str(presets_dir)])
        self.assertEqual(rc, 0)

    def test_standalone_apk_with_nested_asset_apks(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apk_path = Path(tmp) / "studio.apk"
            buf = io.BytesIO()
            with zipfile.ZipFile(buf, "w") as zf:
                zf.writestr(
                    "AndroidManifest.xml",
                    '<manifest package="com.fbpatcher.android" android:versionName="2.0.10" android:versionCode="2018" />',
                )
                zf.writestr("classes.dex", b"dex\n035\x00")
                zf.writestr("frameworks/android/android-35.apk", b"PKstub")
            apk_path.write_bytes(buf.getvalue())

            report = inspector.inspect_bundle(apk_path)
            self.assertEqual(report.container_format, "STANDALONE_APK")
            self.assertEqual(report.detected_package, "com.fbpatcher.android")
            self.assertEqual(report.version_name, "2.0.10")
            self.assertEqual(report.version_code, "2018")
            self.assertEqual(report.split_apks, [])


if __name__ == "__main__":
    unittest.main()
