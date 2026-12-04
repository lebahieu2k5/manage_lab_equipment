# T-02: Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Dev |
| Loại | NỀN TẢNG |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | DatabaseHelper, BaseDao |
| Bảng dữ liệu | tất cả bảng trong KIEN_TRUC_CSDL.md |

## Phụ thuộc

- [T-01 Khung dự án Android Java và cấu trúc package](T-01-khung-du-an-android-java-va-cau-truc-package.md)

Được dùng bởi: [T-04 Nhật ký thao tác dùng chung](T-04-nhat-ky-thao-tac-dung-chung.md), [T-06 Sao lưu và khôi phục CSDL SQLite](../giai-doan-3/T-06-sao-luu-va-khoi-phuc-csdl-sqlite.md), [UC-01 Đăng nhập](UC-01-dang-nhap.md), [UC-10 Quản lý danh mục thiết bị](../giai-doan-2/UC-10-quan-ly-danh-muc-thiet-bi.md), [UC-11 Quản lý phòng lab](../giai-doan-2/UC-11-quan-ly-phong-lab.md)

## Mô tả

Xây dựng tầng truy cập SQLite: DatabaseHelper tạo toàn bộ bảng, khoá ngoại, chỉ mục; seed dữ liệu mẫu; quản lý phiên bản schema bằng PRAGMA user_version và onUpgrade.

## Điều kiện trước

- T-01 hoàn thành.

## Luồng chính

1. Khai báo hằng số tên bảng/cột và câu lệnh CREATE TABLE trong DatabaseHelper.
2. Bật foreign_keys trong onConfigure; tạo bảng và index trong onCreate.
3. Seed tài khoản quản trị, danh mục, phòng lab, thiết bị mẫu và cấu hình.
4. Cung cấp BaseDao với helper mở/đóng kết nối và transaction.
5. Tăng DATABASE_VERSION và viết nhánh onUpgrade khi schema thay đổi.

## Luồng thay thế / ngoại lệ

- Tạo bảng lỗi: rollback transaction, ghi log và không để CSDL nửa vời.
- Nâng cấp schema thất bại: giữ nguyên dữ liệu cũ và báo lỗi rõ ràng.

## Tiêu chí nghiệm thu

- [ ] CSDL qlcsvc_lab.db được tạo ở lần mở app đầu tiên.
- [ ] Khoá ngoại được bật và chặn xoá dữ liệu đang được tham chiếu.
- [ ] Seed chạy lại không tạo bản ghi trùng.
- [ ] PRAGMA user_version bằng DATABASE_VERSION.
- [ ] Có test kiểm tra việc tạo bảng và seed.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: CSDL qlcsvc_lab.db được tạo ở lần mở app đầu tiên.
- [ ] Tiêu chí nghiệm thu: Khoá ngoại được bật và chặn xoá dữ liệu đang được tham chiếu.
- [ ] Tiêu chí nghiệm thu: Seed chạy lại không tạo bản ghi trùng.
- [ ] Tiêu chí nghiệm thu: PRAGMA user_version bằng DATABASE_VERSION.
- [ ] Tiêu chí nghiệm thu: Có test kiểm tra việc tạo bảng và seed.
- [ ] Ngoại lệ: Tạo bảng lỗi: rollback transaction, ghi log và không để CSDL nửa vời.
- [ ] Ngoại lệ: Nâng cấp schema thất bại: giữ nguyên dữ liệu cũ và báo lỗi rõ ràng.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
