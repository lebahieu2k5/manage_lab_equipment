# UC-02: Quản lý người dùng và vai trò

| | |
| --- | --- |
| Phân hệ | A. Tài khoản & phân quyền |
| Module | `ui/auth, ui/user, service/AuthService` |
| Tác nhân | Quản trị |
| Loại | MỚI |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | NguoiDungActivity, NguoiDungFormActivity |
| Bảng dữ liệu | users, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-01 Đăng nhập](UC-01-dang-nhap.md)

Được dùng bởi: [UC-20 Tạo phiếu mượn thiết bị](../giai-doan-2/UC-20-tao-phieu-muon-thiet-bi.md)

## Mô tả

Quản trị quản lý tài khoản: thêm, sửa, khoá/mở khoá, đặt lại mật khẩu và gán vai trò. Không cho xoá tài khoản quản trị cuối cùng hoặc tự khoá chính mình.

## Điều kiện trước

- UC-01 hoàn thành; đăng nhập với vai trò quản trị.

## Luồng chính

1. Mở danh sách người dùng, tìm theo tên hoặc tên đăng nhập.
2. Thêm người dùng: nhập họ tên, tên đăng nhập, vai trò và mật khẩu tạm.
3. Sửa thông tin hoặc đổi vai trò; ghi nhật ký.
4. Khoá/mở khoá tài khoản; đặt lại mật khẩu và bật bắt buộc đổi.

## Luồng thay thế / ngoại lệ

- Tên đăng nhập trùng: báo lỗi.
- Tự khoá hoặc xoá chính mình: chặn.
- Xoá quản trị cuối cùng: chặn.

## Tiêu chí nghiệm thu

- [ ] Quản trị tạo được tài khoản cho cả ba vai trò.
- [ ] Tài khoản bị khoá không đăng nhập được.
- [ ] Đặt lại mật khẩu buộc đổi ở lần đăng nhập sau.
- [ ] Mọi thay đổi có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Quản trị tạo được tài khoản cho cả ba vai trò.
- [ ] Tiêu chí nghiệm thu: Tài khoản bị khoá không đăng nhập được.
- [ ] Tiêu chí nghiệm thu: Đặt lại mật khẩu buộc đổi ở lần đăng nhập sau.
- [ ] Tiêu chí nghiệm thu: Mọi thay đổi có nhật ký.
- [ ] Ngoại lệ: Tên đăng nhập trùng: báo lỗi.
- [ ] Ngoại lệ: Tự khoá hoặc xoá chính mình: chặn.
- [ ] Ngoại lệ: Xoá quản trị cuối cùng: chặn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
