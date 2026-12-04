# UC-10: Quản lý danh mục thiết bị

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | DanhMucActivity, DanhMucFormActivity |
| Bảng dữ liệu | danh_muc_thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](../giai-doan-1/T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md)

Được dùng bởi: [UC-12 Danh sách, tìm kiếm và lọc thiết bị](UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)

## Mô tả

Quản lý danh mục thiết bị như máy tính, thiết bị mạng, dụng cụ đo. Danh mục dùng để phân loại, lọc và thống kê thiết bị.

## Điều kiện trước

- T-02 hoàn thành.

## Luồng chính

1. Mở danh sách danh mục.
2. Thêm danh mục với mã và tên duy nhất.
3. Sửa tên, mô tả; xoá mềm nếu chưa có thiết bị.
4. Ghi nhật ký thay đổi.

## Luồng thay thế / ngoại lệ

- Mã hoặc tên trùng: báo lỗi.
- Danh mục đang được thiết bị sử dụng: chặn xoá.

## Tiêu chí nghiệm thu

- [ ] Thêm, sửa, xoá mềm danh mục.
- [ ] Không xoá được danh mục đang có thiết bị.
- [ ] Danh mục đã xoá không hiện trong form chọn.
- [ ] Có tìm kiếm theo tên.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Thêm, sửa, xoá mềm danh mục.
- [ ] Tiêu chí nghiệm thu: Không xoá được danh mục đang có thiết bị.
- [ ] Tiêu chí nghiệm thu: Danh mục đã xoá không hiện trong form chọn.
- [ ] Tiêu chí nghiệm thu: Có tìm kiếm theo tên.
- [ ] Ngoại lệ: Mã hoặc tên trùng: báo lỗi.
- [ ] Ngoại lệ: Danh mục đang được thiết bị sử dụng: chặn xoá.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
