# UC-40: Tạo đợt kiểm kê

| | |
| --- | --- |
| Phân hệ | E. Kiểm kê |
| Module | `ui/inventory, service/KiemKeService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | KiemKeFormActivity |
| Bảng dữ liệu | dot_kiem_ke, kiem_ke_chi_tiet, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-12 Danh sách, tìm kiếm và lọc thiết bị](../giai-doan-2/UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)

Được dùng bởi: [UC-41 Ghi nhận kết quả kiểm kê](UC-41-ghi-nhan-ket-qua-kiem-ke.md)

## Mô tả

Tạo đợt kiểm kê theo phòng lab hoặc danh mục. Hệ thống chụp số lượng hiện tại của các thiết bị trong phạm vi vào chi tiết kiểm kê.

## Điều kiện trước

- UC-12 hoàn thành.

## Luồng chính

1. Mở form tạo đợt kiểm kê.
2. Nhập tên, phạm vi phòng hoặc danh mục, thời gian.
3. Tạo đợt ở trạng thái dang_kiem_ke và sinh chi tiết cho từng thiết bị.
4. Ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Phạm vi không có thiết bị: báo lỗi.
- Đợt đang mở cùng phạm vi: cảnh báo.

## Tiêu chí nghiệm thu

- [ ] Tạo đợt và sinh đủ dòng chi tiết.
- [ ] Số lượng hệ thống đúng tại thời điểm tạo.
- [ ] Đợt mới ở trạng thái dang_kiem_ke.
- [ ] Có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Tạo đợt và sinh đủ dòng chi tiết.
- [ ] Tiêu chí nghiệm thu: Số lượng hệ thống đúng tại thời điểm tạo.
- [ ] Tiêu chí nghiệm thu: Đợt mới ở trạng thái dang_kiem_ke.
- [ ] Tiêu chí nghiệm thu: Có nhật ký.
- [ ] Ngoại lệ: Phạm vi không có thiết bị: báo lỗi.
- [ ] Ngoại lệ: Đợt đang mở cùng phạm vi: cảnh báo.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
