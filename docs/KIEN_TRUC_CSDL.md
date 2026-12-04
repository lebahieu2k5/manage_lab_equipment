# Kiến trúc cơ sở dữ liệu – QLCSVC Lab (SQLite)

Tài liệu mô tả CSDL của ứng dụng Android: quy ước, các nhóm bảng, quan hệ, chỉ mục, seed và cách nâng cấp schema.

Cập nhật: 04/12/2026.

**Tình trạng: đã chốt cho phạm vi bài tập lớn.**

- Schema thật là các câu lệnh trong `DatabaseHelper`. Tài liệu này mô tả ý đồ và các cột chính.
- Mọi thay đổi schema phải tăng `DATABASE_VERSION` và viết nhánh `onUpgrade` tương ứng.
- Các cột đánh dấu **(đề xuất)** có thể điều chỉnh khi làm task, nhưng phải cập nhật tài liệu và `data.js` nếu làm đổi tiêu chí nghiệm thu.

## 1. Tổng quan

Một CSDL SQLite duy nhất tên `qlcsvc_lab.db`, lưu trong thư mục `databases/` của ứng dụng. Bảng chia theo nhóm:

| Nhóm | Bảng | Phân hệ / task |
| --- | --- | --- |
| Tài khoản | `users` | A (UC-01 → UC-03) |
| Danh mục, cấu hình | `danh_muc_thiet_bi`, `phong_lab`, `cau_hinh` | B (UC-10, UC-11), G |
| Thiết bị | `thiet_bi`, `lich_su_kho` | B (UC-12 → UC-16) |
| Mượn – trả | `phieu_muon`, `phieu_muon_chi_tiet` | C (UC-20 → UC-26) |
| Bảo trì | `phieu_bao_tri` | D (UC-30 → UC-34) |
| Kiểm kê | `dot_kiem_ke`, `kiem_ke_chi_tiet` | E (UC-40 → UC-42) |
| Nền tảng | `nhat_ky_thao_tac`, `thong_bao` | G (T-04, T-05) |

## 2. Quy ước

### 2.1. Quy ước chung (QĐ-07)

- Tên bảng và cột: snake_case tiếng Việt không dấu.
- Khoá chính: `id INTEGER PRIMARY KEY AUTOINCREMENT`.
- Có khoá ngoại thật; bật `PRAGMA foreign_keys = ON` trong `onConfigure`.
- Mọi bảng có `created_at`, `updated_at`; bảng nghiệp vụ có `deleted_at` (xoá mềm).
- Ngày lưu `TEXT` dạng `yyyy-MM-dd`; ngày giờ `yyyy-MM-dd HH:mm:ss`.
- Cờ đúng/sai: `INTEGER NOT NULL DEFAULT 0`.
- Tiền: `INTEGER` đồng Việt Nam, không dùng số thực.
- Trạng thái: `TEXT` với hằng số Java; không dùng `ENUM`, không dùng `CHECK` phức tạp.
- JSON (nếu cần) lưu `TEXT` và chỉ đọc/ghi nguyên khối, không truy vấn bên trong.
- Thao tác ghi nhiều bảng nằm trong transaction.
- Xoá mềm: đặt `deleted_at`; truy vấn mặc định lọc `deleted_at IS NULL`.
- Bảng con thuần tuý (`*_chi_tiet`) và bảng lịch sử (`lich_su_kho`) không có `deleted_at`; chúng xoá theo cha hoặc chỉ ghi thêm.
- Nhật ký thao tác chỉ ghi thêm, không sửa, không xoá.

### 2.2. Quy ước chi tiết

| Việc | Quy ước |
| --- | --- |
| Khoá ngoại | Mặc định `ON DELETE RESTRICT`; bảng con thuần tuý dùng `CASCADE` |
| Mã nghiệp vụ | `VARCHAR`/`TEXT` có `UNIQUE`, ví dụ `ma_thiet_bi`, `ma_phieu` |
| Mã sinh viên/người dùng | Không áp dụng; người dùng dùng `username` |
| Số lượng | `INTEGER NOT NULL DEFAULT 0`, không âm |
| Đơn giá, chi phí | `INTEGER` đồng |
| Tệp | Chỉ lưu tên tệp và đường dẫn tương đối; không lưu blob trong SQLite |
| Charset | SQLite mặc định UTF-8; chuỗi tiếng Việt lưu trực tiếp |
| Thời gian | Dùng giờ máy; không lưu timezone |

## 3. Sơ đồ quan hệ

```mermaid
erDiagram
    users ||--o{ phieu_muon : "người mượn"
    users ||--o{ phieu_muon : "người duyệt"
    users ||--o{ nhat_ky_thao_tac : "thực hiện"
    users ||--o{ thong_bao : "nhận"
    danh_muc_thiet_bi ||--o{ thiet_bi : "phân loại"
    phong_lab ||--o{ thiet_bi : "đặt tại"
    thiet_bi ||--o{ phieu_muon_chi_tiet : "được mượn"
    phieu_muon ||--o{ phieu_muon_chi_tiet : "gồm"
    thiet_bi ||--o{ phieu_bao_tri : "bảo trì"
    thiet_bi ||--o{ lich_su_kho : "biến động"
    thiet_bi ||--o{ kiem_ke_chi_tiet : "kiểm kê"
    dot_kiem_ke ||--o{ kiem_ke_chi_tiet : "gồm"
```

## 4. Tài khoản

### `users`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `username` | TEXT UNIQUE NOT NULL | Tên đăng nhập |
| `password_hash` | TEXT NOT NULL | Hash PBKDF2WithHmacSHA256 |
| `password_salt` | TEXT NOT NULL | Salt ngẫu nhiên, lưu riêng |
| `ho_ten` | TEXT NOT NULL | |
| `email` | TEXT | Có thể NULL |
| `sdt` | TEXT | Có thể NULL |
| `vai_tro` | TEXT NOT NULL | `quantri`, `canbo`, `giangvien` |
| `dang_hoat_dong` | INTEGER NOT NULL DEFAULT 1 | 0 là bị khoá |
| `bat_buoc_doi_mk` | INTEGER NOT NULL DEFAULT 0 | 1 là bắt buộc đổi |
| `lan_dang_nhap_cuoi` | TEXT | NULL nếu chưa đăng nhập |
| `created_at` | TEXT NOT NULL | |
| `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm |

Không lưu mật khẩu rõ. Hàm băm nằm trong `AuthService`, không nằm trong DAO.

## 5. Danh mục và cấu hình

### `danh_muc_thiet_bi`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_danh_muc` | TEXT UNIQUE NOT NULL | Ví dụ `MT`, `NET`, `DO` |
| `ten` | TEXT NOT NULL | |
| `mo_ta` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm; không xoá nếu còn thiết bị |

### `phong_lab`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_phong` | TEXT UNIQUE NOT NULL | Ví dụ `LAB-A101` |
| `ten_phong` | TEXT NOT NULL | |
| `toa_nha` | TEXT | |
| `tang` | INTEGER | |
| `suc_chua` | INTEGER | Số người tối đa |
| `ghi_chu` | TEXT | |
| `dang_su_dung` | INTEGER NOT NULL DEFAULT 1 | Ngừng dùng thì ẩn khỏi form chọn |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | |

### `cau_hinh`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `khoa` | TEXT UNIQUE NOT NULL | Ví dụ `so_ngay_nhac_tra_truoc` |
| `gia_tri` | TEXT | Lưu dạng chuỗi, Service ép kiểu |
| `mo_ta` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |

Các khoá seed gợi ý:

| Khoá | Giá trị mặc định | Ý nghĩa |
| --- | --- | --- |
| `so_ngay_nhac_tra_truoc` | `2` | Nhắc trước hạn trả bao nhiêu ngày |
| `chu_ky_bao_tri_mac_dinh` | `6` | Chu kỳ bảo trì mặc định (tháng) |
| `ten_don_vi` | `Phòng thí nghiệm` | Hiển thị trên báo cáo |
| `cho_phep_tra_thieu` | `0` | 1 là cho phép ghi nhận trả thiếu |

## 6. Thiết bị

### `thiet_bi`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_thiet_bi` | TEXT UNIQUE NOT NULL | Mã in trên nhãn |
| `ten` | TEXT NOT NULL | |
| `danh_muc_id` | INTEGER FK `danh_muc_thiet_bi` | |
| `phong_id` | INTEGER FK `phong_lab` | Vị trí hiện tại |
| `don_vi` | TEXT | Cái, bộ, chiếc… |
| `so_luong_tong` | INTEGER NOT NULL DEFAULT 0 | Tổng sở hữu |
| `so_luong_kha_dung` | INTEGER NOT NULL DEFAULT 0 | Có thể cho mượn ngay |
| `hang_san_xuat` | TEXT | |
| `model` | TEXT | |
| `so_serial` | TEXT | |
| `ngay_mua` | TEXT | `yyyy-MM-dd`, có thể NULL |
| `gia_mua` | INTEGER | Đồng, có thể NULL |
| `han_bao_hanh` | TEXT | `yyyy-MM-dd`, có thể NULL |
| `trang_thai` | TEXT NOT NULL | `san_sang`, `dang_muon`, `dang_bao_tri`, `hong`, `thanh_ly` |
| `muc_do_hong` | TEXT | NULL, ví dụ `nhe`, `nang` |
| `chu_ky_bao_tri_thang` | INTEGER | NULL là dùng mặc định; 0 là tắt nhắc |
| `lan_bao_tri_cuoi` | TEXT | `yyyy-MM-dd`, có thể NULL |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm |

Ràng buộc nghiệp vụ (kiểm tra ở Service, không chỉ trong SQL):

- `so_luong_kha_dung` từ 0 đến `so_luong_tong`.
- Không giảm `so_luong_tong` xuống dưới số đang mượn.
- `so_luong_kha_dung` chỉ giảm khi giao thiết bị, tăng khi nhận trả hoặc điều chỉnh kho.

Với thiết bị có số lượng lớn hơn 1, `trang_thai` mô tả tình trạng chung của cả bản ghi; `so_luong_kha_dung` là nguồn chính để kiểm tra mượn. Ví dụ một bản ghi 10 máy có 3 máy đang cho mượn vẫn có thể ở trạng thái `san_sang` với `so_luong_kha_dung = 7`.

### `lich_su_kho`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `thiet_bi_id` | INTEGER FK `thiet_bi` | |
| `loai` | TEXT NOT NULL | `nhap`, `dieu_chinh`, `thanh_ly` |
| `so_luong_thay_doi` | INTEGER NOT NULL | Dương là tăng, âm là giảm |
| `so_luong_truoc` | INTEGER NOT NULL | Tổng trước khi đổi |
| `so_luong_sau` | INTEGER NOT NULL | Tổng sau khi đổi |
| `ly_do` | TEXT NOT NULL | |
| `nguoi_thuc_hien_id` | INTEGER FK `users` | |
| `created_at`, `updated_at` | TEXT NOT NULL | |

## 7. Mượn – trả

### `phieu_muon`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_phieu` | TEXT UNIQUE NOT NULL | Sinh tự động, ví dụ `PM-20261204-001` |
| `nguoi_muon_id` | INTEGER FK `users` | |
| `nguoi_duyet_id` | INTEGER FK `users` | NULL khi chưa duyệt |
| `nguoi_giao_id` | INTEGER FK `users` | NULL khi chưa giao |
| `thoi_gian_muon` | TEXT NOT NULL | `yyyy-MM-dd HH:mm:ss` |
| `thoi_gian_hen_tra` | TEXT NOT NULL | |
| `thoi_gian_tra_thuc_te` | TEXT | NULL khi chưa trả |
| `trang_thai` | TEXT NOT NULL | `cho_duyet`, `da_duyet`, `dang_muon`, `da_tra`, `tu_choi`, `da_huy` |
| `qua_han` | INTEGER NOT NULL DEFAULT 0 | Cờ, không phải trạng thái |
| `ly_do_tu_choi` | TEXT | Bắt buộc khi `tu_choi` |
| `ly_do_huy` | TEXT | Bắt buộc khi người dùng huỷ phiếu |
| `ly_do_gia_han` | TEXT | Lý do khi gia hạn thời gian trả |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm; thực tế dùng trạng thái huỷ |

### `phieu_muon_chi_tiet`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `phieu_muon_id` | INTEGER FK `phieu_muon` ON DELETE CASCADE | |
| `thiet_bi_id` | INTEGER FK `thiet_bi` | |
| `so_luong` | INTEGER NOT NULL | > 0 |
| `tinh_trang_khi_muon` | TEXT | Tình trạng lúc giao |
| `tinh_trang_khi_tra` | TEXT | Tình trạng lúc nhận lại |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |

Ràng buộc: `UNIQUE(phieu_muon_id, thiet_bi_id)` để một thiết bị chỉ xuất hiện một dòng trong phiếu.

## 8. Bảo trì

### `phieu_bao_tri`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_phieu` | TEXT UNIQUE NOT NULL | Ví dụ `BT-20261204-001` |
| `thiet_bi_id` | INTEGER FK `thiet_bi` | |
| `nguoi_tao_id` | INTEGER FK `users` | |
| `loai` | TEXT NOT NULL | `dinh_ky`, `sua_chua` |
| `mo_ta` | TEXT NOT NULL | |
| `ngay_bat_dau` | TEXT NOT NULL | `yyyy-MM-dd` |
| `ngay_ket_thuc` | TEXT | NULL khi chưa xong |
| `chi_phi_du_kien` | INTEGER | Đồng |
| `chi_phi_thuc_te` | INTEGER | Đồng |
| `nha_cung_cap` | TEXT | |
| `trang_thai` | TEXT NOT NULL | `tiep_nhan`, `dang_sua`, `hoan_thanh`, `huy` |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm; thực tế dùng trạng thái huỷ |

Không tạo phiếu bảo trì cho thiết bị đang mượn. Khi hoàn tất, cập nhật `thiet_bi.trang_thai` và `lan_bao_tri_cuoi` nếu là bảo trì định kỳ.

## 9. Kiểm kê

### `dot_kiem_ke`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `ma_dot` | TEXT UNIQUE NOT NULL | Ví dụ `KK-20261204-001` |
| `ten` | TEXT NOT NULL | |
| `pham_vi_phong_id` | INTEGER FK `phong_lab` | NULL là tất cả phòng |
| `pham_vi_danh_muc_id` | INTEGER FK `danh_muc_thiet_bi` | NULL là tất cả danh mục |
| `ngay_bat_dau` | TEXT NOT NULL | |
| `ngay_ket_thuc` | TEXT | |
| `nguoi_tao_id` | INTEGER FK `users` | |
| `trang_thai` | TEXT NOT NULL | `dang_kiem_ke`, `da_chot`, `da_huy` |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |
| `deleted_at` | TEXT | Xoá mềm; thực tế dùng trạng thái huỷ |

### `kiem_ke_chi_tiet`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `dot_kiem_ke_id` | INTEGER FK `dot_kiem_ke` ON DELETE CASCADE | |
| `thiet_bi_id` | INTEGER FK `thiet_bi` | |
| `so_luong_he_thong` | INTEGER NOT NULL | Chụp tại thời điểm tạo đợt |
| `so_luong_thuc_te` | INTEGER | NULL là chưa kiểm |
| `chenh_lech` | INTEGER | `so_luong_thuc_te - so_luong_he_thong` |
| `tinh_trang` | TEXT | |
| `ghi_chu` | TEXT | |
| `created_at`, `updated_at` | TEXT NOT NULL | |

Ràng buộc: `UNIQUE(dot_kiem_ke_id, thiet_bi_id)`.

## 10. Nhật ký và thông báo

### `nhat_ky_thao_tac`

Chỉ ghi thêm. Có `updated_at` cho đúng QĐ-07 nhưng không cập nhật; không có `deleted_at`.

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `user_id` | INTEGER FK `users` | NULL nếu do hệ thống |
| `hanh_dong` | TEXT NOT NULL | Ví dụ `phieu_muon.duyet` |
| `loai_doi_tuong` | TEXT NOT NULL | Ví dụ `phieu_muon` |
| `ma_doi_tuong` | TEXT | Mã hoặc id đối tượng |
| `du_lieu_truoc` | TEXT | JSON, chỉ trường thay đổi |
| `du_lieu_sau` | TEXT | JSON, chỉ trường thay đổi |
| `thoi_gian` | TEXT NOT NULL | `yyyy-MM-dd HH:mm:ss` |
| `created_at`, `updated_at` | TEXT NOT NULL | |

### `thong_bao`

| Cột | Kiểu | Ghi chú |
| --- | --- | --- |
| `id` | INTEGER PK | |
| `user_id` | INTEGER FK `users` | NULL là thông báo chung |
| `tieu_de` | TEXT NOT NULL | |
| `noi_dung` | TEXT NOT NULL | |
| `loai` | TEXT NOT NULL | `nhac_tra`, `qua_han`, `bao_tri` |
| `da_doc` | INTEGER NOT NULL DEFAULT 0 | |
| `lien_ket_loai` | TEXT | `phieu_muon`, `thiet_bi`, … |
| `lien_ket_id` | INTEGER | Id của đối tượng liên quan |
| `created_at`, `updated_at` | TEXT NOT NULL | |

## 11. Chỉ mục

| Bảng | Chỉ mục | Mục đích |
| --- | --- | --- |
| `users` | `username` (UNIQUE) | Đăng nhập |
| `thiet_bi` | `ma_thiet_bi` (UNIQUE) | Tìm theo mã |
| `thiet_bi` | `(danh_muc_id, phong_id, trang_thai)` | Lọc danh sách |
| `thiet_bi` | `deleted_at` | Lọc xoá mềm |
| `phieu_muon` | `ma_phieu` (UNIQUE) | Tra cứu |
| `phieu_muon` | `(trang_thai, thoi_gian_hen_tra)` | Danh sách, quá hạn |
| `phieu_muon` | `nguoi_muon_id` | Phiếu của tôi |
| `phieu_muon_chi_tiet` | `(phieu_muon_id, thiet_bi_id)` (UNIQUE) | Chi tiết phiếu |
| `phieu_bao_tri` | `(trang_thai, ngay_bat_dau)` | Danh sách bảo trì |
| `phieu_bao_tri` | `thiet_bi_id` | Lịch sử thiết bị |
| `dot_kiem_ke` | `(trang_thai, ngay_bat_dau)` | Danh sách đợt |
| `kiem_ke_chi_tiet` | `(dot_kiem_ke_id, thiet_bi_id)` (UNIQUE) | Chi tiết đợt |
| `nhat_ky_thao_tac` | `(loai_doi_tuong, ma_doi_tuong)` | Tra lịch sử đối tượng |
| `nhat_ky_thao_tac` | `(user_id, created_at)` | Tra theo người dùng |
| `thong_bao` | `(user_id, da_doc)` | Hộp thư |

## 12. Phiên bản schema và migration

`DatabaseHelper` khai báo:

```java
public static final int DATABASE_VERSION = 1;
public static final String DATABASE_NAME = "qlcsvc_lab.db";
```

- Lần đầu mở app: `onCreate` tạo bảng, chỉ mục và seed.
- Khi tăng phiên bản: `onUpgrade` chạy lần lượt các bước từ phiên bản cũ đến mới.
- Không sửa `onCreate` của phiên bản đã phát hành để thêm bảng; tạo bước nâng cấp mới.
- Mỗi bước nâng cấp nằm trong transaction; lỗi thì rollback và ghi log.
- `onDowngrade` mặc định ném lỗi; không hạ phiên bản CSDL.
- Ghi `PRAGMA user_version` bằng `DATABASE_VERSION` sau khi tạo/nâng cấp thành công.

Ví dụ khung:

```java
@Override
public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    for (int v = oldVersion + 1; v <= newVersion; v++) {
        switch (v) {
            case 2:
                // db.execSQL("ALTER TABLE ...");
                break;
            default:
                throw new IllegalStateException("Chưa có bước nâng cấp cho phiên bản " + v);
        }
    }
}
```

## 13. Seed dữ liệu

Seed chạy trong `onCreate`, dùng `INSERT OR IGNORE` để chạy lại không tạo trùng.

| Bảng | Dữ liệu |
| --- | --- |
| `users` | `admin` / `Admin@123` (bắt buộc đổi), `canbo01` / `Canbo@123`, `giangvien01` / `Giangvien@123` |
| `danh_muc_thiet_bi` | Máy tính, Thiết bị mạng, Thiết bị điện tử, Dụng cụ đo, Thiết bị an toàn |
| `phong_lab` | `LAB-A101`, `LAB-A102`, `LAB-B201` |
| `thiet_bi` | Khoảng 10 thiết bị mẫu: máy tính, switch, router, đồng hồ vạn năng, máy hiện sóng… |
| `cau_hinh` | `so_ngay_nhac_tra_truoc`, `chu_ky_bao_tri_mac_dinh`, `ten_don_vi`, `cho_phep_tra_thieu` |

Mật khẩu seed phải được băm bằng cùng hàm với đăng nhập. Không hard-code mật khẩu trong DAO; đặt hằng số trong `Constants` hoặc `SeedData` và ghi rõ đây là tài khoản demo. Bộ seed Docker dùng PBKDF2-HMAC-SHA256, 120.000 vòng lặp, salt 16 byte và hash 32 byte, lưu dạng hex.

Bản Docker trong [`docker/sqlite/`](../docker/sqlite/README.md) tạo CSDL phát triển từ đúng schema và seed này, dùng để đối chiếu, thử truy vấn hoặc kiểm tra dữ liệu mẫu trước khi viết app.

## 14. Sao lưu và khôi phục

- Trước khi sao lưu: đóng mọi kết nối đang mở hoặc dùng cùng một kết nối quản lý; gọi `PRAGMA wal_checkpoint(FULL)` nếu bật WAL.
- Sao lưu: copy `qlcsvc_lab.db` ra vị trí người dùng chọn qua SAF.
- Khôi phục:
  1. Kiểm tra tệp là SQLite hợp lệ và có các bảng bắt buộc.
  2. So sánh `PRAGMA user_version` với `DATABASE_VERSION`; từ chối nếu cao hơn.
  3. Sao lưu CSDL hiện tại trước khi ghi đè.
  4. Ghi đè trong điều kiện không có thao tác ghi khác.
- Không đưa tệp CSDL thật vào repo hoặc dùng làm dữ liệu test.

## 15. Dữ liệu nhạy cảm và dung lượng

- Dữ liệu nhạy cảm: họ tên, email, số điện thoại người dùng; lịch sử mượn và ghi chú hư hỏng.
- Không ghi log mật khẩu, hash, salt hoặc thông tin cá nhân đầy đủ.
- Dữ liệu bài tập lớn nhỏ: vài trăm thiết bị, vài nghìn phiếu là đủ. Không cần tối ưu phân trang phức tạp; danh sách dùng `LIMIT/OFFSET` khi cần.
- Bảng tăng nhanh nhất là `nhat_ky_thao_tac`; có thể dọn theo thời gian nếu có yêu cầu, nhưng mặc định giữ toàn bộ.

## 16. Câu hỏi mở

1. Có cần lưu ảnh thiết bị không? Nếu có, thêm bảng `thiet_bi_tep` và lưu đường dẫn tương đối.
2. Có cần biên bản bàn giao/thanh lý dạng PDF không? Nếu có, thêm mẫu in và bảng lưu tệp.
3. Có cần nhiều kho hoặc nhiều chi nhánh không? Nếu có, thêm bảng `kho` và `thiet_bi.kho_id`.
4. Có cần đồng bộ nhiều máy qua tệp sao lưu tự động không?
5. Có cần mã QR cho từng thiết bị không? Nếu có, thêm cột `ma_qr` UNIQUE cho `thiet_bi`.
