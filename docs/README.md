# Tài liệu dự án – QLCSVC Lab

Bộ tài liệu cho ứng dụng Android quản lý cơ sở vật chất phòng thí nghiệm, viết bằng Java và lưu dữ liệu cục bộ bằng SQLite.

## Đọc theo thứ tự

| Tài liệu | Nội dung | Ai đọc |
| --- | --- | --- |
| [`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md) | Dự án là gì, phạm vi 7 phân hệ 36 task, công nghệ, cấu trúc, vai trò, trạng thái, nghiệp vụ | Mọi người |
| [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md) | Các quyết định đã chốt; mâu thuẫn thì file này đúng | Mọi người |
| [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md) | Bảng, cột, quan hệ, chỉ mục, seed, nâng cấp schema, sao lưu | Dev, tester |
| [`WORKFLOW.md`](WORKFLOW.md) | Nhận task, code, test, review, kiểm thử, phát hành, CI | Mọi người |
| [`HUONG_DAN_CHAY.md`](HUONG_DAN_CHAY.md) | Cài đặt, chạy app, xem SQLite, build APK, lỗi thường gặp | Dev, tester |
| [`../docker/sqlite/README.md`](../docker/sqlite/README.md) | Tạo CSDL SQLite phát triển bằng Docker: schema, seed, shell | Dev, tester |
| [`spec/README.md`](spec/README.md) | Danh sách task theo đợt và thứ tự phụ thuộc | Dev, tester |
| [`Phan_cong_task_QLCSVC_Lab.csv`](Phan_cong_task_QLCSVC_Lab.csv) | Bảng phân công: dev, tester, tình trạng, hạn | Trưởng nhóm |
| [`_nguon/README.md`](_nguon/README.md) | Cách sửa `data.js` và sinh lại spec, bảng phân công | Trưởng nhóm, người sửa spec |

## Cấu trúc thư mục

```text
docs/
  README.md                     # file này
  TONG_QUAN_DU_AN.md            # tổng quan dự án
  QUY_TAC_DA_CHOT.md            # quy tắc đã chốt
  KIEN_TRUC_CSDL.md             # thiết kế CSDL
  WORKFLOW.md                   # quy trình làm việc
  HUONG_DAN_CHAY.md             # hướng dẫn chạy
  Phan_cong_task_QLCSVC_Lab.csv # bảng phân công (sinh tự động)
  spec/
    README.md                   # mục lục task (sinh tự động)
    giai-doan-1/                # nền tảng và tài khoản
    giai-doan-2/                # thiết bị, danh mục, mượn – trả
    giai-doan-3/                # bảo trì, kiểm kê, báo cáo
  _nguon/
    README.md                   # cách sinh tài liệu
    data.js                     # nguồn duy nhất của 36 task
    build_spec_md.js            # sinh spec/
    build_task_csv.js           # sinh bảng phân công CSV
```

## Bắt đầu nhanh

1. Đọc [`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md) mục 1–3 để nắm phạm vi và công nghệ.
2. Đọc [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md) để biết các quy tắc không được tự sửa.
3. Làm theo [`HUONG_DAN_CHAY.md`](HUONG_DAN_CHAY.md) để dựng môi trường.
4. Nhận task theo [`WORKFLOW.md`](WORKFLOW.md) mục 3, đọc spec tương ứng trong [`spec/`](spec/README.md).

## Nguyên tắc cập nhật

- `data.js` là nguồn duy nhất của task, luồng và tiêu chí nghiệm thu. Không sửa tay file trong `spec/`.
- Sửa `data.js` xong chạy:

  ```bash
  node docs/_nguon/build_spec_md.js docs/spec 1,2,3
  node docs/_nguon/build_task_csv.js docs/Phan_cong_task_QLCSVC_Lab.csv
  ```

- Thay đổi spec hoặc quy tắc đã chốt phải đi theo mục 1 của [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md), cần trưởng nhóm duyệt.

## Tình trạng

- Phạm vi, công nghệ, kiến trúc và 36 task: đã chốt cho bài tập lớn.
- Các câu hỏi mở nằm ở mục 12 của [`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md) và mục 16 của [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md).
