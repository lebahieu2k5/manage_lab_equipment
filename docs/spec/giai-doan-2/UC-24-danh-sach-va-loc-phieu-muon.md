# UC-24: Danh sách và lọc phiếu mượn

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhieuMuonListActivity |
| Bảng dữ liệu | phieu_muon, users, thiet_bi |

## Phụ thuộc

- [UC-20 Tạo phiếu mượn thiết bị](UC-20-tao-phieu-muon-thiet-bi.md)

Được dùng bởi: [UC-25 Gia hạn và xử lý phiếu quá hạn](../giai-doan-3/UC-25-gia-han-va-xu-ly-phieu-qua-han.md), [UC-51 Báo cáo mượn – trả theo thời gian](../giai-doan-3/UC-51-bao-cao-muon-tra-theo-thoi-gian.md)

## Mô tả

Danh sách phiếu mượn có lọc theo trạng thái, người mượn, khoảng thời gian và tìm theo mã phiếu. Mở được chi tiết phiếu.

## Điều kiện trước

- UC-20 hoàn thành.

## Luồng chính

1. Mở danh sách phiếu mượn.
2. Chọn bộ lọc hoặc nhập mã, tên người mượn.
3. Hiển thị danh sách kèm màu trạng thái.
4. Bấm vào mở chi tiết và các thao tác phù hợp vai trò.

## Luồng thay thế / ngoại lệ

- Không có kết quả: hiển thị trạng thái rỗng.
- Phiếu quá hạn: hiển thị nhãn quá hạn.

## Tiêu chí nghiệm thu

- [ ] Lọc được theo trạng thái và khoảng thời gian.
- [ ] Hiển thị đúng màu hoặc nhãn trạng thái.
- [ ] Giảng viên chỉ thấy phiếu của mình; cán bộ thấy tất cả.
- [ ] Mở chi tiết đúng phiếu.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Lọc được theo trạng thái và khoảng thời gian.
- [ ] Tiêu chí nghiệm thu: Hiển thị đúng màu hoặc nhãn trạng thái.
- [ ] Tiêu chí nghiệm thu: Giảng viên chỉ thấy phiếu của mình; cán bộ thấy tất cả.
- [ ] Tiêu chí nghiệm thu: Mở chi tiết đúng phiếu.
- [ ] Ngoại lệ: Không có kết quả: hiển thị trạng thái rỗng.
- [ ] Ngoại lệ: Phiếu quá hạn: hiển thị nhãn quá hạn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
