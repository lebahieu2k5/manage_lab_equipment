# UC-41: Ghi nhận kết quả kiểm kê

| | |
| --- | --- |
| Phân hệ | E. Kiểm kê |
| Module | `ui/inventory, service/KiemKeService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | KiemKeDetailActivity |
| Bảng dữ liệu | kiem_ke_chi_tiet, thiet_bi |

## Phụ thuộc

- [UC-40 Tạo đợt kiểm kê](UC-40-tao-dot-kiem-ke.md)

Được dùng bởi: [UC-42 Chốt đợt kiểm kê và báo cáo chênh lệch](UC-42-chot-dot-kiem-ke-va-bao-cao-chenh-lech.md)

## Mô tả

Ghi nhận kết quả kiểm kê thực tế cho từng thiết bị: số lượng thực tế, tình trạng, ghi chú. Hệ thống tính chênh lệch.

## Điều kiện trước

- UC-40 hoàn thành.

## Luồng chính

1. Mở đợt kiểm kê đang thực hiện.
2. Chọn thiết bị và nhập số lượng thực tế.
3. Hệ thống tính chenh_lech = thực tế − hệ thống.
4. Lưu nháp; cho phép sửa trước khi chốt.

## Luồng thay thế / ngoại lệ

- Số lượng thực tế âm: chặn.
- Bỏ trống dòng: giữ trạng thái chưa kiểm.

## Tiêu chí nghiệm thu

- [ ] Lưu được kết quả từng dòng.
- [ ] Chênh lệch tính đúng.
- [ ] Có thể sửa trước khi chốt.
- [ ] Hiển thị tiến độ đã kiểm.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Lưu được kết quả từng dòng.
- [ ] Tiêu chí nghiệm thu: Chênh lệch tính đúng.
- [ ] Tiêu chí nghiệm thu: Có thể sửa trước khi chốt.
- [ ] Tiêu chí nghiệm thu: Hiển thị tiến độ đã kiểm.
- [ ] Ngoại lệ: Số lượng thực tế âm: chặn.
- [ ] Ngoại lệ: Bỏ trống dòng: giữ trạng thái chưa kiểm.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
