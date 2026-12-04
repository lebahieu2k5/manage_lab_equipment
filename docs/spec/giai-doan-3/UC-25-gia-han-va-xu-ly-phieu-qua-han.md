# UC-25: Gia hạn và xử lý phiếu quá hạn

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | PhieuMuonDetailActivity, ThongBaoActivity |
| Bảng dữ liệu | phieu_muon, thong_bao, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-24 Danh sách và lọc phiếu mượn](../giai-doan-2/UC-24-danh-sach-va-loc-phieu-muon.md)
- [T-05 Thông báo cục bộ nhắc hạn mượn và bảo trì](T-05-thong-bao-cuc-bo-nhac-han-muon-va-bao-tri.md)

Được dùng bởi: không task nào.

## Mô tả

Gia hạn thời gian trả và xử lý phiếu quá hạn. Cán bộ có thể duyệt gia hạn; hệ thống đánh dấu quá hạn khi quá thời gian hẹn trả.

## Điều kiện trước

- UC-24, T-05 hoàn thành.

## Luồng chính

1. Mở phiếu đang mượn, chọn gia hạn.
2. Nhập thời gian hẹn trả mới và lý do.
3. Cập nhật thời gian hẹn trả, ghi nhật ký.
4. Tác vụ kiểm tra hằng ngày đánh dấu qua_han cho phiếu quá hạn.

## Luồng thay thế / ngoại lệ

- Thời gian mới không sau thời gian cũ: chặn.
- Phiếu đã trả hoặc đã huỷ: không cho gia hạn.

## Tiêu chí nghiệm thu

- [ ] Gia hạn cập nhật đúng thời gian hẹn trả.
- [ ] Phiếu quá hạn có cờ qua_han = 1.
- [ ] Có thông báo nhắc trước hạn và khi quá hạn.
- [ ] Mọi thay đổi có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Gia hạn cập nhật đúng thời gian hẹn trả.
- [ ] Tiêu chí nghiệm thu: Phiếu quá hạn có cờ qua_han = 1.
- [ ] Tiêu chí nghiệm thu: Có thông báo nhắc trước hạn và khi quá hạn.
- [ ] Tiêu chí nghiệm thu: Mọi thay đổi có nhật ký.
- [ ] Ngoại lệ: Thời gian mới không sau thời gian cũ: chặn.
- [ ] Ngoại lệ: Phiếu đã trả hoặc đã huỷ: không cho gia hạn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
