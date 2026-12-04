# UC-26: Huỷ phiếu mượn

| | |
| --- | --- |
| Phân hệ | C. Mượn – trả thiết bị |
| Module | `ui/borrow, service/PhieuMuonService` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhieuMuonDetailActivity |
| Bảng dữ liệu | phieu_muon, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-20 Tạo phiếu mượn thiết bị](UC-20-tao-phieu-muon-thiet-bi.md)
- [T-04 Nhật ký thao tác dùng chung](../giai-doan-1/T-04-nhat-ky-thao-tac-dung-chung.md)

Được dùng bởi: không task nào.

## Mô tả

Huỷ phiếu mượn khi phiếu còn ở trạng thái cho_duyet hoặc da_duyet và chưa giao thiết bị. Bắt buộc nhập lý do.

## Điều kiện trước

- UC-20, T-04 hoàn thành.

## Luồng chính

1. Mở phiếu của mình hoặc phiếu cán bộ quản lý.
2. Chọn huỷ và nhập lý do.
3. Chuyển trạng thái sang da_huy; không thay đổi số lượng vì chưa giao.
4. Ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Phiếu đã giao: không cho huỷ, phải trả thiết bị.
- Không có lý do: chặn.

## Tiêu chí nghiệm thu

- [ ] Huỷ được phiếu chưa giao.
- [ ] Không huỷ được phiếu đang mượn hoặc đã trả.
- [ ] Lý do được lưu và hiển thị.
- [ ] Có nhật ký huỷ.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Huỷ được phiếu chưa giao.
- [ ] Tiêu chí nghiệm thu: Không huỷ được phiếu đang mượn hoặc đã trả.
- [ ] Tiêu chí nghiệm thu: Lý do được lưu và hiển thị.
- [ ] Tiêu chí nghiệm thu: Có nhật ký huỷ.
- [ ] Ngoại lệ: Phiếu đã giao: không cho huỷ, phải trả thiết bị.
- [ ] Ngoại lệ: Không có lý do: chặn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
