<div align="center">
  <img src="docs/images/logo_superpatch_s.svg" width="96" alt="SuperPatch Studio Logo" />
  <h1>SuperPatch Studio</h1>
  <p><strong>Biến 4 ứng dụng Meta thành trải nghiệm Tablet &amp; Foldable đích thực ngay trên Android</strong></p>

  <p>
    <a href="README.md"><img src="https://img.shields.io/badge/🇻🇳_Tiếng_Việt-Active-1877F2?style=for-the-badge" alt="Tiếng Việt" /></a>
    <a href="README.en.md"><img src="https://img.shields.io/badge/🇬🇧_English-Read_in_English-1E2636?style=for-the-badge" alt="English" /></a>
  </p>

  <p>
    <a href="https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest">
      <img src="https://img.shields.io/badge/Phiên_bản-v2.0.15-1877F2?style=flat-square&logo=android&logoColor=white" alt="Version v2.0.15" />
    </a>
    <img src="https://img.shields.io/badge/Android-8.0%2B_(API_26%2B)-22C55E?style=flat-square" alt="Android 8.0+" />
    <img src="https://img.shields.io/badge/UI-Kotlin_%2B_Jetpack_Compose-7C3AED?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin + Jetpack Compose" />
    <img src="https://img.shields.io/badge/Hỗ_trợ-4_Ứng_dụng_Meta-EC4899?style=flat-square" alt="4 Meta Apps" />
    <a href="LICENSE">
      <img src="https://img.shields.io/badge/License-MIT_(Public_Code)-64748B?style=flat-square" alt="MIT License" />
    </a>
  </p>

  <p>
    <a href="https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest">
      <img src="https://img.shields.io/badge/⬇️_TẢI_XUỐNG_APK_v2.0.15_(CHÍNH_THỨC)-1877F2?style=for-the-badge" alt="Download SuperPatch Studio v2.0.15 APK" />
    </a>
  </p>

  <br />
  <img src="docs/images/hero_banner.jpg" width="100%" alt="SuperPatch Studio — 4 Meta Apps Tablet Experience Banner" />
</div>

---

## ✨ Điểm nổi bật ở bản phát hành v2.0.15

> [!IMPORTANT]
> **Sửa triệt để lỗi bấm "Đang cài đặt..." rồi tự biến mất trên Honor Pad (MagicOS) &amp; các máy Android 13–16:**
> - **Bộ cài đặt kép thông minh (`FileProvider` + `ACTION_VIEW` mặc định cho Standalone APK)**: Mở thẳng trình cài đặt gốc của máy (Honor MagicOS / Huawei EMUI / Xiaomi HyperOS / OPPO ColorOS) ngay lập tức thay vì ép qua `PackageInstaller.Session`, đồng thời giữ chế độ **Session dự phòng** đã gia cố (dọn session cũ, chống chặn BAL Android 14–16, khóa double-tap).
> - **Phát hiện xung đột chữ ký &amp; hạ phiên bản TRƯỚC khi cài + Gỡ bản gốc 1 chạm**: Tự kiểm tra chứng chỉ ký của app đang có sẵn trên máy — nếu là bản gốc Play Store / bản hệ thống, hiển thị cảnh báo rõ ràng ngay trong bảng tiến trình kèm nút **Gỡ bản gốc trước** (`ACTION_DELETE`) và tự chuyển sang sẵn sàng cài ngay khi quay lại.
> - **Hiển thị trực tiếp trạng thái &amp; mã lỗi cài đặt ngay trong bảng tiến trình**: Không còn bị che phía sau `ModalBottomSheet`; giải mã chi tiết `CONFLICT` (kèm nhắc kiểm tra **Ứng dụng kép / App Twin** trên Honor), `ABORTED`, `BLOCKED`, `INCOMPATIBLE`, `STORAGE` + nút **Mở ứng dụng** sau khi cài xong, và giữ `resources.arsc` không nén chuẩn Android 11–16.
> - **Kế thừa trọn vẹn `v2.0.14` &amp; `v2.0.13`**: Preset **`Tablet Mini (8–9")`** (OPPO Pad Mini 8.8", Legion Y700), nguồn tải **APKCombo**, sửa lỗi tràn thanh ghi `v16+` trên **Facebook 590.1+**, và **Tự cập nhật công khai không cần Token**.

---

## 🎨 Giao diện 4 ứng dụng Meta trên Tablet &amp; Foldable

<div align="center">
  <img src="docs/images/tablet_4apps_showcase.jpg" width="100%" alt="4 Meta Apps Tablet Showcase — Facebook, Messenger, Instagram, Threads" />
  <p><em>Bố cục máy tính bảng tối ưu cho Facebook, Messenger, Instagram và Threads sau khi tùy biến qua SuperPatch Studio.</em></p>
</div>

| Ứng dụng | Gói hệ thống | Các nâng cấp giao diện &amp; trải nghiệm nổi bật |
| :--- | :--- | :--- |
| **Facebook Tablet** | `com.facebook.katana` | • Kích hoạt bố cục Tablet &amp; Navigation Rail trái chuẩn màn hình lớn.<br>• **Messenger Side-Sheet** gắn bên phải kèm thanh kéo co giãn độ rộng mượt mà, không ép tải app Messenger rời.<br>• Bảng **Story mở rộng** toàn bề ngang + thanh **Newpost không viền** hòa nền.<br>• **Popup Chia sẻ Flat đáy giọt nước**, Search gọn, Composer gọn không mất nút Đăng, Post Viewer gọn.<br>• Nhấn **`Enter`** gửi ngay trong Messenger Side-Sheet (`Shift + Enter` xuống dòng). |
| **Messenger 2-Pane** | `com.facebook.orca` | • Chia đôi **2 cột Master-Detail (35% / 65%)**: danh sách chat trái + khung hội thoại phải.<br>• Tô sáng hội thoại đang mở, mở khóa xoay ngang mọi màn hình, Smart Split-Pane IME Inset.<br>• Nhấn giữ thanh tab dưới **550ms** để mở menu tinh chỉnh trực tiếp ngay trong app.<br>• Nhấn **`Enter`** gửi tin nhắn tương thích Gboard / Laban Key / Samsung Keyboard. |
| **Instagram Tablet** | `com.instagram.android` | • Mở khóa **Navigation Rail trái**, tinh chỉnh DPI Scale và lưới Explore **5 cột ngang / 4 cột dọc**.<br>• **Khung Direct Chat cố định bên phải** (thu/mở linh hoạt từ 840dp), giữ khung **Reels &amp; Stories 9:16** cân đối.<br>• Hỗ trợ nhấn **`Enter`** gửi tin nhắn ngay trong khung Direct. |
| **Threads Tablet** | `com.instagram.barcelona` | • Mở khóa Navigation Rail trái và căn giữa luồng bài viết Threads chuẩn tablet.<br>• **Compact Sheets** giới hạn bề rộng popup trả lời / chia sẻ gọn gàng thay vì kéo tràn toàn màn hình.<br>• Tích hợp **Pre-IME Enter-to-Send** trực tiếp cho khung chat Threads DM. |

---

## 🛠️ Không gian làm việc Studio Material 3

<div align="center">
  <img src="docs/images/studio_workspace_preview.jpg" width="100%" alt="SuperPatch Studio Material 3 Workspace & Live Wireframe Preview" />
  <p><em>Giao diện SuperPatch Studio với Material 3 Dark Obsidian, 1-Tap Presets và Live Wireframe Preview theo thời gian thực.</em></p>
</div>

- **Live Wireframe Preview trực tiếp**: Kéo slider chỉnh độ rộng Feed (`420–900dp`), Side-Sheet (`260–520dp`), tỷ lệ chia 2 cột hay lưới Explore — bản vẽ wireframe thay đổi tỷ lệ tức thì.
- **Preset 1 chạm thông minh**: Chọn nhanh **Tablet Tối Ưu**, **Gọn Phẳng**, **Galaxy Z Fold7**, hoặc **Tùy chỉnh** sâu từng thông số.
- **Hồ sơ thiết bị linh hoạt**: Hỗ trợ giả lập **Galaxy Tab S10 Ultra**, **Galaxy Z Fold7**, hoặc **Giữ nguyên gốc**.
- **Tìm nguồn tải &amp; Keystore tích hợp**: Tích hợp mini browser **Find App Sources** (ưu tiên bản `arm64-v8a` / Universal), quản lý **Keystore PKCS#12** (Xuất / Nhập `.p12`) giúp cài đè cập nhật không cần gỡ app, cùng giao diện **Tiếng Việt / English** và **Tối / Sáng / Tự động**.

---

## ⌨️ Bàn phím cứng &amp; 4 chế độ Đóng gói linh hoạt

<div align="center">
  <img src="docs/images/enter_to_send_and_modes.jpg" width="100%" alt="Hardware Keyboard Enter-to-Send & Dynamic DEX Scanning with 4 Install Modes" />
  <p><em>Trái: Gửi tin nhắn nhanh bằng phím Enter trên bàn phím cứng • Phải: Quét DEX động kết nối 4 chế độ cài đặt APK / XAPK / APKS / ROOT.</em></p>
</div>

### 1. Quy tắc phím tắt trên bàn phím cứng (Hardware Keyboard)

| Thao tác phím | Ô Chat / Direct / Side-Sheet | Ô Đăng bài / Bình luận / Tìm kiếm |
| :--- | :--- | :--- |
| **`Enter`** | 🚀 **Gửi tin nhắn ngay** (chống gửi đúp 200ms) | ↩️ Xuống dòng / Tìm kiếm bình thường |
| **`Shift + Enter`** | ↩️ **Xuống dòng** | ↩️ Xuống dòng |
| Bàn phím ảo (không gắn bàn phím cứng) | ↩️ Giữ nguyên hành vi gốc | ↩️ Giữ nguyên hành vi gốc |

### 2. Bốn chế độ Đóng gói &amp; Cài đặt

| Chế độ | Mô tả nhanh | Phù hợp cho |
| :--- | :--- | :--- |
| **Standalone APK** | Gộp mọi split thành 1 file `.apk` duy nhất đã ký tên. | Cài đặt trực tiếp đơn giản trên mọi máy không root. |
| **Split `.xapk`** | Giữ nguyên cấu trúc Split APKs + `manifest.json`. | Cài nhanh bằng SAI / XAPK / APKM Installer. |
| **Split `.apks`** | Xuất gói `.apks` chuẩn Android Split Installer. | Người dùng quen quản lý split bằng SAI / AntiSplit. |
| **Root Mount (`su`)** | Bind mount trực tiếp qua Magisk / KernelSU. | Thiết bị đã root — **giữ nguyên chữ ký Play Store gốc** và dữ liệu hiện có. |

---

## 🔄 Quy trình hoạt động

```mermaid
flowchart LR
    A["1. Chọn nguồn<br/>App trên máy / APK / XAPK / APKS"] --> B["2. Thiết lập Studio<br/>Preset 1 chạm &amp; Wireframe Preview"]
    B --> C["3. Quét DEX động<br/>(Tự dò cấu trúc mọi phiên bản)"]
    C --> D["4. Đóng gói / Mount<br/>APK • XAPK • APKS • Root"]
    D --> E["5. Trải nghiệm Tablet<br/>2 cột • Side-Sheet • Enter-to-Send"]
```

---

## 📥 Tải xuống &amp; Hướng dẫn nhanh (v2.0.15)

### Bước 1 — Tải file cài đặt chính thức
Tải trực tiếp **`SuperPatchStudio_v2.0.15.apk`** tại trang phát hành công khai:

👉 **[GitHub Releases — SuperPatch Studio v2.0.15](https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest)**

Kiểm tra toàn vẹn file tải về bằng **SHA-256**:

```bash
sha256sum -c SuperPatchStudio_v2.0.15.apk.sha256
# Giá trị chuẩn:
# 540c00418c266e015ac6c6c2ab39a4c5e2536beb47503f18ffc298d18a936dd9  SuperPatchStudio_v2.0.15.apk
```

### Bước 2 — Patch ứng dụng chỉ với 4 thao tác
1. Cài đặt và mở **SuperPatch Studio** (Android 8.0+ / API 26+).
2. Chọn ứng dụng mục tiêu trên thanh điều hướng (**Facebook**, **Messenger**, **Instagram** hoặc **Threads**), rồi chọn nguồn từ **App đã cài** hoặc file **`.apk` / `.xapk` / `.apks`** (nên dùng gói `arm64-v8a` hoặc `Universal`).
3. Chọn **Preset 1 chạm** phù hợp (**Tablet Tối Ưu**, **Tablet Mini (8–9")**, **Gọn Phẳng** hoặc **Z Fold**) và tùy chỉnh thêm trong **Live Wireframe Preview** nếu muốn.
4. Nhấn **BẮT ĐẦU PATCH**, sau đó chọn **Cài đặt ngay** (hoặc **Root Mount** nếu máy đã root).

---

## 🧩 Khám phá Public Code đơn giản (`public` branch)

Nhánh công khai này cung cấp bộ tài liệu, cấu hình preset chuẩn hóa, mã nguồn mẫu Jetpack Compose UI và công cụ dòng lệnh nhẹ để cộng đồng kiểm tra trước khi patch:

```text
SuperPatchStudio/
├── README.md                           # Trang giới thiệu chính (Tiếng Việt)
├── README.en.md                        # English Showcase README
├── LICENSE                             # Giấy phép MIT cho phần mã công khai
├── docs/
│   ├── ARCHITECTURE.md                 # Tài liệu kiến trúc tổng quan & nguyên lý
│   └── images/                         # Bộ ảnh minh họa & logo vector SVG
├── presets/                            # 4 file cấu hình JSON chuẩn v2.0.15
│   ├── facebook_tablet_optimal.json
│   ├── messenger_two_pane.json
│   ├── instagram_large_screen.json
│   └── threads_tablet.json
├── samples/android-compose/            # Mã nguồn mẫu Compose UI & Data Models
│   ├── README.md
│   ├── PatchConfigModels.kt
│   ├── StudioThemeSample.kt
│   └── TabletWireframePreview.kt
└── tools/                              # Công cụ kiểm tra gói APK/XAPK/APKS (Python 3)
    ├── apk_inspector.py
    └── test_apk_inspector.py
```

### Chạy nhanh công cụ kiểm tra gói APK / Preset

Công cụ [`tools/apk_inspector.py`](tools/apk_inspector.py) chạy hoàn toàn bằng Python chuẩn (không cần cài thư viện ngoài):

```bash
# Kiểm tra gói APK / XAPK / APKS (xem định dạng, SHA-256, ABI, DEX, toàn vẹn ZIP)
python3 tools/apk_inspector.py path/to/app_bundle.xapk

# Xuất kết quả JSON phục vụ tự động hóa
python3 tools/apk_inspector.py --json SuperPatchStudio_v2.0.15.apk

# Kiểm tra hợp lệ toàn bộ file preset trong thư mục presets/
python3 tools/apk_inspector.py --validate-presets presets/

# Chạy bộ unit test
python3 -m unittest discover -s tools -v
```

> [!NOTE]
> **Minh bạch phạm vi mã nguồn:** Nhánh công khai này chứa trang giới thiệu, bản phát hành `.apk` chính thức đã kiểm tra chữ ký, cấu hình preset JSON, mã nguồn mẫu Jetpack Compose UI và công cụ kiểm tra APK/XAPK/APKS. Phần lõi phân tích &amp; can thiệp bytecode nội bộ được lưu trữ riêng để đảm bảo tính ổn định và bảo mật phát hành.
