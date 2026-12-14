# Android Compose UI Samples — SuperPatch Studio

Thư mục này cung cấp mã nguồn tham khảo gọn nhẹ cho lớp **UI & Mô hình cấu hình (Material 3 + Jetpack Compose)** được sử dụng trong **SuperPatch Studio v2.0.10** — tách biệt hoàn toàn khỏi lõi xử lý nhị phân nội bộ.

> This directory contains clean, standalone reference implementations of **SuperPatch Studio v2.0.10**'s configuration models, Material 3 dynamic accent theming, and real-time Canvas wireframe preview.

## Danh sách file / Files

| File | Mô tả / Description |
| :--- | :--- |
| [`PatchConfigModels.kt`](PatchConfigModels.kt) | Định nghĩa `TargetApp`, `DeviceProfile`, `InstallMode`, `QuickPreset`, và `AppPatchConfig` kèm hàm chuẩn hóa giới hạn `validated()` và preset 1 chạm (`TABLET_OPTIMAL`, `COMPACT_FLAT`, `Z_FOLD7`). Mặc định bật `forceDynamicDexScan = true` và `Enter-to-Send` cho cả 4 ứng dụng. |
| [`StudioThemeSample.kt`](StudioThemeSample.kt) | Hệ thống màu Material 3 (Dark Obsidian `#0B0E14` / Clean Light `#F3F6FA`) với `animateColorAsState` chuyển mượt màu nhấn theo từng ứng dụng (Facebook Blue `#1877F2`, Messenger Violet `#6B5BFF`, Instagram Rose `#E1306C`, Threads Monochrome). |
| [`TabletWireframePreview.kt`](TabletWireframePreview.kt) | Thành phần Jetpack Compose `Canvas` vẽ trực tiếp bản xem trước bố cục máy tính bảng / màn hình gập theo thời gian thực khi người dùng kéo slider độ rộng Feed, Side-Sheet, tỷ lệ chia 2 cột hoặc bật Popup Chia sẻ đáy giọt nước. |

## Yêu cầu tích hợp mẫu / Integration Notes

- **Kotlin**: 1.9+ / 2.0+
- **Compose BOM**: `2024.09.00` (Material 3 + `animateFloatAsState` + `animateColorAsState`)
- Để tích hợp vào một project Android Studio, chỉ cần sao chép 3 file `.kt` vào gói `io.superpatch.studio.sample` và gọi `@Composable StudioThemeSample` bọc quanh `TabletWireframePreviewCard(app, config)`.
