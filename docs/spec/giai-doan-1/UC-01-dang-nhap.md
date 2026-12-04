# UC-01: Đăng nhập

| | |
| --- | --- |
| Phân hệ | A. Tài khoản & phân quyền |
| Module | `ui/auth, ui/user, service/AuthService` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | DangNhapActivity |
| Bảng dữ liệu | users |

## Phụ thuộc

- [T-01 Khung dự án Android Java và cấu trúc package](T-01-khung-du-an-android-java-va-cau-truc-package.md)
- [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md)

Được dùng bởi: [UC-02 Quản lý người dùng và vai trò](UC-02-quan-ly-nguoi-dung-va-vai-tro.md), [UC-03 Đổi mật khẩu](UC-03-doi-mat-khau.md)

## Mô tả

Cán bộ và giảng viên đăng nhập vào ứng dụng bằng tài khoản cục bộ. Mật khẩu lưu dạng hash, phiên đăng nhập lưu trong SharedPreferences; màn hình chính thay đổi theo vai trò.

## Điều kiện trước

- T-01, T-02 hoàn thành.
- Có tài khoản seed hoặc tài khoản do quản trị tạo (UC-02).

## Luồng chính

1. Mở DangNhapActivity, nhập tên đăng nhập và mật khẩu.
2. Kiểm tra dữ liệu không rỗng; tìm người dùng đang hoạt động.
3. So khớp mật khẩu bằng hàm băm; nếu đúng tạo phiên.
4. Nếu bắt buộc đổi mật khẩu, chuyển sang UC-03.
5. Chuyển về màn hình chính theo vai trò.

## Luồng thay thế / ngoại lệ

- Sai tài khoản hoặc mật khẩu: báo lỗi chung, không tiết lộ tài khoản có tồn tại.
- Tài khoản bị khoá: báo “Tài khoản đã bị khoá, liên hệ quản trị”.
- Để trống trường: báo lỗi ngay trên form.

## Tiêu chí nghiệm thu

- [ ] Cột password_hash chỉ chứa hash, không có mật khẩu rõ.
- [ ] Đăng nhập đúng vai trò mở đúng màn hình chính.
- [ ] Sai vai trò không mở được màn hình quản trị.
- [ ] Đăng xuất xoá phiên; nhấn Back không vào lại màn hình cần đăng nhập.
- [ ] Phiên đăng nhập còn hiệu lực khi mở lại app.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Cột password_hash chỉ chứa hash, không có mật khẩu rõ.
- [ ] Tiêu chí nghiệm thu: Đăng nhập đúng vai trò mở đúng màn hình chính.
- [ ] Tiêu chí nghiệm thu: Sai vai trò không mở được màn hình quản trị.
- [ ] Tiêu chí nghiệm thu: Đăng xuất xoá phiên; nhấn Back không vào lại màn hình cần đăng nhập.
- [ ] Tiêu chí nghiệm thu: Phiên đăng nhập còn hiệu lực khi mở lại app.
- [ ] Ngoại lệ: Sai tài khoản hoặc mật khẩu: báo lỗi chung, không tiết lộ tài khoản có tồn tại.
- [ ] Ngoại lệ: Tài khoản bị khoá: báo “Tài khoản đã bị khoá, liên hệ quản trị”.
- [ ] Ngoại lệ: Để trống trường: báo lỗi ngay trên form.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
