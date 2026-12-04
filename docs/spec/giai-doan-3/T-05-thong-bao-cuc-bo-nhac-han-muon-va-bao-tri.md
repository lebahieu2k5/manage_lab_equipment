# T-05: Thông báo cục bộ nhắc hạn mượn và bảo trì

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Hệ thống |
| Loại | NỀN TẢNG |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | NotificationHelper, ThongBaoActivity |
| Bảng dữ liệu | thong_bao, phieu_muon, thiet_bi |

## Phụ thuộc

- [T-03 Theme, điều hướng theo vai trò và tiện ích dùng chung](../giai-doan-1/T-03-theme-dieu-huong-theo-vai-tro-va-tien-ich-dung-chung.md)

Được dùng bởi: [UC-25 Gia hạn và xử lý phiếu quá hạn](UC-25-gia-han-va-xu-ly-phieu-qua-han.md), [UC-34 Nhắc bảo trì định kỳ](UC-34-nhac-bao-tri-dinh-ky.md)

## Mô tả

Thông báo cục bộ nhắc người dùng về phiếu mượn sắp đến hạn, quá hạn và thiết bị đến kỳ bảo trì. Dùng NotificationManager, channel riêng và kiểm tra quyền POST_NOTIFICATIONS trên Android 13 trở lên.

## Điều kiện trước

- T-03 hoàn thành.

## Luồng chính

1. Tạo NotificationHelper và các channel nhac-tra, bao-tri.
2. Tính danh sách cần nhắc khi app mở hoặc theo WorkManager định kỳ.
3. Hiển thị thông báo; bấm vào mở đúng màn hình chi tiết.
4. Lưu thông báo vào bảng thong_bao để xem lại.

## Luồng thay thế / ngoại lệ

- Chưa được cấp quyền thông báo: hiển thị nhắc trong app.
- Thiết bị tắt thông báo: vẫn ghi vào bảng thong_bao.

## Tiêu chí nghiệm thu

- [ ] Có thông báo trước hạn trả theo cấu hình.
- [ ] Phiếu quá hạn được đánh dấu và nhắc.
- [ ] Thiết bị đến chu kỳ bảo trì được nhắc.
- [ ] Android 13 trở lên xin quyền trước khi gửi.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Có thông báo trước hạn trả theo cấu hình.
- [ ] Tiêu chí nghiệm thu: Phiếu quá hạn được đánh dấu và nhắc.
- [ ] Tiêu chí nghiệm thu: Thiết bị đến chu kỳ bảo trì được nhắc.
- [ ] Tiêu chí nghiệm thu: Android 13 trở lên xin quyền trước khi gửi.
- [ ] Ngoại lệ: Chưa được cấp quyền thông báo: hiển thị nhắc trong app.
- [ ] Ngoại lệ: Thiết bị tắt thông báo: vẫn ghi vào bảng thong_bao.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
