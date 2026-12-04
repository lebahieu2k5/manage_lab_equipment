# T-04: Nhật ký thao tác dùng chung

| | |
| --- | --- |
| Phân hệ | G. Nền tảng |
| Module | `core, data, service, util` |
| Tác nhân | Hệ thống, Quản trị |
| Loại | NỀN TẢNG |
| Đợt | 1 – Nền tảng và tài khoản |
| Màn hình | NhatKyActivity, NhatKyService |
| Bảng dữ liệu | nhat_ky_thao_tac |

## Phụ thuộc

- [T-02 Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản](T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md)

Được dùng bởi: [UC-15 Chi tiết thiết bị và lịch sử](../giai-doan-2/UC-15-chi-tiet-thiet-bi-va-lich-su.md), [UC-16 Nhập kho và điều chỉnh số lượng](../giai-doan-2/UC-16-nhap-kho-va-dieu-chinh-so-luong.md), [UC-26 Huỷ phiếu mượn](../giai-doan-2/UC-26-huy-phieu-muon.md), [UC-42 Chốt đợt kiểm kê và báo cáo chênh lệch](../giai-doan-3/UC-42-chot-dot-kiem-ke-va-bao-cao-chenh-lech.md)

## Mô tả

Dịch vụ ghi nhật ký thao tác dùng chung. Mọi thao tác thêm, sửa, xoá, đổi trạng thái gọi NhatKyService để lưu người thực hiện, hành động, đối tượng và dữ liệu trước/sau.

## Điều kiện trước

- T-02 hoàn thành.

## Luồng chính

1. Tạo bảng nhat_ky_thao_tac và model NhatKy.
2. Viết NhatKyService.ghi(userId, hanhDong, loaiDoiTuong, maDoiTuong, truoc, sau).
3. Gọi service từ các Service nghiệp vụ trong cùng transaction.
4. Tạo màn hình xem nhật ký cho quản trị, lọc theo thời gian và đối tượng.

## Luồng thay thế / ngoại lệ

- Ghi nhật ký lỗi: không chặn nghiệp vụ chính nhưng ghi log kỹ thuật.
- Người dùng đã bị xoá: vẫn lưu user_id và hiển thị mã.

## Tiêu chí nghiệm thu

- [ ] Mọi thao tác ghi dữ liệu ở các task sau đều tạo bản ghi nhật ký.
- [ ] Nhật ký chỉ ghi thêm, không sửa và không xoá.
- [ ] Quản trị xem và lọc được nhật ký.
- [ ] Dữ liệu trước/sau chỉ chứa các trường thay đổi.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Mọi thao tác ghi dữ liệu ở các task sau đều tạo bản ghi nhật ký.
- [ ] Tiêu chí nghiệm thu: Nhật ký chỉ ghi thêm, không sửa và không xoá.
- [ ] Tiêu chí nghiệm thu: Quản trị xem và lọc được nhật ký.
- [ ] Tiêu chí nghiệm thu: Dữ liệu trước/sau chỉ chứa các trường thay đổi.
- [ ] Ngoại lệ: Ghi nhật ký lỗi: không chặn nghiệp vụ chính nhưng ghi log kỹ thuật.
- [ ] Ngoại lệ: Người dùng đã bị xoá: vẫn lưu user_id và hiển thị mã.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
