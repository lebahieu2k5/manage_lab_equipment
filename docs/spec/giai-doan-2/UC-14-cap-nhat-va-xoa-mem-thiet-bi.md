# UC-14: Cập nhật và xoá mềm thiết bị

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | ThietBiFormActivity, ThietBiDetailActivity |
| Bảng dữ liệu | thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-13 Thêm mới thiết bị](UC-13-them-moi-thiet-bi.md)

Được dùng bởi: không task nào.

## Mô tả

Cập nhật thông tin thiết bị và xoá mềm. Không cho xoá thiết bị đang được mượn hoặc đang bảo trì.

## Điều kiện trước

- UC-13 hoàn thành.

## Luồng chính

1. Mở chi tiết, chọn sửa.
2. Thay đổi thông tin; kiểm tra ràng buộc số lượng.
3. Lưu thay đổi, ghi nhật ký trước/sau.
4. Xoá mềm khi không còn ràng buộc.

## Luồng thay thế / ngoại lệ

- Giảm số lượng tổng xuống dưới số đang mượn: chặn.
- Thiết bị đang mượn hoặc bảo trì: chặn xoá.

## Tiêu chí nghiệm thu

- [ ] Cập nhật được thông tin và trạng thái.
- [ ] Không xoá được thiết bị đang mượn hoặc bảo trì.
- [ ] Thiết bị xoá mềm không hiện trong danh sách.
- [ ] Nhật ký lưu đúng trường thay đổi.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Cập nhật được thông tin và trạng thái.
- [ ] Tiêu chí nghiệm thu: Không xoá được thiết bị đang mượn hoặc bảo trì.
- [ ] Tiêu chí nghiệm thu: Thiết bị xoá mềm không hiện trong danh sách.
- [ ] Tiêu chí nghiệm thu: Nhật ký lưu đúng trường thay đổi.
- [ ] Ngoại lệ: Giảm số lượng tổng xuống dưới số đang mượn: chặn.
- [ ] Ngoại lệ: Thiết bị đang mượn hoặc bảo trì: chặn xoá.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
