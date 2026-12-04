# T-01: Khung dự án Android Java và cấu trúc package

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Dev |
| Loại | NỀN TẢNG |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | Android Studio project, màn hình chính rỗng |
| Bảng dữ liệu | — |

## Phụ thuộc

Không có.

Được dùng bởi: [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md), [T-03 Theme, điều hướng theo vai trò và tiện ích dùng chung](T-03-theme-dieu-huong-theo-vai-tro-va-tien-ich-dung-chung.md), [UC-01 Đăng nhập](UC-01-dang-nhap.md)

## Mô tả

Tạo khung ứng dụng Android native bằng Java, cấu hình Gradle, package, minSdk/targetSdk, theme Material và cấu trúc package theo phân lớp. Đây là task đầu tiên, mọi task khác phụ thuộc vào nó.

## Điều kiện trước

- Android Studio đã cài; JDK 17; Android SDK 34; thiết bị hoặc emulator API 26 trở lên.

## Luồng chính

1. Tạo project Empty Views Activity, ngôn ngữ Java, package com.example.manage_lab_equipment.
2. Cấu hình compileSdk 34, minSdk 26, targetSdk 34, Java 17 và bật viewBinding.
3. Tạo cấu trúc package core, data, model, service, ui, adapter, util.
4. Thêm Material Components, RecyclerView, ConstraintLayout và WorkManager.
5. Build assembleDebug và chạy thử trên emulator.

## Luồng thay thế / ngoại lệ

- Gradle sync lỗi do JDK: đổi Gradle JDK về 17 trong Android Studio.
- Thiếu SDK 34: cài qua SDK Manager rồi sync lại.

## Tiêu chí nghiệm thu

- [ ] ./gradlew assembleDebug tạo APK không lỗi.
- [ ] Ứng dụng mở được màn hình chính rỗng, không crash.
- [ ] Cấu trúc package và quy ước viewBinding có trong project.
- [ ] minSdk 26, targetSdk 34 và Java 17 được ghi trong build.gradle.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: ./gradlew assembleDebug tạo APK không lỗi.
- [ ] Tiêu chí nghiệm thu: Ứng dụng mở được màn hình chính rỗng, không crash.
- [ ] Tiêu chí nghiệm thu: Cấu trúc package và quy ước viewBinding có trong project.
- [ ] Tiêu chí nghiệm thu: minSdk 26, targetSdk 34 và Java 17 được ghi trong build.gradle.
- [ ] Ngoại lệ: Gradle sync lỗi do JDK: đổi Gradle JDK về 17 trong Android Studio.
- [ ] Ngoại lệ: Thiếu SDK 34: cài qua SDK Manager rồi sync lại.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
