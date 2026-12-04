# UC-52: Báo cáo bảo trì và chi phí

| | |
| --- | --- |
| Phân hệ | F. Báo cáo & thống kê |
| Module | `ui/report, service/BaoCaoService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoCaoBaoTriActivity |
| Bảng dữ liệu | phieu_bao_tri, thiet_bi |

## Phụ thuộc

- [UC-33 Danh sách và lọc phiếu bảo trì](UC-33-danh-sach-va-loc-phieu-bao-tri.md)

Được dùng bởi: [UC-53 Xuất báo cáo CSV và chia sẻ](UC-53-xuat-bao-cao-csv-va-chia-se.md)

## Mô tả

Báo cáo bảo trì và chi phí theo khoảng thời gian, loại bảo trì, thiết bị; tổng hợp chi phí dự kiến và thực tế.

## Điều kiện trước

- UC-33 hoàn thành.

## Luồng chính

1. Mở báo cáo bảo trì.
2. Chọn khoảng thời gian, loại, thiết bị.
3. Tổng hợp số phiếu và chi phí.
4. Hiển thị bảng chi tiết.

## Luồng thay thế / ngoại lệ

- Không có phiếu: hiển thị rỗng.
- Thiếu chi phí thực tế: hiển thị 0 và ghi chú.

## Tiêu chí nghiệm thu

- [ ] Tổng chi phí thực tế đúng.
- [ ] Lọc theo loại và thiết bị.
- [ ] Hiển thị số phiếu theo trạng thái.
- [ ] Xuất CSV được.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Tổng chi phí thực tế đúng.
- [ ] Tiêu chí nghiệm thu: Lọc theo loại và thiết bị.
- [ ] Tiêu chí nghiệm thu: Hiển thị số phiếu theo trạng thái.
- [ ] Tiêu chí nghiệm thu: Xuất CSV được.
- [ ] Ngoại lệ: Không có phiếu: hiển thị rỗng.
- [ ] Ngoại lệ: Thiếu chi phí thực tế: hiển thị 0 và ghi chú.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
