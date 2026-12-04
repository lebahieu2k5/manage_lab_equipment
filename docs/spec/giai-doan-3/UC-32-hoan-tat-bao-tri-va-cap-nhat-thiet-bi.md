# UC-32: Hoàn tất bảo trì và cập nhật thiết bị

| | |
| --- | --- |
| Phân hệ | D. Bảo trì & sửa chữa |
| Module | `ui/maintenance, service/BaoTriService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoTriDetailActivity |
| Bảng dữ liệu | phieu_bao_tri, thiet_bi, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-31 Cập nhật tiến độ và chi phí bảo trì](UC-31-cap-nhat-tien-do-va-chi-phi-bao-tri.md)

Được dùng bởi: [UC-34 Nhắc bảo trì định kỳ](UC-34-nhac-bao-tri-dinh-ky.md)

## Mô tả

Hoàn tất bảo trì: chốt chi phí, ghi ngày kết thúc và đưa thiết bị về trạng thái phù hợp (sẵn sàng, hỏng hoặc thanh lý).

## Điều kiện trước

- UC-31 hoàn thành.

## Luồng chính

1. Mở phiếu đang sửa.
2. Nhập kết quả và chi phí cuối cùng.
3. Chọn trạng thái mới của thiết bị.
4. Chuyển phiếu sang hoan_thanh, cập nhật thiết bị và ghi nhật ký.

## Luồng thay thế / ngoại lệ

- Không sửa được: chọn trạng thái hỏng hoặc thanh lý.
- Thiếu chi phí: cảnh báo nhưng cho phép nếu có lý do.

## Tiêu chí nghiệm thu

- [ ] Phiếu chuyển sang hoan_thanh.
- [ ] Thiết bị được cập nhật trạng thái đúng.
- [ ] Chi phí cuối cùng được lưu.
- [ ] Có nhật ký.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Phiếu chuyển sang hoan_thanh.
- [ ] Tiêu chí nghiệm thu: Thiết bị được cập nhật trạng thái đúng.
- [ ] Tiêu chí nghiệm thu: Chi phí cuối cùng được lưu.
- [ ] Tiêu chí nghiệm thu: Có nhật ký.
- [ ] Ngoại lệ: Không sửa được: chọn trạng thái hỏng hoặc thanh lý.
- [ ] Ngoại lệ: Thiếu chi phí: cảnh báo nhưng cho phép nếu có lý do.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
