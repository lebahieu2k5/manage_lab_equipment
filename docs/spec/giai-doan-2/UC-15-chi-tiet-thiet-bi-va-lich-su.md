# UC-15: Chi tiết thiết bị và lịch sử

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | ThietBiDetailActivity |
| Bảng dữ liệu | thiet_bi, phieu_muon_chi_tiet, phieu_bao_tri, kiem_ke_chi_tiet, lich_su_kho |

## Phụ thuộc

- [UC-13 Thêm mới thiết bị](UC-13-them-moi-thiet-bi.md)
- [T-04 Nhật ký thao tác dùng chung](../giai-doan-1/T-04-nhat-ky-thao-tac-dung-chung.md)

Được dùng bởi: [UC-30 Tạo phiếu bảo trì hoặc sửa chữa](../giai-doan-3/UC-30-tao-phieu-bao-tri-hoac-sua-chua.md)

## Mô tả

Xem chi tiết thiết bị: thông tin, số lượng, trạng thái, vị trí và lịch sử mượn – trả, bảo trì, kiểm kê, điều chỉnh kho.

## Điều kiện trước

- UC-13, T-04 hoàn thành.

## Luồng chính

1. Mở chi tiết từ danh sách.
2. Hiển thị thông tin và các tab lịch sử.
3. Truy vấn lịch sử từ các bảng liên quan.
4. Cho phép chuyển nhanh sang tạo phiếu mượn hoặc bảo trì.

## Luồng thay thế / ngoại lệ

- Không có lịch sử: hiển thị trạng thái rỗng.
- Thiết bị đã xoá mềm: chỉ quản trị xem được.

## Tiêu chí nghiệm thu

- [ ] Chi tiết hiển thị đủ thông tin chính và số lượng khả dụng.
- [ ] Lịch sử mượn, bảo trì, kiểm kê hiển thị đúng thứ tự thời gian.
- [ ] Có nút tạo phiếu mượn hoặc bảo trì khi có quyền.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Chi tiết hiển thị đủ thông tin chính và số lượng khả dụng.
- [ ] Tiêu chí nghiệm thu: Lịch sử mượn, bảo trì, kiểm kê hiển thị đúng thứ tự thời gian.
- [ ] Tiêu chí nghiệm thu: Có nút tạo phiếu mượn hoặc bảo trì khi có quyền.
- [ ] Ngoại lệ: Không có lịch sử: hiển thị trạng thái rỗng.
- [ ] Ngoại lệ: Thiết bị đã xoá mềm: chỉ quản trị xem được.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
