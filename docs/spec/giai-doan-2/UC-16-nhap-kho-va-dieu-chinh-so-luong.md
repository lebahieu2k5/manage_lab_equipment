# UC-16: Nhập kho và điều chỉnh số lượng

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | NhapKhoActivity |
| Bảng dữ liệu | thiet_bi, lich_su_kho, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-13 Thêm mới thiết bị](UC-13-them-moi-thiet-bi.md)
- [T-04 Nhật ký thao tác dùng chung](../giai-doan-1/T-04-nhat-ky-thao-tac-dung-chung.md)

Được dùng bởi: không task nào.

## Mô tả

Nhập thêm số lượng hoặc điều chỉnh số lượng thiết bị, có lý do. Mỗi lần thay đổi ghi vào lich_su_kho và cập nhật số lượng tổng, khả dụng.

## Điều kiện trước

- UC-13, T-04 hoàn thành.

## Luồng chính

1. Mở chức năng nhập kho từ chi tiết thiết bị.
2. Chọn loại nhập hoặc điều chỉnh, nhập số lượng và lý do.
3. Cập nhật trong transaction và ghi lịch sử kho.
4. Ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Điều chỉnh làm số lượng âm: chặn.
- Số lượng thay đổi bằng 0: báo lỗi.

## Tiêu chí nghiệm thu

- [ ] Số lượng tổng và khả dụng thay đổi đúng.
- [ ] Mỗi lần thay đổi có bản ghi lich_su_kho.
- [ ] Không điều chỉnh xuống dưới số đang mượn.
- [ ] Có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Số lượng tổng và khả dụng thay đổi đúng.
- [ ] Tiêu chí nghiệm thu: Mỗi lần thay đổi có bản ghi lich_su_kho.
- [ ] Tiêu chí nghiệm thu: Không điều chỉnh xuống dưới số đang mượn.
- [ ] Tiêu chí nghiệm thu: Có nhật ký.
- [ ] Ngoại lệ: Điều chỉnh làm số lượng âm: chặn.
- [ ] Ngoại lệ: Số lượng thay đổi bằng 0: báo lỗi.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
