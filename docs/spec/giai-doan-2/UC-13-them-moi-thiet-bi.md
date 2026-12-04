# UC-13: Thêm mới thiết bị

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | ThietBiFormActivity |
| Bảng dữ liệu | thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-12 Danh sách, tìm kiếm và lọc thiết bị](UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)

Được dùng bởi: [UC-14 Cập nhật và xoá mềm thiết bị](UC-14-cap-nhat-va-xoa-mem-thiet-bi.md), [UC-15 Chi tiết thiết bị và lịch sử](UC-15-chi-tiet-thiet-bi-va-lich-su.md), [UC-16 Nhập kho và điều chỉnh số lượng](UC-16-nhap-kho-va-dieu-chinh-so-luong.md)

## Mô tả

Thêm thiết bị mới với mã duy nhất, danh mục, phòng lab, số lượng, đơn vị, hãng, model, ngày mua, giá, bảo hành và trạng thái ban đầu.

## Điều kiện trước

- UC-12 hoàn thành.

## Luồng chính

1. Mở form thêm thiết bị.
2. Nhập và kiểm tra dữ liệu bắt buộc.
3. Lưu thiết bị; khởi tạo số lượng khả dụng bằng số lượng tổng.
4. Ghi nhật ký và quay lại danh sách.

## Luồng thay thế / ngoại lệ

- Mã thiết bị trùng: báo lỗi.
- Số lượng hoặc giá âm: chặn.
- Ngày mua sau ngày hiện tại: cảnh báo hoặc chặn theo cấu hình.

## Tiêu chí nghiệm thu

- [ ] Thêm thiết bị thành công và hiện trong danh sách.
- [ ] Mã thiết bị là duy nhất.
- [ ] Số lượng khả dụng ban đầu bằng tổng.
- [ ] Có nhật ký thêm mới.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Thêm thiết bị thành công và hiện trong danh sách.
- [ ] Tiêu chí nghiệm thu: Mã thiết bị là duy nhất.
- [ ] Tiêu chí nghiệm thu: Số lượng khả dụng ban đầu bằng tổng.
- [ ] Tiêu chí nghiệm thu: Có nhật ký thêm mới.
- [ ] Ngoại lệ: Mã thiết bị trùng: báo lỗi.
- [ ] Ngoại lệ: Số lượng hoặc giá âm: chặn.
- [ ] Ngoại lệ: Ngày mua sau ngày hiện tại: cảnh báo hoặc chặn theo cấu hình.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
