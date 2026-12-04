# UC-12: Danh sách, tìm kiếm và lọc thiết bị

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ, Giảng viên |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | ThietBiListActivity |
| Bảng dữ liệu | thiet_bi, danh_muc_thiet_bi, phong_lab |

## Phụ thuộc

- [UC-10 Quản lý danh mục thiết bị](UC-10-quan-ly-danh-muc-thiet-bi.md)
- [UC-11 Quản lý phòng lab](UC-11-quan-ly-phong-lab.md)

Được dùng bởi: [UC-13 Thêm mới thiết bị](UC-13-them-moi-thiet-bi.md), [UC-20 Tạo phiếu mượn thiết bị](UC-20-tao-phieu-muon-thiet-bi.md), [UC-40 Tạo đợt kiểm kê](../giai-doan-3/UC-40-tao-dot-kiem-ke.md), [UC-50 Thống kê thiết bị theo danh mục, phòng và trạng thái](../giai-doan-3/UC-50-thong-ke-thiet-bi-theo-danh-muc-phong-va-trang-thai.md)

## Mô tả

Màn hình danh sách thiết bị có tìm kiếm theo mã/tên, lọc theo danh mục, phòng lab, trạng thái và sắp xếp. Hiển thị số lượng tổng và khả dụng.

## Điều kiện trước

- UC-10, UC-11 hoàn thành.

## Luồng chính

1. Mở danh sách thiết bị.
2. Nhập từ khoá hoặc chọn bộ lọc.
3. Truy vấn DAO với điều kiện; phân trang nếu cần.
4. Hiển thị RecyclerView và trạng thái rỗng khi không có kết quả.

## Luồng thay thế / ngoại lệ

- Không có kết quả: hiển thị thông báo và nút xoá lọc.
- Dữ liệu bị xoá mềm: không hiển thị.

## Tiêu chí nghiệm thu

- [ ] Tìm được theo mã và tên, không phân biệt hoa thường.
- [ ] Lọc kết hợp được nhiều tiêu chí.
- [ ] Hiển thị đúng số lượng khả dụng.
- [ ] Danh sách cập nhật sau khi thêm hoặc sửa.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Tìm được theo mã và tên, không phân biệt hoa thường.
- [ ] Tiêu chí nghiệm thu: Lọc kết hợp được nhiều tiêu chí.
- [ ] Tiêu chí nghiệm thu: Hiển thị đúng số lượng khả dụng.
- [ ] Tiêu chí nghiệm thu: Danh sách cập nhật sau khi thêm hoặc sửa.
- [ ] Ngoại lệ: Không có kết quả: hiển thị thông báo và nút xoá lọc.
- [ ] Ngoại lệ: Dữ liệu bị xoá mềm: không hiển thị.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
