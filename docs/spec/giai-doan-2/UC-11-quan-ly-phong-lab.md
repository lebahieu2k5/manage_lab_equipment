# UC-11: Quản lý phòng lab

| | |
| --- | --- |
| Phân hệ | B. Thiết bị & danh mục |
| Module | `ui/equipment, ui/catalog, data/dao` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 2 – Thiết bị, danh mục và mượn – trả |
| Màn hình | PhongLabActivity, PhongLabFormActivity |
| Bảng dữ liệu | phong_lab, nhat_ky_thao_tac |

## Phụ thuộc

- [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](../giai-doan-1/T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md)

Được dùng bởi: [UC-12 Danh sách, tìm kiếm và lọc thiết bị](UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md)

## Mô tả

Quản lý phòng lab: mã phòng, tên, toà nhà, tầng, sức chứa. Phòng lab là vị trí của thiết bị và là bộ lọc trong danh sách, kiểm kê.

## Điều kiện trước

- T-02 hoàn thành.

## Luồng chính

1. Mở danh sách phòng lab.
2. Thêm phòng với mã duy nhất.
3. Sửa thông tin; ngừng sử dụng phòng khi không còn thiết bị.
4. Ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Mã phòng trùng: báo lỗi.
- Phòng còn thiết bị: chặn xoá hoặc yêu cầu chuyển thiết bị trước.

## Tiêu chí nghiệm thu

- [ ] CRUD phòng lab, xoá mềm.
- [ ] Không xoá phòng còn thiết bị.
- [ ] Phòng đã ngừng dùng không hiện trong form chọn.
- [ ] Danh sách có tìm kiếm.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: CRUD phòng lab, xoá mềm.
- [ ] Tiêu chí nghiệm thu: Không xoá phòng còn thiết bị.
- [ ] Tiêu chí nghiệm thu: Phòng đã ngừng dùng không hiện trong form chọn.
- [ ] Tiêu chí nghiệm thu: Danh sách có tìm kiếm.
- [ ] Ngoại lệ: Mã phòng trùng: báo lỗi.
- [ ] Ngoại lệ: Phòng còn thiết bị: chặn xoá hoặc yêu cầu chuyển thiết bị trước.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
