# SQLite trong Docker – QLCSVC Lab

Thư mục này cung cấp môi trường Docker có `sqlite3` CLI, schema và seed để tạo CSDL phát triển cho ứng dụng QLCSVC Lab.

SQLite là **cơ sở dữ liệu dạng tệp**, không phải máy chủ. Container này không mở cổng mạng và không chạy dịch vụ SQLite; nó chỉ cung cấp công cụ dòng lệnh và môi trường để tạo, mở, kiểm tra tệp `qlcsvc_lab.db`.

## Cấu trúc

```text
docker/sqlite/
  Dockerfile          # Alpine + bash + sqlite
  compose.yml         # service sqlite, mount ./ vào /work
  create_db.sh        # tạo CSDL từ schema + seed
  shell.sh            # mở sqlite3 shell trên CSDL
  sql/
    01_schema.sql     # bảng, khoá ngoại, chỉ mục
    02_seed.sql       # tài khoản demo, danh mục, phòng, thiết bị mẫu
  data/
    qlcsvc_lab.db     # sinh ra khi chạy create_db.sh (không commit)
```

## Yêu cầu

- Docker Engine + Docker Compose v2.
- Trên Linux, user host nên có UID/GID 1000 (mặc định) hoặc đặt `LOCAL_UID`, `LOCAL_GID` trong `docker/sqlite/.env`.

Kiểm tra:

```bash
docker --version
docker compose version
id -u
id -g
```

Nếu UID/GID khác 1000:

```bash
cd docker/sqlite
cp .env.example .env
# sửa LOCAL_UID, LOCAL_GID cho khớp id -u, id -g
```

## Tạo CSDL lần đầu

Chạy từ thư mục `docker/sqlite`:

```bash
cd docker/sqlite
docker compose build
docker compose run --rm sqlite ./create_db.sh
```

Kết quả:

```text
data/qlcsvc_lab.db
```

Script sẽ:

1. Tạo bảng, khoá ngoại và chỉ mục từ `sql/01_schema.sql`.
2. Nạp dữ liệu mẫu từ `sql/02_seed.sql`.
3. Chạy `PRAGMA integrity_check` và `PRAGMA foreign_key_check`.
4. In số dòng của các bảng chính.

Nếu CSDL đã tồn tại, script không ghi đè. Muốn tạo lại:

```bash
docker compose run --rm sqlite ./create_db.sh --force
```

`--force` xoá `data/qlcsvc_lab.db` và các tệp `-wal`, `-shm` cũ.

## Mở shell SQLite

```bash
cd docker/sqlite
docker compose run --rm sqlite ./shell.sh
```

Hoặc nếu container đang chạy nền:

```bash
docker compose up -d
docker compose exec sqlite ./shell.sh
```

Một số lệnh trong shell:

```sql
.tables
.schema thiet_bi
SELECT * FROM users;
SELECT ma_thiet_bi, ten, so_luong_tong, so_luong_kha_dung, trang_thai FROM thiet_bi;
SELECT * FROM cau_hinh;
.quit
```

Thoát shell bằng `.quit` hoặc `Ctrl+D`.

## Mở bash trong container

```bash
docker compose run --rm sqlite bash
```

Trong bash có thể chạy trực tiếp:

```bash
sqlite3 data/qlcsvc_lab.db ".tables"
sqlite3 -header -column data/qlcsvc_lab.db "SELECT * FROM users;"
sqlite3 data/qlcsvc_lab.db < sql/01_schema.sql
```

## Chạy một tệp SQL

Từ host, dùng `exec -T` để đưa nội dung tệp vào container:

```bash
docker compose exec -T sqlite sqlite3 data/qlcsvc_lab.db < my_query.sql
```

Hoặc chạy trong container:

```bash
docker compose run --rm sqlite bash -lc 'sqlite3 data/qlcsvc_lab.db < sql/01_schema.sql'
```

## Tài khoản demo

| Tài khoản | Mật khẩu | Vai trò |
| --- | --- | --- |
| `admin` | `Admin@123` | Quản trị, bắt buộc đổi mật khẩu |
| `canbo01` | `Canbo@123` | Cán bộ phòng Lab |
| `giangvien01` | `Giangvien@123` | Giảng viên |

Mật khẩu seed dùng **PBKDF2-HMAC-SHA256**:

- 120.000 vòng lặp
- salt 16 byte, lưu hex trong `users.password_salt`
- hash 32 byte, lưu hex trong `users.password_hash`

Khi làm chức năng đăng nhập bằng Java, dùng đúng tham số này để tài khoản seed đăng nhập được:

```java
SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, 120000, 256);
byte[] hash = factory.generateSecret(spec).getEncoded();
```

Nếu đổi số vòng lặp hoặc thuật toán, phải sinh lại hash trong `02_seed.sql` hoặc đổi mật khẩu qua ứng dụng.

## Dùng CSDL này với app Android

Có hai cách:

1. **Để app tự tạo CSDL** (khuyến nghị): app dùng `DatabaseHelper` tạo `qlcsvc_lab.db` trong `/data/data/com.example.manage_lab_equipment/databases/`. Docker chỉ dùng để đối chiếu schema và thử truy vấn.
2. **Đóng gói CSDL mẫu vào app**: đặt `qlcsvc_lab.db` trong `app/src/main/assets/` và copy vào thư mục `databases/` ở lần chạy đầu. Chỉ làm khi thật cần; schema trong app vẫn phải khớp `KIEN_TRUC_CSDL.md`.

Không commit tệp `data/qlcsvc_lab.db` vì có thể chứa dữ liệu thử và làm nặng repo.

## Kiểm tra nhanh

```bash
cd docker/sqlite
docker compose run --rm sqlite bash -lc '
  sqlite3 data/qlcsvc_lab.db "PRAGMA integrity_check; PRAGMA foreign_key_check;"
  sqlite3 -header -column data/qlcsvc_lab.db "SELECT COUNT(*) AS so_thiet_bi FROM thiet_bi;"
'
```

## Xoá container và dữ liệu

```bash
cd docker/sqlite
docker compose down
rm -f data/qlcsvc_lab.db data/qlcsvc_lab.db-wal data/qlcsvc_lab.db-shm
```

Hoặc tạo lại sạch:

```bash
docker compose run --rm sqlite ./create_db.sh --force
```

## Lỗi thường gặp

| Hiện tượng | Nguyên nhân, cách xử lý |
| --- | --- |
| `permission denied` khi tạo `data/qlcsvc_lab.db` | UID/GID trong container khác user host. Tạo `.env` với `LOCAL_UID`, `LOCAL_GID` đúng, rồi chạy lại |
| `CSDL đã tồn tại` | Script không ghi đè. Dùng `--force` nếu muốn tạo lại |
| `no such table` | Chưa chạy `create_db.sh`, hoặc đang mở nhầm tệp. Kiểm tra `data/qlcsvc_lab.db` |
| `database is locked` | Có tiến trình khác đang giữ CSDL. Đóng shell/tiến trình đang dùng rồi thử lại |
| `FOREIGN KEY constraint failed` | Dữ liệu chèn sai thứ tự hoặc tham chiếu bảng chưa có. Kiểm tra `PRAGMA foreign_key_check;` |
| `docker compose` báo thiếu biến | Chạy đúng thư mục có `compose.yml`, hoặc kiểm tra `.env` |
| File `.db` bị commit nhầm | Kiểm tra `.gitignore` của `docker/sqlite`; gỡ khỏi git bằng `git rm --cached docker/sqlite/data/qlcsvc_lab.db` |

## Liên kết

- [`../../docs/KIEN_TRUC_CSDL.md`](../../docs/KIEN_TRUC_CSDL.md) – thiết kế CSDL đầy đủ.
- [`../../docs/HUONG_DAN_CHAY.md`](../../docs/HUONG_DAN_CHAY.md) – hướng dẫn chạy app Android.
- [`../../docs/TONG_QUAN_DU_AN.md`](../../docs/TONG_QUAN_DU_AN.md) – tổng quan dự án.
