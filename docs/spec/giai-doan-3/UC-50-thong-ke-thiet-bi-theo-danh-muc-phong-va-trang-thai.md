# UC-50: Thống kê thiết bị theo danh mục, phòng và trạng thái

| | |
| --- | --- |
| Phân hệ | F. Báo cáo & thống kê |
| Module | `ui/report, service/BaoCaoService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoCaoThietBiActivity |
| Bảng dữ liệu | thiet_bi, danh_muc_thiet_bi, phong_lab |

## Phụ thuộc

- [UC-12 Danh sách, tìm kiếm và lọc thiết bị](../giai-doan-2/UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)

Được dùng bởi: [UC-53 Xuất báo cáo CSV và chia sẻ](UC-53-xuat-bao-cao-csv-va-chia-se.md)

## Mô tả

Thống kê số lượng thiết bị theo danh mục, phòng lab và trạng thái; hiển thị bảng và biểu đồ đơn giản.

## Điều kiện trước

- UC-12 hoàn thành.

## Luồng chính

1. Mở màn hình thống kê thiết bị.
2. Chọn khoảng thời gian hoặc bộ lọc.
3. Truy vấn số liệu tổng hợp.
4. Hiển thị bảng, biểu đồ và số lượng khả dụng.

## Luồng thay thế / ngoại lệ

- Không có dữ liệu: hiển thị trạng thái rỗng.
- Bộ lọc không hợp lệ: giữ bộ lọc trước.

## Tiêu chí nghiệm thu

- [ ] Số liệu khớp với danh sách thiết bị.
- [ ] Lọc theo phòng, danh mục, trạng thái.
- [ ] Biểu đồ hiển thị đúng tỷ lệ.
- [ ] Có thể xuất CSV qua UC-53.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Số liệu khớp với danh sách thiết bị.
- [ ] Tiêu chí nghiệm thu: Lọc theo phòng, danh mục, trạng thái.
- [ ] Tiêu chí nghiệm thu: Biểu đồ hiển thị đúng tỷ lệ.
- [ ] Tiêu chí nghiệm thu: Có thể xuất CSV qua UC-53.
- [ ] Ngoại lệ: Không có dữ liệu: hiển thị trạng thái rỗng.
- [ ] Ngoại lệ: Bộ lọc không hợp lệ: giữ bộ lọc trước.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
