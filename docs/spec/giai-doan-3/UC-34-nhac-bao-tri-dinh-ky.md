# UC-34: Nhắc bảo trì định kỳ

| | |
| --- | --- |
| Phân hệ | D. Bảo trì & sửa chữa |
| Module | `ui/maintenance, service/BaoTriService` |
| Tác nhân | Quản trị, Cán bộ, Hệ thống |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoTriCauHinhActivity, ThongBaoActivity |
| Bảng dữ liệu | thiet_bi, phieu_bao_tri, thong_bao |

## Phụ thuộc

- [UC-32 Hoàn tất bảo trì và cập nhật thiết bị](UC-32-hoan-tat-bao-tri-va-cap-nhat-thiet-bi.md)
- [T-05 Thông báo cục bộ nhắc hạn mượn và bảo trì](T-05-thong-bao-cuc-bo-nhac-han-muon-va-bao-tri.md)

Được dùng bởi: không task nào.

## Mô tả

Cấu hình chu kỳ bảo trì định kỳ cho thiết bị và nhắc khi đến hạn. Hệ thống tính ngày đến hạn từ lần bảo trì cuối và chu kỳ tháng.

## Điều kiện trước

- UC-32, T-05 hoàn thành.

## Luồng chính

1. Cấu hình chu kỳ bảo trì trong chi tiết thiết bị hoặc danh mục.
2. Tác vụ kiểm tra hằng ngày tính thiết bị đến hạn.
3. Tạo thông báo nhắc và ghi vào bảng thong_bao.
4. Cán bộ có thể tạo phiếu bảo trì từ thông báo.

## Luồng thay thế / ngoại lệ

- Thiết bị chưa từng bảo trì: tính từ ngày mua.
- Chu kỳ bằng 0: tắt nhắc.

## Tiêu chí nghiệm thu

- [ ] Thiết bị đến hạn được nhắc đúng.
- [ ] Tắt chu kỳ thì không nhắc.
- [ ] Từ thông báo tạo được phiếu bảo trì.
- [ ] Cấu hình lưu trong CSDL.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Thiết bị đến hạn được nhắc đúng.
- [ ] Tiêu chí nghiệm thu: Tắt chu kỳ thì không nhắc.
- [ ] Tiêu chí nghiệm thu: Từ thông báo tạo được phiếu bảo trì.
- [ ] Tiêu chí nghiệm thu: Cấu hình lưu trong CSDL.
- [ ] Ngoại lệ: Thiết bị chưa từng bảo trì: tính từ ngày mua.
- [ ] Ngoại lệ: Chu kỳ bằng 0: tắt nhắc.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
