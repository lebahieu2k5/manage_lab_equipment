# UC-33: Danh sách và lọc phiếu bảo trì

| | |
| --- | --- |
| Phân hệ | D. Bảo trì & sửa chữa |
| Module | `ui/maintenance, service/BaoTriService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoTriListActivity |
| Bảng dữ liệu | phieu_bao_tri, thiet_bi |

## Phụ thuộc

- [UC-30 Tạo phiếu bảo trì hoặc sửa chữa](UC-30-tao-phieu-bao-tri-hoac-sua-chua.md)

Được dùng bởi: [UC-52 Báo cáo bảo trì và chi phí](UC-52-bao-cao-bao-tri-va-chi-phi.md)

## Mô tả

Danh sách và lọc phiếu bảo trì theo trạng thái, loại, thiết bị, khoảng thời gian; xem chi tiết và chi phí.

## Điều kiện trước

- UC-30 hoàn thành.

## Luồng chính

1. Mở danh sách phiếu bảo trì.
2. Chọn bộ lọc.
3. Hiển thị danh sách kèm trạng thái và chi phí.
4. Bấm mở chi tiết.

## Luồng thay thế / ngoại lệ

- Không có kết quả: trạng thái rỗng.
- Thiết bị đã xoá: vẫn hiển thị tên trong lịch sử.

## Tiêu chí nghiệm thu

- [ ] Lọc được theo trạng thái, loại và thời gian.
- [ ] Tổng chi phí hiển thị theo bộ lọc.
- [ ] Mở chi tiết đúng phiếu.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Lọc được theo trạng thái, loại và thời gian.
- [ ] Tiêu chí nghiệm thu: Tổng chi phí hiển thị theo bộ lọc.
- [ ] Tiêu chí nghiệm thu: Mở chi tiết đúng phiếu.
- [ ] Ngoại lệ: Không có kết quả: trạng thái rỗng.
- [ ] Ngoại lệ: Thiết bị đã xoá: vẫn hiển thị tên trong lịch sử.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
