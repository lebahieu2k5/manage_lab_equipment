# Quy tắc đã chốt – QLCSVC Lab (Java + SQLite)

File này chứa các quyết định đã chốt của dự án. **Không ai được tự sửa.** Muốn thay đổi phải làm theo mục 1 và được trưởng nhóm duyệt.

Khi tài liệu khác (`TONG_QUAN_DU_AN.md`, `WORKFLOW.md`, `KIEN_TRUC_CSDL.md`, spec) mâu thuẫn với file này thì **file này đúng**, và tài liệu kia phải sửa lại cho khớp.

Cập nhật: 04/12/2026. Trưởng nhóm: **nhóm BTL** (điền tên khi lập nhóm).

## 1. Cách thay đổi một quy tắc

1. Mở nhánh `chot/QD-xx-mo-ta` tách từ `dev`. Dùng `QD-moi-mo-ta` nếu là quy tắc mới.
2. Mở PR với tiêu đề `QĐ-xx: <nội dung thay đổi>`. Mô tả PR ghi: lý do, ảnh hưởng tới task và code đã có, việc cần làm theo.
3. **Chỉ merge khi trưởng nhóm approve.** Approve của người khác không đủ.
4. Trong cùng PR: ghi một dòng vào mục 4 (Lịch sử thay đổi), và sửa các tài liệu khác cho khớp.
5. Không sửa quy tắc trong PR làm task. PR làm task mà đụng các file trong mục 2 sẽ bị từ chối.

Nếu repo dùng GitHub, thêm `CODEOWNERS` để chặn sửa trực tiếp các file đã chốt:

```
/docs/QUY_TAC_DA_CHOT.md   @truong-nhom
/docs/_nguon/data.js       @truong-nhom
/docs/spec/                @truong-nhom
/CODEOWNERS                @truong-nhom
```

## 2. Phạm vi bị khoá

| File | Lý do |
| --- | --- |
| `docs/QUY_TAC_DA_CHOT.md` | File này |
| `docs/_nguon/data.js` | Nguồn của mọi spec: phạm vi, luồng, tiêu chí nghiệm thu, phụ thuộc, đợt |
| `docs/spec/**` | Sinh từ `data.js`, không sửa tay |
| `docs/Phan_cong_task_QLCSVC_Lab.csv` | Sinh từ `data.js`, chỉ điền cột Dev/Tester/Tình trạng/Hạn |
| `CODEOWNERS`, cấu hình CI | Giữ cho các quy tắc này có hiệu lực |

Một thay đổi spec (thêm hoặc bớt tiêu chí nghiệm thu, đổi luồng, đổi đợt) cũng là thay đổi đã chốt: đi theo mục 1, sửa `data.js`, chạy lại các lệnh sinh tài liệu và commit cả file sinh ra.

## 3. Các quy tắc

### QĐ-01. Hướng đi
Xây dựng ứng dụng Android native bằng Java, chạy offline trên thiết bị, dữ liệu lưu cục bộ bằng SQLite. Không dùng Flutter, React Native hay Kotlin cho mã ứng dụng. Không có backend/máy chủ trong phạm vi bài tập lớn; đồng bộ dữ liệu chỉ thực hiện qua sao lưu và khôi phục tệp CSDL.

### QĐ-02. Công nghệ
| Việc | Dùng |
| --- | --- |
| Nền tảng | Android native, Java 17, minSdk 26, targetSdk 34 |
| UI | Material Components, ViewBinding, RecyclerView, ConstraintLayout |
| CSDL | SQLite qua `SQLiteOpenHelper`; không dùng ORM |
| Điều hướng | Activity + Fragment, Intent tường minh |
| Thông báo | `NotificationManager`; `WorkManager` cho tác vụ định kỳ |
| Xuất tệp | CSV UTF-8 có BOM, `FileProvider` |
| Test | JUnit4, AndroidX Test, Espresso |
| Build | Gradle, `./gradlew` |

Thêm một thư viện ngoài danh sách này phải đi theo mục 1.

### QĐ-03. Phạm vi
7 phân hệ A–G, 36 task, chia 3 đợt như trong `data.js`:

| Đợt | Nội dung | Task |
| --- | --- | --- |
| 1 | Nền tảng và tài khoản | 7 |
| 2 | Thiết bị, danh mục và mượn – trả | 13 |
| 3 | Bảo trì, kiểm kê và báo cáo | 16 |

### QĐ-04. Kiến trúc
- Một ứng dụng Android duy nhất, package gốc `com.example.manage_lab_equipment`.
- Chia package theo tính năng: `ui/<ten-tinh-nang>/`, `service/`, `data/dao/`, `data/model/`, `core/`, `util/`, `adapter/`.
- Luồng xử lý: Activity/Fragment → Service (nghiệp vụ, transaction) → DAO (SQL) → `DatabaseHelper` → SQLite.
- **Không viết SQL trong Activity/Fragment.** SQL nằm trong DAO.
- Service gọi `NhatKyService` cho mọi thao tác ghi dữ liệu.
- Một CSDL duy nhất `qlcsvc_lab.db`.
- Không dùng thư viện DI, ORM hay navigation graph phức tạp; giữ dự án dễ đọc cho bài tập lớn.

### QĐ-05. Vai trò và phân quyền
- Ba vai trò: `quantri`, `canbo`, `giangvien`.
- Quyền đặt tên `module.hanh-dong`, ví dụ `thiet_bi.them`, `phieu_muon.duyet`, `bao_cao.xuat`.
- Không viết cứng tên đăng nhập hay vai trò trong code; đọc từ `SessionManager`.
- Giảng viên chỉ thấy thiết bị, phiếu mượn của mình và không vào màn hình quản trị.
- Cán bộ thấy nghiệp vụ thiết bị, mượn – trả, bảo trì, kiểm kê, báo cáo.
- Quản trị có toàn quyền, gồm quản lý người dùng, sao lưu và khôi phục.

### QĐ-06. Trạng thái
- **Phiếu mượn:** `cho_duyet`, `da_duyet`, `dang_muon`, `da_tra`, `tu_choi`, `da_huy`. Quá hạn là cờ `qua_han`, không phải trạng thái.
- **Thiết bị:** `san_sang`, `dang_muon`, `dang_bao_tri`, `hong`, `thanh_ly`.
- **Phiếu bảo trì:** `tiep_nhan`, `dang_sua`, `hoan_thanh`, `huy`.
- **Đợt kiểm kê:** `dang_kiem_ke`, `da_chot`, `da_huy`.
- Mọi chuyển trạng thái phiếu mượn, kể cả hàng loạt, đi qua `PhieuMuonService.chuyenTrangThai()`.
- Không xoá cứng phiếu mượn, phiếu bảo trì hay đợt kiểm kê.

### QĐ-07. Dữ liệu
- Tên bảng và cột: snake_case tiếng Việt không dấu, ví dụ `thiet_bi`, `ma_thiet_bi`.
- Khoá chính `id INTEGER PRIMARY KEY AUTOINCREMENT`; có khoá ngoại thật.
- Mọi bảng có `created_at`, `updated_at`; bảng nghiệp vụ có `deleted_at` (xoá mềm).
- Ngày lưu `TEXT` theo ISO-8601 (`yyyy-MM-dd`); ngày giờ `yyyy-MM-dd HH:mm:ss`.
- Cờ đúng/sai dùng `INTEGER` 0/1. Tiền dùng `INTEGER` đồng Việt Nam.
- Trạng thái dùng `TEXT` với hằng số trong Java, không dùng `ENUM` hay `CHECK` phức tạp.
- Thao tác ghi nhiều bảng phải nằm trong transaction.
- Phiên bản schema quản lý bằng `PRAGMA user_version`; mọi thay đổi schema có nhánh `onUpgrade`.
- `nhat_ky_thao_tac` chỉ ghi thêm, không sửa và không xoá.
- Seed dữ liệu mẫu phải chạy lại nhiều lần mà không tạo bản ghi trùng.

### QĐ-08. Tích hợp
- Không gọi API mạng trong phạm vi bài tập lớn.
- Sao lưu và khôi phục CSDL qua Storage Access Framework, kiểm tra tệp trước khi ghi đè.
- Thông báo là thông báo cục bộ, không dùng push notification.
- Xuất CSV qua `FileProvider`, không ghi vào thư mục công khai không kiểm soát.

### QĐ-09. Bảo mật và dữ liệu cá nhân
- Mật khẩu băm bằng PBKDF2WithHmacSHA256 kèm salt; tuyệt đối không lưu mật khẩu rõ.
- Phiên đăng nhập lưu trong SharedPreferences; đăng xuất phải xoá phiên.
- Không commit `local.properties`, keystore, tệp CSDL thật hay dữ liệu cá nhân.
- Đặt `android:allowBackup="false"` hoặc kiểm soát sao lưu hệ thống.
- Không ghi log mật khẩu, số CCCD, thông tin nhạy cảm.
- Tệp xuất chỉ chứa dữ liệu cần thiết cho báo cáo.

### QĐ-10. Quy ước code
- Class PascalCase, method camelCase, hằng số UPPER_SNAKE_CASE.
- Tên nghiệp vụ dùng tiếng Việt không dấu, ví dụ `PhieuMuonService.chuyenTrangThai`.
- Layout XML đặt tên snake_case, ví dụ `activity_thiet_bi_list.xml`.
- Chuỗi hiển thị đưa vào `strings.xml`, không hard-code trong layout/Activity.
- Chạy `./gradlew lint` trước khi mở PR.

### QĐ-11. Nhánh git
- `main` là nhánh ổn định, `dev` là nhánh tích hợp. Cả hai được bảo vệ: không push thẳng, không force push, không xoá.
- Code merge vào `dev` qua PR, squash merge. Phát hành bằng PR `dev` → `main`, merge commit và gắn tag `vX.Y.Z`.
- Tên nhánh: `feature/UC-xx-mo-ta`, `fix/UC-xx-mo-ta`, `hotfix/mo-ta`, `chot/QD-xx-mo-ta`.
- Tiêu đề PR và commit bắt đầu bằng mã task (`UC-23: ...`) hoặc mã quy tắc (`QĐ-xx: ...`).
- Merge vào `dev` cần CI xanh và ít nhất 1 approve.

### QĐ-12. Trạng thái task và phụ thuộc
- Tình trạng task trong file phân công: Chưa giao → Đã giao → Đang làm → Chờ review → Đang kiểm thử → (Lỗi – trả lại dev) → Đã kiểm thử → Hoàn thành; có thêm “Tạm dừng”.
- Một task chỉ bắt đầu khi mọi task nó phụ thuộc đã “Đã kiểm thử” hoặc “Hoàn thành”.

### QĐ-13. Spec là căn cứ
- Dev làm và tester kiểm theo spec của task trong `docs/spec/`.
- Không tự thêm hay bớt nghiệp vụ ngoài spec. Chỗ chưa rõ thì hỏi người giao; nếu câu trả lời làm đổi spec thì sửa theo mục 1.

### QĐ-14. Định nghĩa hoàn thành
Một task chỉ “Hoàn thành” khi đủ cả năm điều:

1. Đạt toàn bộ tiêu chí nghiệm thu trong spec.
2. Có unit test cho DAO/Service và instrumentation test cho luồng chính, kể cả trường hợp bị từ chối quyền.
3. Mọi thao tác ghi dữ liệu có nhật ký (T-04).
4. Review được duyệt, CI xanh và `./gradlew assembleDebug` thành công.
5. Tester xác nhận trên emulator hoặc thiết bị thật.

## 4. Lịch sử thay đổi

| Ngày | Mã | Thay đổi | Người duyệt |
| --- | --- | --- | --- |
| 04/12/2026 | QĐ-01 → QĐ-14 | Tạo bản đầu cho dự án QLCSVC Lab | nhóm BTL |
