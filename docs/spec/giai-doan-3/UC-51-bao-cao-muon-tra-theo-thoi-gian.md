# UC-51: Báo cáo mượn – trả theo thời gian

| | |
| --- | --- |
| Phân hệ | F. Báo cáo & thống kê |
| Module | `ui/report, service/BaoCaoService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoCaoMuonTraActivity |
| Bảng dữ liệu | phieu_muon, phieu_muon_chi_tiet, thiet_bi, users |

## Phụ thuộc

- [UC-24 Danh sách và lọc phiếu mượn](../giai-doan-2/UC-24-danh-sach-va-loc-phieu-muon.md)

Được dùng bởi: [UC-53 Xuất báo cáo CSV và chia sẻ](UC-53-xuat-bao-cao-csv-va-chia-se.md)

## Mô tả

Báo cáo mượn – trả theo khoảng thời gian: số phiếu, số lượt mượn, đang mượn, quá hạn, đã trả; thống kê thiết bị được mượn nhiều.

## Điều kiện trước

- UC-24 hoàn thành.

## Luồng chính

1. Mở báo cáo mượn – trả.
2. Chọn khoảng thời gian và bộ lọc.
3. Tổng hợp theo trạng thái và thiết bị.
4. Hiển thị bảng và top thiết bị mượn nhiều.

## Luồng thay thế / ngoại lệ

- Khoảng thời gian không hợp lệ: báo lỗi.
- Không có phiếu: hiển thị rỗng.

## Tiêu chí nghiệm thu

- [ ] Số liệu khớp với danh sách phiếu.
- [ ] Tính đúng phiếu quá hạn.
- [ ] Có top thiết bị mượn nhiều.
- [ ] Xuất CSV được.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Số liệu khớp với danh sách phiếu.
- [ ] Tiêu chí nghiệm thu: Tính đúng phiếu quá hạn.
- [ ] Tiêu chí nghiệm thu: Có top thiết bị mượn nhiều.
- [ ] Tiêu chí nghiệm thu: Xuất CSV được.
- [ ] Ngoại lệ: Khoảng thời gian không hợp lệ: báo lỗi.
- [ ] Ngoại lệ: Không có phiếu: hiển thị rỗng.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
