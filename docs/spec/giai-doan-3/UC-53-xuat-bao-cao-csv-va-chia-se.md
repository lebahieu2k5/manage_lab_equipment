# UC-53: Xuất báo cáo CSV và chia sẻ

| | |
| --- | --- |
| Phân hệ | F. Báo cáo & thống kê |
| Module | `ui/report, service/BaoCaoService` |
| Tác nhân | Quản trị, Cán bộ |
| Loại | MỚI |
| Đợt | 3 – Bảo trì, kiểm kê và báo cáo |
| Màn hình | BaoCaoThietBiActivity, BaoCaoMuonTraActivity, BaoCaoBaoTriActivity |
| Bảng dữ liệu | nhat_ky_thao_tac |

## Phụ thuộc

- [UC-50 Thống kê thiết bị theo danh mục, phòng và trạng thái](UC-50-thong-ke-thiet-bi-theo-danh-muc-phong-va-trang-thai.md)
- [UC-51 Báo cáo mượn – trả theo thời gian](UC-51-bao-cao-muon-tra-theo-thoi-gian.md)
- [UC-52 Báo cáo bảo trì và chi phí](UC-52-bao-cao-bao-tri-va-chi-phi.md)
- [T-07 Xuất CSV UTF-8 và chia sẻ tệp](T-07-xuat-csv-utf-8-va-chia-se-tep.md)

Được dùng bởi: không task nào.

## Mô tả

Xuất báo cáo đang xem ra CSV UTF-8 và chia sẻ qua ứng dụng khác. Chỉ người có quyền báo cáo mới dùng được.

## Điều kiện trước

- UC-50, UC-51, UC-52, T-07 hoàn thành.

## Luồng chính

1. Từ màn hình báo cáo, chọn xuất CSV.
2. Sinh file theo bộ lọc hiện tại.
3. Mở hộp thoại chia sẻ hoặc lưu file.
4. Ghi nhật ký xuất báo cáo.

## Luồng thay thế / ngoại lệ

- Không có dữ liệu: chặn xuất và báo lỗi.
- Người dùng huỷ chia sẻ: file vẫn được lưu tạm.

## Tiêu chí nghiệm thu

- [ ] File CSV đúng dữ liệu và bộ lọc.
- [ ] Tiếng Việt hiển thị đúng trong Excel.
- [ ] Chia sẻ được qua FileProvider.
- [ ] Có nhật ký xuất báo cáo.

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

- [ ] Tiêu chí nghiệm thu: File CSV đúng dữ liệu và bộ lọc.
- [ ] Tiêu chí nghiệm thu: Tiếng Việt hiển thị đúng trong Excel.
- [ ] Tiêu chí nghiệm thu: Chia sẻ được qua FileProvider.
- [ ] Tiêu chí nghiệm thu: Có nhật ký xuất báo cáo.
- [ ] Ngoại lệ: Không có dữ liệu: chặn xuất và báo lỗi.
- [ ] Ngoại lệ: Người dùng huỷ chia sẻ: file vẫn được lưu tạm.
- [ ] Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
