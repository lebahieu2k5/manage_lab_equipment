# T-03: Theme, điều hướng theo vai trò và tiện ích dùng chung

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Dev |
| Loại | NỀN TẢNG |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | MainActivity, BaseActivity, BaseFragment |
| Bảng dữ liệu | — |

## Phụ thuộc

- [T-01 Khung dự án Android Java và cấu trúc package](T-01-khung-du-an-android-java-va-cau-truc-package.md)

Được dùng bởi: [T-05 Thông báo cục bộ nhắc hạn mượn và bảo trì](../giai-doan-3/T-05-thong-bao-cuc-bo-nhac-han-muon-va-bao-tri.md), [T-07 Xuất CSV UTF-8 và chia sẻ tệp](../giai-doan-3/T-07-xuat-csv-utf-8-va-chia-se-tep.md)

## Mô tả

Tạo theme Material, màu trạng thái, icon, điều hướng theo vai trò và các tiện ích dùng chung: định dạng ngày, tiền, kiểm tra dữ liệu và hiển thị thông báo.

## Điều kiện trước

- T-01 hoàn thành.

## Luồng chính

1. Định nghĩa theme sáng/tối và bộ màu trạng thái.
2. Tạo màn hình chính với bottom navigation hoặc drawer theo vai trò.
3. Viết Validator, DateUtils, MoneyUtils và UiUtils.
4. Tạo BaseActivity/BaseFragment xử lý session và thông báo chung.

## Luồng thay thế / ngoại lệ

- Người dùng chưa đăng nhập: chuyển về UC-01.
- Vai trò không có mục nào: hiển thị màn hình trống có hướng dẫn.

## Tiêu chí nghiệm thu

- [ ] Màn hình chính hiển thị đúng mục theo vai trò.
- [ ] Định dạng ngày dd/MM/yyyy và tiền VND có unit test.
- [ ] Không hard-code màu hoặc chuỗi hiển thị trong Activity.
- [ ] Điều hướng bằng Intent tường minh, không dùng tên class dạng chuỗi.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Màn hình chính hiển thị đúng mục theo vai trò.
- [ ] Tiêu chí nghiệm thu: Định dạng ngày dd/MM/yyyy và tiền VND có unit test.
- [ ] Tiêu chí nghiệm thu: Không hard-code màu hoặc chuỗi hiển thị trong Activity.
- [ ] Tiêu chí nghiệm thu: Điều hướng bằng Intent tường minh, không dùng tên class dạng chuỗi.
- [ ] Ngoại lệ: Người dùng chưa đăng nhập: chuyển về UC-01.
- [ ] Ngoại lệ: Vai trò không có mục nào: hiển thị màn hình trống có hướng dẫn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
