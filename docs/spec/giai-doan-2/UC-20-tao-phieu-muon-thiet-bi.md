# UC-20: Tạo phiếu mượn thiết bị

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhieuMuonFormActivity |
| Bảng dữ liệu | phieu_muon, phieu_muon_chi_tiet, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-12 Danh sách, tìm kiếm và lọc thiết bị](UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)
- [UC-02 Quản lý người dùng và vai trò](../giai-doan-1/UC-02-quan-ly-nguoi-dung-va-vai-tro.md)

Được dùng bởi: [UC-21 Duyệt hoặc từ chối phiếu mượn](UC-21-duyet-hoac-tu-choi-phieu-muon.md), [UC-24 Danh sách và lọc phiếu mượn](UC-24-danh-sach-va-loc-phieu-muon.md), [UC-26 Huỷ phiếu mượn](UC-26-huy-phieu-muon.md)

## Mô tả

Tạo phiếu mượn thiết bị cho giảng viên hoặc cán bộ. Phiếu gồm người mượn, thời gian mượn, hẹn trả và danh sách thiết bị với số lượng.

## Điều kiện trước

- UC-12, UC-02 hoàn thành.

## Luồng chính

1. Mở form tạo phiếu.
2. Chọn người mượn, thời gian mượn và thời gian hẹn trả.
3. Thêm từng thiết bị và kiểm tra số lượng khả dụng.
4. Lưu phiếu ở trạng thái cho_duyet, ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Số lượng vượt khả dụng: báo lỗi.
- Hẹn trả trước thời gian mượn: báo lỗi.
- Không có thiết bị nào: chặn lưu.

## Tiêu chí nghiệm thu

- [ ] Tạo được phiếu với nhiều thiết bị.
- [ ] Không cho mượn vượt số lượng khả dụng.
- [ ] Phiếu mới ở trạng thái cho_duyet.
- [ ] Có nhật ký tạo phiếu.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Tạo được phiếu với nhiều thiết bị.
- [ ] Tiêu chí nghiệm thu: Không cho mượn vượt số lượng khả dụng.
- [ ] Tiêu chí nghiệm thu: Phiếu mới ở trạng thái cho_duyet.
- [ ] Tiêu chí nghiệm thu: Có nhật ký tạo phiếu.
- [ ] Ngoại lệ: Số lượng vượt khả dụng: báo lỗi.
- [ ] Ngoại lệ: Hẹn trả trước thời gian mượn: báo lỗi.
- [ ] Ngoại lệ: Không có thiết bị nào: chặn lưu.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
