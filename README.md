# QLCSVC Lab – manage_lab_equipment

Ứng dụng Android quản lý cơ sở vật chất phòng thí nghiệm, viết bằng Java và lưu dữ liệu cục bộ bằng SQLite.

## Tài liệu

Bộ tài liệu đầy đủ nằm trong [`docs/`](docs/README.md):

- [`docs/TONG_QUAN_DU_AN.md`](docs/TONG_QUAN_DU_AN.md) – phạm vi, công nghệ, kiến trúc, nghiệp vụ
- [`docs/QUY_TAC_DA_CHOT.md`](docs/QUY_TAC_DA_CHOT.md) – các quy tắc đã chốt
- [`docs/KIEN_TRUC_CSDL.md`](docs/KIEN_TRUC_CSDL.md) – thiết kế SQLite
- [`docs/WORKFLOW.md`](docs/WORKFLOW.md) – quy trình làm việc
- [`docs/HUONG_DAN_CHAY.md`](docs/HUONG_DAN_CHAY.md) – cài đặt và chạy app
- [`docs/spec/README.md`](docs/spec/README.md) – spec 36 task theo đợt

## Chạy nhanh

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Tạo CSDL SQLite phát triển bằng Docker:

```bash
cd docker/sqlite
docker compose build
docker compose run --rm sqlite ./create_db.sh
```

Xem hướng dẫn đầy đủ trong [`docs/HUONG_DAN_CHAY.md`](docs/HUONG_DAN_CHAY.md) và [`docker/sqlite/README.md`](docker/sqlite/README.md).
