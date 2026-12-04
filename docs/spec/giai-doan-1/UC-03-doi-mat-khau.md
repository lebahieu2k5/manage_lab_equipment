# UC-03: Đổi mật khẩu

| | |
| --- | --- |
| Phân hệ | A. Tài khoản & phân quyền |
| Module | `ui/auth, ui/user, service/AuthService` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | DoiMatKhauActivity |
| Bảng dữ liệu | users, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-01 Đăng nhập](UC-01-dang-nhap.md)

Được dùng bởi: không task nào.

## Mô tả

Người dùng đổi mật khẩu của mình. Tài khoản mới hoặc vừa được đặt lại mật khẩu bị buộc đổi trước khi dùng các chức năng khác.

## Điều kiện trước

- UC-01 hoàn thành.

## Luồng chính

1. Mở màn hình đổi mật khẩu.
2. Nhập mật khẩu hiện tại, mật khẩu mới và xác nhận.
3. Kiểm tra độ mạnh tối thiểu, khớp xác nhận và khác mật khẩu cũ.
4. Cập nhật hash, tắt cờ bắt buộc đổi và ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Mật khẩu hiện tại sai: báo lỗi.
- Mật khẩu mới quá yếu hoặc trùng cũ: báo lỗi.
- Xác nhận không khớp: báo lỗi.

## Tiêu chí nghiệm thu

- [ ] Mật khẩu mới tối thiểu 8 ký tự, có chữ và số.
- [ ] Sau khi đổi, đăng nhập bằng mật khẩu mới thành công.
- [ ] Tài khoản bắt buộc đổi không vào được màn hình khác trước khi đổi.
- [ ] Không lưu mật khẩu rõ ở bất kỳ đâu.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Mật khẩu mới tối thiểu 8 ký tự, có chữ và số.
- [ ] Tiêu chí nghiệm thu: Sau khi đổi, đăng nhập bằng mật khẩu mới thành công.
- [ ] Tiêu chí nghiệm thu: Tài khoản bắt buộc đổi không vào được màn hình khác trước khi đổi.
- [ ] Tiêu chí nghiệm thu: Không lưu mật khẩu rõ ở bất kỳ đâu.
- [ ] Ngoại lệ: Mật khẩu hiện tại sai: báo lỗi.
- [ ] Ngoại lệ: Mật khẩu mới quá yếu hoặc trùng cũ: báo lỗi.
- [ ] Ngoại lệ: Xác nhận không khớp: báo lỗi.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
