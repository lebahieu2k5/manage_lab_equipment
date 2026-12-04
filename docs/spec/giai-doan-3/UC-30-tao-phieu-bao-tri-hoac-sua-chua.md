# UC-30: Tạo phiếu bảo trì hoặc sửa chữa

| | |
| --- | --- |
| Phân hệ | D. Bảo trì & sửa chữa |
| Module | `ui/maintenance, service/BaoTriService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoTriFormActivity |
| Bảng dữ liệu | phieu_bao_tri, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-15 Chi tiết thiết bị và lịch sử](../giai-doan-2/UC-15-chi-tiet-thiet-bi-va-lich-su.md)

Được dùng bởi: [UC-31 Cập nhật tiến độ và chi phí bảo trì](UC-31-cap-nhat-tien-do-va-chi-phi-bao-tri.md), [UC-33 Danh sách và lọc phiếu bảo trì](UC-33-danh-sach-va-loc-phieu-bao-tri.md)

## Mô tả

Tạo phiếu bảo trì hoặc sửa chữa cho thiết bị. Ghi nhận loại, mô tả, ngày bắt đầu, chi phí dự kiến và nhà cung cấp.

## Điều kiện trước

- UC-15 hoàn thành.

## Luồng chính

1. Mở form tạo phiếu bảo trì từ chi tiết thiết bị.
2. Chọn loại định kỳ hoặc sửa chữa, nhập mô tả và ngày bắt đầu.
3. Lưu phiếu ở trạng thái tiep_nhan.
4. Nếu thiết bị không còn dùng được, chuyển trạng thái thiết bị sang dang_bao_tri.

## Luồng thay thế / ngoại lệ

- Thiết bị đang mượn: chặn tạo phiếu bảo trì.
- Thiết bị đã thanh lý: chặn.

## Tiêu chí nghiệm thu

- [ ] Tạo được phiếu bảo trì cho thiết bị hợp lệ.
- [ ] Thiết bị chuyển trạng thái phù hợp.
- [ ] Có nhật ký tạo phiếu.
- [ ] Không tạo được cho thiết bị đang mượn.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Tạo được phiếu bảo trì cho thiết bị hợp lệ.
- [ ] Tiêu chí nghiệm thu: Thiết bị chuyển trạng thái phù hợp.
- [ ] Tiêu chí nghiệm thu: Có nhật ký tạo phiếu.
- [ ] Tiêu chí nghiệm thu: Không tạo được cho thiết bị đang mượn.
- [ ] Ngoại lệ: Thiết bị đang mượn: chặn tạo phiếu bảo trì.
- [ ] Ngoại lệ: Thiết bị đã thanh lý: chặn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
