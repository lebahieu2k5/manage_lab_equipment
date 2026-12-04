# T-07: Xuất CSV UTF-8 và chia sẻ tệp

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Dev |
| Loại | NỀN TẢNG |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | CsvWriter, FileProvider |
| Bảng dữ liệu | — |

## Phụ thuộc

- [T-03 Theme, điều hướng theo vai trò và tiện ích dùng chung](../giai-doan-1/T-03-theme-dieu-huong-theo-vai-tro-va-tien-ich-dung-chung.md)

Được dùng bởi: [UC-53 Xuất báo cáo CSV và chia sẻ](UC-53-xuat-bao-cao-csv-va-chia-se.md)

## Mô tả

Tiện ích xuất CSV UTF-8 có BOM để mở đúng tiếng Việt trong Excel, và chia sẻ tệp qua FileProvider. Dùng chung cho các báo cáo ở phân hệ F.

## Điều kiện trước

- T-03 hoàn thành.

## Luồng chính

1. Viết CsvWriter nhận tiêu đề và danh sách dòng.
2. Ghi file vào bộ nhớ trong hoặc cache với BOM UTF-8.
3. Khai báo FileProvider và tạo Intent chia sẻ.
4. Trả về đường dẫn và tên file cho màn hình báo cáo.

## Luồng thay thế / ngoại lệ

- Không có ứng dụng chia sẻ: lưu file và báo đường dẫn.
- Ghi file lỗi: báo lỗi, không crash.

## Tiêu chí nghiệm thu

- [ ] File CSV mở bằng Excel hiển thị đúng tiếng Việt.
- [ ] Có thể chia sẻ qua các ứng dụng trên máy.
- [ ] Tên file có tiền tố báo cáo và ngày xuất.
- [ ] Không ghi dữ liệu ngoài phạm vi báo cáo đang xem.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: File CSV mở bằng Excel hiển thị đúng tiếng Việt.
- [ ] Tiêu chí nghiệm thu: Có thể chia sẻ qua các ứng dụng trên máy.
- [ ] Tiêu chí nghiệm thu: Tên file có tiền tố báo cáo và ngày xuất.
- [ ] Tiêu chí nghiệm thu: Không ghi dữ liệu ngoài phạm vi báo cáo đang xem.
- [ ] Ngoại lệ: Không có ứng dụng chia sẻ: lưu file và báo đường dẫn.
- [ ] Ngoại lệ: Ghi file lỗi: báo lỗi, không crash.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
