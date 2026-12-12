# QLCSVC Lab – manage_lab_equipment

Ứng dụng Android quản lý cơ sở vật chất phòng thí nghiệm, viết bằng Java và lưu dữ liệu cục bộ bằng SQLite.

## Tài liệu

Bộ tài liệu đầy đủ nằm trong [`docs/`](docs/README.md):

- [`docs/TONG_QUAN_DU_AN.md`](docs/TONG_QUAN_DU_AN.md) – phạm vi, công nghệ, kiến trúc, nghiệp vụ
- [`docs/QUY_TAC_DA_CHOT.md`](docs/QUY_TAC_DA_CHOT.md) – các quy tắc đã chốt
- [`docs/KIEN_TRUC_CSDL.md`](docs/KIEN_TRUC_CSDL.md) – thiết kế SQLite
- [`docs/WORKFLOW.md`](docs/WORKFLOW.md) – quy trình làm việc
- [`docs/HUONG_DAN_CHAY.md`](docs/HUONG_DAN_CHAY.md) – cài đặt và chạy app
- [`docs/spec/README.md`](docs/spec/README.md) – spec 36 task theo đợt

## Chạy nhanh

Bản hiện tại có đăng nhập cục bộ, danh sách và bộ lọc thiết bị, màn hình thêm và
chi tiết thiết bị, cùng chức năng xóa mềm. Mở thư mục này trong Android Studio,
chọn Android SDK 37 để build và chạy cấu hình `app` trên thiết bị API 26 trở lên.
Mã ứng dụng dùng Java 17 và đặt `targetSdk` là 34.

Trên Windows, chạy `.\gradlew.bat assembleDebug` hoặc `.\gradlew.bat installDebug`.
Trên macOS và Linux, dùng các lệnh sau:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Đăng nhập bằng `canbo01` / `Canbo@123` để thử xem, thêm và xóa thiết bị.
Tài khoản `giangvien01` / `Giangvien@123` có quyền xem. Tài khoản
`admin` / `Admin@123` cần đổi mật khẩu ở lần đăng nhập đầu tiên.
App tạo dữ liệu mẫu từ các tệp SQL đi kèm ở lần mở CSDL đầu tiên.

Tạo CSDL SQLite phát triển bằng Docker:

```bash
cd docker/sqlite
docker compose build
docker compose run --rm sqlite ./create_db.sh
```

Xem hướng dẫn đầy đủ trong [`docs/HUONG_DAN_CHAY.md`](docs/HUONG_DAN_CHAY.md) và [`docker/sqlite/README.md`](docker/sqlite/README.md).
