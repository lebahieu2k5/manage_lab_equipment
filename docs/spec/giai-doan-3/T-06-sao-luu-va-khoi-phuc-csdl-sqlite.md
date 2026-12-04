# T-06: Sao lưu và khôi phục CSDL SQLite

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Quản trị |
| Loại | NỀN TẢNG |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | SaoLuuActivity |
| Bảng dữ liệu | — |

## Phụ thuộc

- [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](../giai-doan-1/T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md)

Được dùng bởi: không task nào.

## Mô tả

Sao lưu và khôi phục CSDL SQLite qua Storage Access Framework. Quản trị xuất file .db kèm metadata, chọn file để khôi phục sau khi xác nhận.

## Điều kiện trước

- T-02 hoàn thành.

## Luồng chính

1. Mở SAF để chọn nơi lưu; đóng kết nối tạm thời và copy file CSDL ra ngoài.
2. Ghi kèm tên file, thời gian và phiên bản schema.
3. Khi khôi phục, kiểm tra file, phiên bản và tính hợp lệ trước khi ghi đè.
4. Sao lưu bản hiện tại trước khi khôi phục.

## Luồng thay thế / ngoại lệ

- File không hợp lệ: báo lỗi và không ghi đè.
- Phiên bản schema mới hơn app: từ chối khôi phục.

## Tiêu chí nghiệm thu

- [ ] Xuất được file sao lưu và mở lại được bằng SQLite.
- [ ] Khôi phục trả dữ liệu về đúng thời điểm sao lưu.
- [ ] Khôi phục file sai định dạng không làm hỏng CSDL hiện tại.
- [ ] Chỉ quản trị dùng được chức năng này.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Xuất được file sao lưu và mở lại được bằng SQLite.
- [ ] Tiêu chí nghiệm thu: Khôi phục trả dữ liệu về đúng thời điểm sao lưu.
- [ ] Tiêu chí nghiệm thu: Khôi phục file sai định dạng không làm hỏng CSDL hiện tại.
- [ ] Tiêu chí nghiệm thu: Chỉ quản trị dùng được chức năng này.
- [ ] Ngoại lệ: File không hợp lệ: báo lỗi và không ghi đè.
- [ ] Ngoại lệ: Phiên bản schema mới hơn app: từ chối khôi phục.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
