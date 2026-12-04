# UC-31: Cập nhật tiến độ và chi phí bảo trì

| | |
| --- | --- |
| Phân hệ | D. Bảo trì & sửa chữa |
| Module | `ui/maintenance, service/BaoTriService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoTriDetailActivity |
| Bảng dữ liệu | phieu_bao_tri, nhat_ky_thao_tac |

## Phụ thuộc

- [UC-30 Tạo phiếu bảo trì hoặc sửa chữa](UC-30-tao-phieu-bao-tri-hoac-sua-chua.md)

Được dùng bởi: [UC-32 Hoàn tất bảo trì và cập nhật thiết bị](UC-32-hoan-tat-bao-tri-va-cap-nhat-thiet-bi.md)

## Mô tả

Cập nhật tiến độ phiếu bảo trì: trạng thái, chi phí thực tế, nhà cung cấp, ghi chú và ngày kết thúc dự kiến.

## Điều kiện trước

- UC-30 hoàn thành.

## Luồng chính

1. Mở phiếu bảo trì.
2. Cập nhật trạng thái tiep_nhan sang dang_sua.
3. Nhập chi phí thực tế và ghi chú.
4. Lưu thay đổi, ghi nhật ký trước/sau.

## Luồng thay thế / ngoại lệ

- Phiếu đã hoàn thành: không sửa chi phí.
- Chi phí âm: chặn.

## Tiêu chí nghiệm thu

- [ ] Cập nhật được trạng thái và chi phí.
- [ ] Không sửa được phiếu đã chốt.
- [ ] Nhật ký lưu đúng thay đổi.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: Cập nhật được trạng thái và chi phí.
- [ ] Tiêu chí nghiệm thu: Không sửa được phiếu đã chốt.
- [ ] Tiêu chí nghiệm thu: Nhật ký lưu đúng thay đổi.
- [ ] Ngoại lệ: Phiếu đã hoàn thành: không sửa chi phí.
- [ ] Ngoại lệ: Chi phí âm: chặn.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
