<!-- Sinh tự động bằng docs/_nguon/build_spec_md.js. Không sửa tay. -->

# Spec theo task – đợt 1, 2, 3

Mỗi task một file, sinh từ `docs/_nguon/data.js`. Đây là chỗ dev đọc ở bước B2 của [WORKFLOW.md](../WORKFLOW.md).

Bảng xếp theo đợt; trong mỗi đợt xếp theo thứ tự phụ thuộc. Làm từ trên xuống, và task chỉ bắt đầu khi các task nó phụ thuộc đã “Đã kiểm thử” hoặc “Hoàn thành”. Dòng có ⚠ là task phụ thuộc vào task của đợt sau, cần trưởng nhóm quyết định trước khi giao.

| # | Mã | Tên | Đợt | Phân hệ | Loại | Phụ thuộc |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | [T-01](giai-doan-1/T-01-khung-du-an-android-java-va-cau-truc-package.md) | Khung dự án Android Java và cấu trúc package | 1 | G | NỀN TẢNG | — |
| 2 | [T-02](giai-doan-1/T-02-tang-csdl-sqlite-schema-seed-va-nang-cap-phien-ban.md) | Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản | 1 | G | NỀN TẢNG | T-01 |
| 3 | [T-03](giai-doan-1/T-03-theme-dieu-huong-theo-vai-tro-va-tien-ich-dung-chung.md) | Theme, điều hướng theo vai trò và tiện ích dùng chung | 1 | G | NỀN TẢNG | T-01 |
| 4 | [T-04](giai-doan-1/T-04-nhat-ky-thao-tac-dung-chung.md) | Nhật ký thao tác dùng chung | 1 | G | NỀN TẢNG | T-02 |
| 5 | [UC-01](giai-doan-1/UC-01-dang-nhap.md) | Đăng nhập | 1 | A | MỚI | T-01, T-02 |
| 6 | [UC-02](giai-doan-1/UC-02-quan-ly-nguoi-dung-va-vai-tro.md) | Quản lý người dùng và vai trò | 1 | A | MỚI | UC-01 |
| 7 | [UC-03](giai-doan-1/UC-03-doi-mat-khau.md) | Đổi mật khẩu | 1 | A | MỚI | UC-01 |
| 8 | [UC-10](giai-doan-2/UC-10-quan-ly-danh-muc-thiet-bi.md) | Quản lý danh mục thiết bị | 2 | B | MỚI | T-02 |
| 9 | [UC-11](giai-doan-2/UC-11-quan-ly-phong-lab.md) | Quản lý phòng lab | 2 | B | MỚI | T-02 |
| 10 | [UC-12](giai-doan-2/UC-12-danh-sach-tim-kiem-va-loc-thiet-bi.md) | Danh sách, tìm kiếm và lọc thiết bị | 2 | B | MỚI | UC-10, UC-11 |
| 11 | [UC-13](giai-doan-2/UC-13-them-moi-thiet-bi.md) | Thêm mới thiết bị | 2 | B | MỚI | UC-12 |
| 12 | [UC-14](giai-doan-2/UC-14-cap-nhat-va-xoa-mem-thiet-bi.md) | Cập nhật và xoá mềm thiết bị | 2 | B | MỚI | UC-13 |
| 13 | [UC-15](giai-doan-2/UC-15-chi-tiet-thiet-bi-va-lich-su.md) | Chi tiết thiết bị và lịch sử | 2 | B | MỚI | UC-13, T-04 |
| 14 | [UC-16](giai-doan-2/UC-16-nhap-kho-va-dieu-chinh-so-luong.md) | Nhập kho và điều chỉnh số lượng | 2 | B | MỚI | UC-13, T-04 |
| 15 | [UC-20](giai-doan-2/UC-20-tao-phieu-muon-thiet-bi.md) | Tạo phiếu mượn thiết bị | 2 | C | MỚI | UC-12, UC-02 |
| 16 | [UC-21](giai-doan-2/UC-21-duyet-hoac-tu-choi-phieu-muon.md) | Duyệt hoặc từ chối phiếu mượn | 2 | C | MỚI | UC-20 |
| 17 | [UC-22](giai-doan-2/UC-22-giao-thiet-bi-cho-nguoi-muon.md) | Giao thiết bị cho người mượn | 2 | C | MỚI | UC-21 |
| 18 | [UC-23](giai-doan-2/UC-23-tra-thiet-bi-va-ghi-nhan-tinh-trang.md) | Trả thiết bị và ghi nhận tình trạng | 2 | C | MỚI | UC-22 |
| 19 | [UC-24](giai-doan-2/UC-24-danh-sach-va-loc-phieu-muon.md) | Danh sách và lọc phiếu mượn | 2 | C | MỚI | UC-20 |
| 20 | [UC-26](giai-doan-2/UC-26-huy-phieu-muon.md) | Huỷ phiếu mượn | 2 | C | MỚI | UC-20, T-04 |
| 21 | [T-05](giai-doan-3/T-05-thong-bao-cuc-bo-nhac-han-muon-va-bao-tri.md) | Thông báo cục bộ nhắc hạn mượn và bảo trì | 3 | G | NỀN TẢNG | T-03 |
| 22 | [T-06](giai-doan-3/T-06-sao-luu-va-khoi-phuc-csdl-sqlite.md) | Sao lưu và khôi phục CSDL SQLite | 3 | G | NỀN TẢNG | T-02 |
| 23 | [T-07](giai-doan-3/T-07-xuat-csv-utf-8-va-chia-se-tep.md) | Xuất CSV UTF-8 và chia sẻ tệp | 3 | G | NỀN TẢNG | T-03 |
| 24 | [UC-25](giai-doan-3/UC-25-gia-han-va-xu-ly-phieu-qua-han.md) | Gia hạn và xử lý phiếu quá hạn | 3 | C | MỚI | UC-24, T-05 |
| 25 | [UC-30](giai-doan-3/UC-30-tao-phieu-bao-tri-hoac-sua-chua.md) | Tạo phiếu bảo trì hoặc sửa chữa | 3 | D | MỚI | UC-15 |
| 26 | [UC-31](giai-doan-3/UC-31-cap-nhat-tien-do-va-chi-phi-bao-tri.md) | Cập nhật tiến độ và chi phí bảo trì | 3 | D | MỚI | UC-30 |
| 27 | [UC-32](giai-doan-3/UC-32-hoan-tat-bao-tri-va-cap-nhat-thiet-bi.md) | Hoàn tất bảo trì và cập nhật thiết bị | 3 | D | MỚI | UC-31 |
| 28 | [UC-33](giai-doan-3/UC-33-danh-sach-va-loc-phieu-bao-tri.md) | Danh sách và lọc phiếu bảo trì | 3 | D | MỚI | UC-30 |
| 29 | [UC-34](giai-doan-3/UC-34-nhac-bao-tri-dinh-ky.md) | Nhắc bảo trì định kỳ | 3 | D | MỚI | UC-32, T-05 |
| 30 | [UC-40](giai-doan-3/UC-40-tao-dot-kiem-ke.md) | Tạo đợt kiểm kê | 3 | E | MỚI | UC-12 |
| 31 | [UC-41](giai-doan-3/UC-41-ghi-nhan-ket-qua-kiem-ke.md) | Ghi nhận kết quả kiểm kê | 3 | E | MỚI | UC-40 |
| 32 | [UC-42](giai-doan-3/UC-42-chot-dot-kiem-ke-va-bao-cao-chenh-lech.md) | Chốt đợt kiểm kê và báo cáo chênh lệch | 3 | E | MỚI | UC-41, T-04 |
| 33 | [UC-50](giai-doan-3/UC-50-thong-ke-thiet-bi-theo-danh-muc-phong-va-trang-thai.md) | Thống kê thiết bị theo danh mục, phòng và trạng thái | 3 | F | MỚI | UC-12 |
| 34 | [UC-51](giai-doan-3/UC-51-bao-cao-muon-tra-theo-thoi-gian.md) | Báo cáo mượn – trả theo thời gian | 3 | F | MỚI | UC-24 |
| 35 | [UC-52](giai-doan-3/UC-52-bao-cao-bao-tri-va-chi-phi.md) | Báo cáo bảo trì và chi phí | 3 | F | MỚI | UC-33 |
| 36 | [UC-53](giai-doan-3/UC-53-xuat-bao-cao-csv-va-chia-se.md) | Xuất báo cáo CSV và chia sẻ | 3 | F | MỚI | UC-50, UC-51, UC-52, T-07 |
