# UC-21: Duyệt hoặc từ chối phiếu mượn

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhieuMuonDetailActivity |
| Bảng dữ liệu | phieu_muon, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-20 Tạo phiếu mượn thiết bị](UC-20-tao-phieu-muon-thiet-bi.md)

Được dùng bởi: [UC-22 Giao thiết bị cho người mượn](UC-22-giao-thiet-bi-cho-nguoi-muon.md)

## Mô tả

Cán bộ duyệt hoặc từ chối phiếu mượn. Từ chối bắt buộc nhập lý do; duyệt chuyển trạng thái sang da_duyet.

## Điều kiện trước

- UC-20 hoàn thành.

## Luồng chính

1. Mở danh sách phiếu chờ duyệt.
2. Xem chi tiết và kiểm tra khả dụng.
3. Chọn duyệt hoặc từ chối; nhập lý do nếu từ chối.
4. Cập nhật trạng thái qua PhieuMuonService.chuyenTrangThai và ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Thiết bị không còn đủ: không cho duyệt, gợi ý sửa phiếu.
- Phiếu đã được xử lý: chặn thao tác lặp.

## Tiêu chí nghiệm thu

- [ ] Duyệt chuyển đúng trạng thái và ghi người duyệt.
- [ ] Từ chối không có lý do bị chặn.
- [ ] Không duyệt được phiếu khi thiếu số lượng.
- [ ] Mọi chuyển trạng thái có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Duyệt chuyển đúng trạng thái và ghi người duyệt.
- [ ] Tiêu chí nghiệm thu: Từ chối không có lý do bị chặn.
- [ ] Tiêu chí nghiệm thu: Không duyệt được phiếu khi thiếu số lượng.
- [ ] Tiêu chí nghiệm thu: Mọi chuyển trạng thái có nhật ký.
- [ ] Ngoại lệ: Thiết bị không còn đủ: không cho duyệt, gợi ý sửa phiếu.
- [ ] Ngoại lệ: Phiếu đã được xử lý: chặn thao tác lặp.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
