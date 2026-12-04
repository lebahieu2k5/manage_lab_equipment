# UC-42: Chốt đợt kiểm kê và báo cáo chênh lệch

| | |
| --- | --- |
| Phân hệ | E. Kiểm kê |
| Module | `ui/inventory, service/KiemKeService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | KiemKeDetailActivity, KiemKeReportActivity |
| Bảng dữ liệu | dot_kiem_ke, kiem_ke_chi_tiet, thiet_bi, lich_su_kho, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-41 Ghi nhận kết quả kiểm kê](UC-41-ghi-nhan-ket-qua-kiem-ke.md)
- [T-04 Nhật ký thao tác dùng chung](../giai-doan-1/T-04-nhat-ky-thao-tac-dung-chung.md)

Được dùng bởi: không task nào.

## Mô tả

Chốt đợt kiểm kê, khoá dữ liệu và hiển thị báo cáo chênh lệch. Cán bộ có thể điều chỉnh số lượng thiết bị theo chênh lệch kèm lý do.

## Điều kiện trước

- UC-41, T-04 hoàn thành.

## Luồng chính

1. Mở đợt kiểm kê đã nhập đủ.
2. Chốt đợt; chuyển trạng thái sang da_chot.
3. Hiển thị báo cáo chênh lệch theo thiết bị.
4. Nếu chọn điều chỉnh, cập nhật số lượng, ghi lich_su_kho và nhật ký.

## Luồng thay thế / ngoại lệ

- Còn dòng chưa kiểm: chặn chốt hoặc xác nhận bỏ qua.
- Đợt đã chốt: không sửa.

## Tiêu chí nghiệm thu

- [ ] Chốt được đợt khi đã kiểm đủ.
- [ ] Báo cáo chênh lệch chính xác.
- [ ] Điều chỉnh số lượng có lý do và lịch sử kho.
- [ ] Đợt đã chốt không sửa được.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Chốt được đợt khi đã kiểm đủ.
- [ ] Tiêu chí nghiệm thu: Báo cáo chênh lệch chính xác.
- [ ] Tiêu chí nghiệm thu: Điều chỉnh số lượng có lý do và lịch sử kho.
- [ ] Tiêu chí nghiệm thu: Đợt đã chốt không sửa được.
- [ ] Ngoại lệ: Còn dòng chưa kiểm: chặn chốt hoặc xác nhận bỏ qua.
- [ ] Ngoại lệ: Đợt đã chốt: không sửa.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
