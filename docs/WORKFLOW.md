# Quy trình làm việc – QLCSVC Lab (Java + SQLite)

Áp dụng cho mọi task UC-xx / T-xx. Bổ sung cho mục 11 của [`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md).

Các quyết định đã chốt (công nghệ, kiến trúc, nhánh git, định nghĩa hoàn thành…) nằm trong [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md). File này chỉ mô tả cách làm hằng ngày và không được trái với file đó.

Cập nhật: 04/12/2026.

## 1. Tổng quan

```text
Bảng phân công: Đã giao
  │  B1. Nhận task, kiểm tra phụ thuộc
  │  B2. Đọc spec, hỏi lại chỗ chưa rõ
  ▼
Đang làm ─────────── nhánh feature/UC-xx-... tách từ dev
  │  B3. Code   B4. Viết test   B5. Tự kiểm
  ▼
Chờ review ───────── PR vào dev, CI chạy
  │  B6. Review → squash merge vào dev
  ▼
Đang kiểm thử ────── tester kiểm trên bản dev
  │  B7. Có lỗi → “Lỗi – trả lại dev” → nhánh fix/UC-xx-... → PR vào dev → lại B6
  ▼
Đã kiểm thử
  │  B8. Phát hành: PR dev → main, tag phiên bản, build APK
  ▼
Hoàn thành ───────── smoke test trên APK phát hành đạt
```

“Tạm dừng” dùng khi task bị chặn bởi câu hỏi nghiệp vụ chưa có trả lời hoặc phụ thuộc bị lỗi.

## 2. Nhánh git

| Nhánh | Vai trò | Tách từ → merge vào | Cách merge |
| --- | --- | --- | --- |
| `main` | Nhánh ổn định, phát hành APK | — | — |
| `dev` | Nhánh tích hợp. Mọi code của dev merge vào đây. | — | — |
| `feature/UC-xx-mo-ta` | Làm một task | `dev` → `dev` | PR, squash merge |
| `fix/UC-xx-mo-ta` | Sửa lỗi tester báo cho task đã merge | `dev` → `dev` | PR, squash merge |
| `hotfix/mo-ta` | Lỗi chặn cần sửa ngay trên bản phát hành | `main` → `main`, sau đó merge `main` ngược về `dev` | PR, trưởng nhóm duyệt |
| `chot/QD-xx-mo-ta` | Đổi quy tắc đã chốt hoặc đổi spec (`data.js`) | `dev` → `dev` | PR, **bắt buộc trưởng nhóm approve** |

- `main` và `dev` được bảo vệ: không push thẳng, không force push, không xoá. Merge chỉ qua PR khi CI xanh và có ít nhất 1 approve.
- Mỗi nhánh chỉ làm một task. Task lớn có thể chia nhiều PR, nhưng mỗi PR vẫn bắt đầu bằng mã task.
- Tên nhánh: chữ thường, không dấu, nối bằng gạch ngang, ví dụ `feature/UC-20-tao-phieu-muon`.
- Commit message bắt đầu bằng mã task: `UC-20: thêm form tạo phiếu mượn`.
- Khi squash merge, commit trên `dev` lấy đúng tiêu đề PR: `UC-20: Tạo phiếu mượn thiết bị`.
- Xoá nhánh sau khi merge.

## 3. B1 – Nhận task

1. Trong `Phan_cong_task_QLCSVC_Lab.csv`, tìm task có tên mình ở cột Dev và tình trạng “Đã giao”.
2. Kiểm tra cột “Phụ thuộc”: mọi task phụ thuộc phải ở “Đã kiểm thử” hoặc “Hoàn thành”, tức là code đã nằm trong `dev`. Nếu chưa đủ, báo người giao và không bắt đầu.
3. Đổi tình trạng sang “Đang làm”.

## 4. B2 – Đọc spec

Đọc theo thứ tự:

1. **File spec của task** trong `docs/spec/giai-doan-N/` (danh sách và thứ tự làm ở `docs/spec/README.md`). Nội dung gồm mô tả, điều kiện trước, luồng chính, luồng ngoại lệ, tiêu chí nghiệm thu và test tối thiểu. Tester sẽ kiểm đúng theo tiêu chí nghiệm thu.
2. **[`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md)**, và **[`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md)** ở mục 6 (vai trò), 7 (trạng thái), 8 (dữ liệu), 10 (quy tắc nghiệp vụ).
3. **[`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md)**: bảng, cột, khoá ngoại, chỉ mục liên quan.
4. **Code hiện có**: DAO, Service, model và màn hình cùng phân hệ để giữ đúng quy ước.

Khi gặp chỗ chưa rõ hoặc mâu thuẫn:

- Hỏi người giao task trước khi code, không tự đoán nghiệp vụ.
- Nếu câu trả lời làm thay đổi spec: sửa `docs/_nguon/data.js` trên nhánh `chot/`, chạy lại `node build_spec_md.js ../spec 1,2,3`, rồi mở PR riêng để trưởng nhóm duyệt. Không sửa spec trong PR làm task.
- Nếu task dính câu hỏi mở ở mục 12 của `TONG_QUAN_DU_AN.md` mà chưa có trả lời, chuyển sang “Tạm dừng”.

## 5. B3 – Code

```bash
git switch dev
git pull
git switch -c feature/UC-20-tao-phieu-muon
```

Thứ tự gợi ý:

1. Cập nhật schema/DAO nếu task cần bảng hoặc cột mới (tăng `DATABASE_VERSION`).
2. Viết model và DAO.
3. Viết Service: kiểm tra nghiệp vụ, transaction, gọi `NhatKyService`.
4. Viết Activity/Fragment, adapter, layout.
5. Khai báo quyền trong `Constants`/`SessionManager` nếu có.
6. Thêm string resource, màu, icon.

Quy tắc chính (chi tiết ở QĐ-04, QĐ-07, QĐ-10):

- Activity mỏng, không viết SQL; nghiệp vụ và transaction nằm ở Service.
- Mọi thay đổi trạng thái phiếu mượn đi qua `PhieuMuonService.chuyenTrangThai()`.
- Thao tác ghi dữ liệu nằm trong transaction và có nhật ký.
- Kiểm tra quyền ở Service, không chỉ ẩn nút trên UI.
- Dùng `ViewBinding`, tránh `findViewById` rải rác.
- Chuỗi hiển thị đưa vào `strings.xml`.
- Không commit `local.properties`, keystore, tệp `.db`, dữ liệu thật.
- Khi thêm bảng/cột: cập nhật `DatabaseHelper`, `KIEN_TRUC_CSDL.md` và seed nếu cần.

Trong lúc làm, cập nhật theo `dev` thường xuyên. Chỉ rebase nhánh của chính mình:

```bash
git fetch
git rebase origin/dev
git push --force-with-lease
```

## 6. B4 – Viết test

| Loại | Thư mục | Tối thiểu |
| --- | --- | --- |
| Unit | `app/src/test/java/...` | Mỗi method public của Service: luồng chính và từng luồng ngoại lệ trong spec; DAO với CSDL test |
| Instrumentation | `app/src/androidTest/java/...` | Mỗi màn hình chính: đúng vai trò thì thành công; sai vai trò hoặc chưa đăng nhập bị chặn; thao tác ghi thiếu quyền bị từ chối |

- Mỗi tiêu chí nghiệm thu nên có ít nhất một test, đặt tên dễ đối chiếu, ví dụ `testKhongChoMuonVuotSoLuongKhaDung`.
- Unit test DAO dùng CSDL test riêng (tạo `DatabaseHelper` với tên CSDL test hoặc dùng `RenamingDelegatingContext`); không dùng dữ liệu thật.
- Instrumentation test dùng tài khoản seed và dữ liệu giả.
- Không phụ thuộc mạng, thời gian thực hoặc thứ tự test.

Lệnh:

```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
./gradlew testDebugUnitTest --tests "com.example.manage_lab_equipment.service.PhieuMuonServiceTest"
./gradlew testDebugUnitTest --tests "*PhieuMuonServiceTest.testKhongChoMuonVuotSoLuongKhaDung"
```

## 7. B5 – Tự kiểm trước khi mở PR

- [ ] Đã đi hết luồng chính và từng luồng ngoại lệ trên emulator hoặc thiết bị thật, đúng vai trò.
- [ ] Đã thử với dữ liệu seed và dữ liệu do chính mình tạo.
- [ ] Tắt app, mở lại: dữ liệu và phiên đăng nhập đúng như mong đợi.
- [ ] Xoay màn hình hoặc mở bàn phím không làm mất dữ liệu form quan trọng.
- [ ] Toàn bộ test xanh, lint sạch.
- [ ] `./gradlew assembleDebug` thành công.
- [ ] Đã rebase theo `dev` mới nhất.
- [ ] Không có log mật khẩu, dữ liệu cá nhân; không commit tệp CSDL.

## 8. B6 – Pull request và review

Mở PR vào `dev`:

- **Tiêu đề:** `UC-20: Tạo phiếu mượn thiết bị`.
- **Mô tả** theo mẫu:

  ```text
  Spec: docs/spec/giai-doan-2/UC-20-tao-phieu-muon-thiet-bi.md
  Thay đổi chính:
  Bảng/cột/seed mới:
  Quyền mới:
  Cách kiểm thử: tài khoản, dữ liệu cần có, các bước
  Tiêu chí nghiệm thu:
  - [x] ...
  Ảnh chụp màn hình (nếu có giao diện):
  ```

- **Bảng phân công:** đổi tình trạng sang “Chờ review” và dán link PR.

Người review kiểm tra:

- Code khớp spec và tiêu chí nghiệm thu, không làm thêm ngoài phạm vi task.
- Kiểm tra quyền ở Service và có test cho trường hợp bị từ chối.
- Không có SQL trong Activity; đổi trạng thái đi qua state machine; có ghi nhật ký.
- Đầu vào được validate; không lưu mật khẩu rõ; không log dữ liệu nhạy cảm.
- Schema thay đổi có `onUpgrade` và không phá dữ liệu cũ.
- Không commit `local.properties`, keystore, tệp CSDL hay dữ liệu thật.

Khi đã có 1 approve và CI xanh, tác giả squash merge rồi xoá nhánh. Bảng phân công đổi sang “Đang kiểm thử”.

## 9. B7 – Kiểm thử

Tester kiểm trên bản `dev` (hoặc APK build từ `dev`).

Ca kiểm thử lấy từ:

- tiêu chí nghiệm thu và các luồng ngoại lệ trong spec;
- phân quyền: vai trò khác, chưa đăng nhập, giảng viên thao tác trên phiếu người khác;
- dữ liệu seed và dữ liệu do tester tạo;
- nhiều kích thước màn hình, xoay ngang, chế độ tối nếu có.

Kết quả:

- **Đạt hết:** đổi tình trạng sang “Đã kiểm thử”.
- **Có lỗi:** đổi tình trạng sang “Lỗi – trả lại dev” và ghi lỗi kèm bước tái hiện, kết quả mong đợi, kết quả thực tế, tài khoản dùng và ảnh chụp. Dev sửa trên nhánh `fix/UC-20-mo-ta` tách từ `dev`, mở PR `UC-20: sửa ...` rồi quay lại B6. Sau khi merge, task trở về “Đang kiểm thử”.

## 10. B8 – Phát hành

1. Trưởng nhóm mở PR `dev` → `main` với tiêu đề `Release YYYY-MM-DD` và liệt kê các task trong đợt.
2. Chỉ phát hành khi mọi task đã merge vào `dev` ở trạng thái “Đã kiểm thử”. Task còn lỗi chặn phải sửa xong hoặc revert khỏi `dev` trước.
3. Merge (merge commit), sau đó gắn tag `vX.Y.Z` trên `main`.
4. Build APK từ `main`:

   ```bash
   git switch main
   git pull
   ./gradlew clean assembleDebug
   # APK: app/build/outputs/apk/debug/app-debug.apk
   ```

5. Cài APK lên emulator/thiết bị và chạy smoke test: đăng nhập từng vai trò, các luồng chính của đợt. Đạt thì các task trong release chuyển sang “Hoàn thành”.
6. Nếu bản phát hành có lỗi:
   - lỗi chặn: dùng nhánh `hotfix/` tách từ `main`, rồi merge `main` ngược về `dev`;
   - lỗi không chặn: sửa qua `fix/` vào `dev` và đi theo đợt sau.

## 11. CI

| Kích hoạt | Việc chạy |
| --- | --- |
| PR vào `dev`, push lên `dev` | `./gradlew lint`, `./gradlew testDebugUnitTest`, `./gradlew assembleDebug` |
| PR vào `main` | Như trên |

PR không được merge khi CI đỏ.

Ví dụ GitHub Actions (`.github/workflows/android.yml`):

```yaml
name: Android CI

on:
  pull_request:
    branches: [dev, main]
  push:
    branches: [dev]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
      - uses: android-actions/setup-android@v3
      - run: chmod +x gradlew
      - run: ./gradlew lint testDebugUnitTest assembleDebug
```

`connectedDebugAndroidTest` cần emulator nên không chạy mặc định trong CI; chạy cục bộ trước khi mở PR hoặc thêm job emulator riêng nếu cần.

## 12. Chưa chốt

1. Nền tảng git và CI (GitHub Actions, GitLab CI hoặc khác).
2. Có ký APK release và phát hành qua Google Play hay chỉ nộp APK cho giảng viên.
3. Nơi ghi lỗi chi tiết: bảng phân công, issue tracker hay cả hai.
4. Có cần chạy instrumentation test tự động trên CI bằng emulator không.
