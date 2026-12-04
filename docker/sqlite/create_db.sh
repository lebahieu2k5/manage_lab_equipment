#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DATA_DIR="${DATA_DIR:-$SCRIPT_DIR/data}"
DB_FILE="${DB_FILE:-$DATA_DIR/qlcsvc_lab.db}"
SCHEMA_FILE="${SCHEMA_FILE:-$SCRIPT_DIR/sql/01_schema.sql}"
SEED_FILE="${SEED_FILE:-$SCRIPT_DIR/sql/02_seed.sql}"
FORCE=0

usage() {
    cat <<'EOF'
Tạo CSDL SQLite qlcsvc_lab.db từ schema và seed.

Cách dùng:
  ./create_db.sh [--force] [--db <đường-dẫn>]

Tùy chọn:
  -f, --force        Xoá CSDL cũ rồi tạo lại (mất toàn bộ dữ liệu).
      --db <path>    Ghi CSDL vào đường dẫn khác.
  -h, --help         Hiện trợ giúp này.

Biến môi trường:
  DATA_DIR           Thư mục chứa CSDL (mặc định: ./data).
  DB_FILE            Đường dẫn CSDL (mặc định: $DATA_DIR/qlcsvc_lab.db).
EOF
}

while [[ $# -gt 0 ]]; do
    case "$1" in
        -f|--force)
            FORCE=1
            shift
            ;;
        --db)
            if [[ $# -lt 2 ]]; then
                echo "Thiếu giá trị cho --db" >&2
                exit 1
            fi
            DB_FILE="$2"
            shift 2
            ;;
        -h|--help)
            usage
            exit 0
            ;;
        *)
            echo "Tham số không hợp lệ: $1" >&2
            usage >&2
            exit 1
            ;;
    esac
done

if ! command -v sqlite3 >/dev/null 2>&1; then
    echo "Không tìm thấy sqlite3. Chạy lệnh này trong container docker/sqlite." >&2
    exit 1
fi

if [[ ! -f "$SCHEMA_FILE" ]]; then
    echo "Không tìm thấy schema: $SCHEMA_FILE" >&2
    exit 1
fi

if [[ ! -f "$SEED_FILE" ]]; then
    echo "Không tìm thấy seed: $SEED_FILE" >&2
    exit 1
fi

if [[ -f "$DB_FILE" && "$FORCE" -ne 1 ]]; then
    echo "CSDL đã tồn tại: $DB_FILE"
    echo "Dùng --force để tạo lại (sẽ xoá dữ liệu hiện có)."
    exit 0
fi

mkdir -p "$(dirname "$DB_FILE")"

if [[ "$FORCE" -eq 1 ]]; then
    rm -f "$DB_FILE" "$DB_FILE-wal" "$DB_FILE-shm"
fi

echo "Đang tạo CSDL: $DB_FILE"
sqlite3 -bail "$DB_FILE" < "$SCHEMA_FILE" >/dev/null
sqlite3 -bail "$DB_FILE" < "$SEED_FILE" >/dev/null
sqlite3 "$DB_FILE" "PRAGMA wal_checkpoint(TRUNCATE);" >/dev/null

echo "Đang kiểm tra CSDL..."
INTEGRITY="$(sqlite3 "$DB_FILE" 'PRAGMA integrity_check;')"
if [[ "$INTEGRITY" != "ok" ]]; then
    echo "integrity_check thất bại: $INTEGRITY" >&2
    exit 1
fi

FK_CHECK="$(sqlite3 "$DB_FILE" 'PRAGMA foreign_key_check;')"
if [[ -n "$FK_CHECK" ]]; then
    echo "foreign_key_check phát hiện lỗi:" >&2
    echo "$FK_CHECK" >&2
    exit 1
fi

echo
echo "Đã tạo CSDL thành công."
echo "Đường dẫn: $DB_FILE"
echo "Mở shell: ./shell.sh"
echo
sqlite3 -header -column "$DB_FILE" <<'SQL'
SELECT 'users' AS bang, COUNT(*) AS so_dong FROM users
UNION ALL SELECT 'danh_muc_thiet_bi', COUNT(*) FROM danh_muc_thiet_bi
UNION ALL SELECT 'phong_lab', COUNT(*) FROM phong_lab
UNION ALL SELECT 'thiet_bi', COUNT(*) FROM thiet_bi
UNION ALL SELECT 'cau_hinh', COUNT(*) FROM cau_hinh;
SQL
