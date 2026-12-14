# Kiến trúc & Nguyên lý hoạt động — SuperPatch Studio

Tài liệu này mô tả bức tranh kiến trúc tổng quan, cấu hình hồ sơ thiết bị, 4 chế độ đóng gói và cơ chế **Nhấn Enter để gửi tin nhắn (Hardware Keyboard Enter-to-Send)** của **SuperPatch Studio v2.0.10** ở cấp độ khái niệm công khai.

---

## 1. Kiến trúc tổng thể (Modular 4-App Studio)

```mermaid
flowchart LR
    Src["Nguồn đầu vào<br/>App đã cài / APK / XAPK / APKS / Source Finder"]
    UI["SuperPatch Studio UI<br/>Presets • Hồ sơ thiết bị • Live Wireframe"]
    Scan["Quét DEX động mặc định<br/>(Dynamic DEX Scanner — v2.0.10)"]
    Mod["Tùy biến bố cục & Nhập liệu<br/>Tablet UI • Side-Sheet • Enter-to-Send"]
    Out["4 Chế độ Xuất / Cài đặt<br/>Standalone APK • Split .XAPK • Split .APKS • Root Mount"]

    Src --> UI --> Scan --> Mod --> Out
```

---

## 2. Ma trận Hồ sơ thiết bị (Device Profiles)

| Hồ sơ (`DeviceProfile`) | Định danh mục tiêu | Mục đích thiết kế |
| :--- | :--- | :--- |
| **`TAB_S10_ULTRA`** | Samsung Galaxy Tab S10 Ultra | Kích hoạt giao diện máy tính bảng màn hình lớn (≥ 840dp), mở Side-Sheet mặc định, tối đa hóa số cột Explore và Navigation Rail trái. |
| **`Z_FOLD7`** | Samsung Galaxy Z Fold7 | Tối ưu cho màn hình gập tỷ lệ vuông (~1:1), điều chỉnh breakpoint Side-Sheet 640dp, giữ thanh Feed cân đối và đóng/mở linh hoạt khi gập. |
| **`NONE`** | Giữ nguyên gốc thiết bị | Không thay đổi danh tính phần cứng hệ thống, chỉ áp dụng các điều chỉnh giao diện và bàn phím cứng. |

---

## 3. Ma trận 4 chế độ đóng gói & Cài đặt

| Chế độ | Định dạng đầu ra | Cần Root? | Lưu ý sử dụng |
| :--- | :--- | :---: | :--- |
| **`STANDALONE_APK`** | 1 file `.apk` đã ký | Không | Hợp nhất mọi split APK + thư viện ABI thành một file duy nhất, cài đặt trực tiếp không cần app phụ trợ. |
| **`SPLIT_XAPK`** | Gói `.xapk` có metadata | Không | Giữ nguyên cấu trúc Split APKs + `manifest.json`, tương thích cài nhanh qua SAI / APKM Installer. |
| **`SPLIT_APKS`** | Gói `.apks` | Không | Đóng gói chuẩn Android Split Installer / AntiSplit. |
| **`ROOT_MOUNT`** | Mount trực tiếp qua `su` | Có (Magisk / KernelSU) | Bind mount trực tiếp lên bản Play Store gốc mà **không làm mất chữ ký gốc** hay dữ liệu đăng nhập hiện có. |

---

## 4. Cơ chế Quét DEX động mặc định (`forceDynamicDexScan = true`)

Từ **v2.0.10**, chế độ **Ép quét DEX động** được bật **MẶC ĐỊNH** cho cả 4 ứng dụng (`Facebook`, `Messenger`, `Instagram`, `Threads`):
- Thay vì phụ thuộc cứng vào tên lớp/phương thức bị làm rối (obfuscated) của một phiên bản cố định, công cụ phân tích chữ ký cấu trúc (fingerprint) trực tiếp trong các file `classes*.dex`.
- Cho phép hỗ trợ mượt mà các bản cập nhật ứng dụng mới hơn hoặc các biến thể theo vùng/kiến trúc (`arm64-v8a` / Universal).

---

## 5. Bàn phím cứng: Nhấn Enter để gửi tin nhắn (Multi-Layer IME Safe)

Được tái thiết kế toàn diện ở v2.0.10 để tương thích với các bộ gõ phổ biến (**Gboard**, **Laban Key**, **Samsung Keyboard**, **ColorOS Keyboard**) ngay cả khi bàn phím ảo mini đang hiển thị cùng lúc với bàn phím cứng (Bluetooth / Book Cover Keyboard / Dock):

| Tình huống sử dụng | Hành vi trên cả 4 app |
| :--- | :--- |
| Gắn bàn phím cứng + nhấn **`Enter`** trong ô chat DM / Side-Sheet | **Gửi tin nhắn ngay lập tức** (kể cả khi đang bật `CapsLock` hoặc `NumLock`, chống gửi đúp trong 200ms). |
| Gắn bàn phím cứng + nhấn **`Shift + Enter`** (hoặc `Ctrl/Alt/Meta + Enter`) | **Xuống dòng** như bình thường (có vùng đệm 120ms khi nhả phím nhanh). |
| Chỉ dùng bàn phím ảo (không gắn bàn phím cứng) | Giữ nguyên hành vi xuống dòng gốc của ứng dụng. |
| Ô **Đăng/Sửa bài viết (Composer)**, **Bình luận (Comment)**, **Share Sheet**, **Tìm kiếm**, **Tiểu sử** | **Loại trừ hoàn toàn** — `Enter` luôn xuống dòng/tìm kiếm bình thường, không bao giờ vô tình gửi hay đăng nhầm bài. |

---

## 6. Ghi chú minh bạch mã nguồn công khai

Nhánh/repo công khai **`SuperPatchStudio`** cung cấp:
- Bản phát hành `.apk` chính thức kèm checksum SHA-256 minh bạch.
- Tài liệu hướng dẫn, sơ đồ kiến trúc, preset cấu hình JSON (`presets/`).
- Mã nguồn mẫu Jetpack Compose UI & Models (`samples/android-compose/`).
- Công cụ CLI kiểm tra định dạng APK/XAPK/APKS trước khi patch (`tools/apk_inspector.py`).

Phần lõi phân tích & can thiệp bytecode nội bộ được giữ ở chế độ riêng tư để đảm bảo an toàn và bảo mật phát hành.
