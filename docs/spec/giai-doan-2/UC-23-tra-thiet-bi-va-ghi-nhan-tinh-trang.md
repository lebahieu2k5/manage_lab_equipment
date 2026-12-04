# UC-23: Trả thiết bị và ghi nhận tình trạng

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

- [UC-22 Giao thiết bị cho người mượn](UC-22-giao-thiet-bi-cho-nguoi-muon.md)

Được dùng bởi: không task nào.

## Mô tả

Cán bộ nhận lại thiết bị khi người mượn trả. Phiếu chuyển sang da_tra; số lượng khả dụng tăng lại; ghi nhận tình trạng khi trả.

## Điều kiện trước

- UC-22 hoàn thành.

## Luồng chính

1. Mở phiếu đang mượn.
2. Nhập tình trạng từng thiết bị khi trả, ghi chú hư hỏng nếu có.
3. Xác nhận trả; cộng lại số lượng khả dụng.
4. Cập nhật trạng thái, thời gian trả thực tế và nhật ký.

## Luồng thay thế / ngoại lệ

- Thiết bị hỏng khi trả: ghi nhận và gợi ý tạo phiếu bảo trì.
- Trả thiếu số lượng: chặn hoặc ghi nhận theo cấu hình.

## Tiêu chí nghiệm thu

- [ ] Phiếu chuyển sang da_tra và lưu thời gian trả thực tế.
- [ ] Số lượng khả dụng tăng đúng.
- [ ] Tình trạng khi trả được lưu.
- [ ] Thiết bị hỏng có thể chuyển sang bảo trì.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Phiếu chuyển sang da_tra và lưu thời gian trả thực tế.
- [ ] Tiêu chí nghiệm thu: Số lượng khả dụng tăng đúng.
- [ ] Tiêu chí nghiệm thu: Tình trạng khi trả được lưu.
- [ ] Tiêu chí nghiệm thu: Thiết bị hỏng có thể chuyển sang bảo trì.
- [ ] Ngoại lệ: Thiết bị hỏng khi trả: ghi nhận và gợi ý tạo phiếu bảo trì.
- [ ] Ngoại lệ: Trả thiếu số lượng: chặn hoặc ghi nhận theo cấu hình.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
