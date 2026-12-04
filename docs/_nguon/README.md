# Nguồn sinh tài liệu

`data.js` là nguồn duy nhất của 36 task (mô tả, luồng, tiêu chí nghiệm thu, phụ thuộc, đợt). Sửa task ở đây rồi chạy lại các lệnh bên dưới.

## Sinh lại spec và bảng phân công

Chạy từ thư mục gốc dự án:

```bash
node docs/_nguon/build_spec_md.js docs/spec 1,2,3
node docs/_nguon/build_task_csv.js docs/Phan_cong_task_QLCSVC_Lab.csv
```

- `build_spec_md.js` xoá và sinh lại toàn bộ thư mục `spec/giai-doan-N/` của các đợt được chọn, đồng thời ghi `spec/README.md`.
- `build_task_csv.js` sinh bảng phân công CSV UTF-8 có BOM. Các cột Dev, Tester, Tình trạng, Hạn để trống cho nhóm điền. Nếu nhóm đã điền tay, đừng chạy lại lệnh này hoặc sao lưu file trước.
- Không cần cài thêm thư viện; chỉ cần Node.js 18 trở lên.

## Quy tắc sửa `data.js`

- `data.js` và mọi file sinh ra từ nó đã được chốt. Sửa trên nhánh `chot/`, commit cả file sinh ra, và cần trưởng nhóm duyệt (xem `../QUY_TAC_DA_CHOT.md`).
- Mỗi task có `id`, `ph`, `name`, `actor`, `loai`, `dot`, `screen`, `tables`, `deps`, `desc`, `pre`, `flow`, `alt`, `ac`.
- `deps` ghi mã task cách nhau bằng dấu phẩy, ví dụ `"UC-12, T-04"`.
- `dot` là đợt triển khai: 1, 2 hoặc 3.
- `screen` là màn hình/thành phần chính; dùng `—` nếu không có.
- Giữ văn phong ngắn, rõ, dùng tiếng Việt không dấu cho tên bảng/cột.

## Thêm một đợt mới

1. Thêm `dot: 4` vào các task mới trong `data.js`.
2. Thêm tên đợt vào `DOT_NAME` trong `build_spec_md.js` và `build_task_csv.js`.
3. Chạy lại:

   ```bash
   node docs/_nguon/build_spec_md.js docs/spec 1,2,3,4
   node docs/_nguon/build_task_csv.js docs/Phan_cong_task_QLCSVC_Lab.csv
   ```

4. Cập nhật bảng đợt trong `TONG_QUAN_DU_AN.md` và `QUY_TAC_DA_CHOT.md`.

## Lưu ý

- `spec/README.md` và các file trong `spec/giai-doan-N/` được sinh tự động; không sửa tay.
- Nếu chỉ sửa câu chữ không làm đổi nghiệp vụ, vẫn phải chạy lại generator để file sinh ra khớp `data.js`.
- Bảng phân công CSV có BOM để Excel mở đúng tiếng Việt. Không lưu lại bằng định dạng khác nếu muốn tiếp tục sinh tự động.
