# UC-22: Giao thiết bị cho người mượn

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhieuMuonDetailActivity |
| Bảng dữ liệu | phieu_muon, phieu_muon_chi_tiet, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-21 Duyệt hoặc từ chối phiếu mượn](UC-21-duyet-hoac-tu-choi-phieu-muon.md)

Được dùng bởi: [UC-23 Trả thiết bị và ghi nhận tình trạng](UC-23-tra-thiet-bi-va-ghi-nhan-tinh-trang.md)

## Mô tả

Cán bộ giao thiết bị cho người mượn. Phiếu chuyển từ da_duyet sang dang_muon; số lượng khả dụng giảm theo từng thiết bị.

## Điều kiện trước

- UC-21 hoàn thành.

## Luồng chính

1. Mở phiếu đã duyệt.
2. Kiểm tra thiết bị và tình trạng khi giao.
3. Xác nhận giao; trừ số lượng khả dụng trong transaction.
4. Cập nhật trạng thái, ghi người giao và nhật ký.

## Luồng thay thế / ngoại lệ

- Thiết bị hỏng khi giao: cho phép đổi thiết bị hoặc huỷ phiếu.
- Số lượng không đủ tại thời điểm giao: chặn.

## Tiêu chí nghiệm thu

- [ ] Phiếu chuyển sang dang_muon.
- [ ] Số lượng khả dụng giảm đúng.
- [ ] Lưu tình trạng khi giao.
- [ ] Không giao vượt khả dụng.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Phiếu chuyển sang dang_muon.
- [ ] Tiêu chí nghiệm thu: Số lượng khả dụng giảm đúng.
- [ ] Tiêu chí nghiệm thu: Lưu tình trạng khi giao.
- [ ] Tiêu chí nghiệm thu: Không giao vượt khả dụng.
- [ ] Ngoại lệ: Thiết bị hỏng khi giao: cho phép đổi thiết bị hoặc huỷ phiếu.
- [ ] Ngoại lệ: Số lượng không đủ tại thời điểm giao: chặn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
