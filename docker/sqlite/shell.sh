#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DATA_DIR="${DATA_DIR:-$SCRIPT_DIR/data}"
DB_FILE="${DB_FILE:-$DATA_DIR/qlcsvc_lab.db}"

usage() {
    cat <<'EOF'
Mở shell sqlite3 trên CSDL qlcsvc_lab.db.

Cách dùng:
  ./shell.sh [--db <đường-dẫn>]

Tùy chọn:
      --db <path>    Mở CSDL ở đường dẫn khác.
  -h, --help         Hiện trợ giúp này.

Biến môi trường:
  DATA_DIR           Thư mục chứa CSDL (mặc định: ./data).
  DB_FILE            Đường dẫn CSDL (mặc định: $DATA_DIR/qlcsvc_lab.db).
EOF
}

while [[ $# -gt 0 ]]; do
    case "$1" in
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

if [[ ! -f "$DB_FILE" ]]; then
    echo "Chưa có CSDL: $DB_FILE"
    echo "Chạy ./create_db.sh trước."
    exit 1
fi

exec sqlite3 -header -column "$DB_FILE"
