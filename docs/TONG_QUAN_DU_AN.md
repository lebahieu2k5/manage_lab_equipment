# QLCSVC Lab – Ứng dụng quản lý cơ sở vật chất phòng thí nghiệm

Tài liệu khởi tạo dự án. Chép file này vào gốc repo mới (làm `README.md` hoặc `AGENTS.md`) để người mới và công cụ AI có đủ bối cảnh.

Cập nhật: 04/12/2026.

> Các quyết định đã chốt nằm trong [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md). Muốn sửa phải được trưởng nhóm duyệt. Nếu file này mâu thuẫn với file đó thì file đó đúng. Spec theo task của đợt 1, 2 và 3 nằm trong [`spec/`](spec/README.md).

## 1. Dự án là gì

Ứng dụng Android quản lý cơ sở vật chất phòng thí nghiệm: danh mục thiết bị, phòng lab, mượn – trả, bảo trì – sửa chữa, kiểm kê và báo cáo. Dữ liệu lưu cục bộ bằng SQLite, không cần máy chủ, phù hợp bài tập lớn và sử dụng thực tế trong một phòng lab.

Người dùng chính:

- **Quản trị:** quản lý tài khoản, danh mục, cấu hình, sao lưu và khôi phục.
- **Cán bộ phụ trách lab:** quản lý thiết bị, duyệt và giao – nhận thiết bị, bảo trì, kiểm kê, báo cáo.
- **Giảng viên:** xem danh mục thiết bị, tạo phiếu mượn, theo dõi và huỷ phiếu của mình.

Ứng dụng hoạt động offline. Khi cần chuyển dữ liệu giữa các máy, quản trị dùng chức năng sao lưu và khôi phục CSDL.

### Quyết định đã chốt

| Ngày | Quyết định |
| --- | --- |
| 04/12/2026 | Nền tảng Android native, ngôn ngữ Java, CSDL SQLite, không backend. |
| 04/12/2026 | Phạm vi 7 phân hệ A–G, 36 task, 3 đợt. |
| 04/12/2026 | Ba vai trò: quản trị, cán bộ, giảng viên. |

### Tài liệu liên quan

| Tài liệu | Nội dung |
| --- | --- |
| [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md) | Các quy tắc đã chốt; mâu thuẫn thì file này đúng |
| [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md) | Thiết kế bảng, quan hệ, chỉ mục, seed và sao lưu |
| [`WORKFLOW.md`](WORKFLOW.md) | Quy trình nhận task, code, test, review, kiểm thử, phát hành |
| [`HUONG_DAN_CHAY.md`](HUONG_DAN_CHAY.md) | Cài đặt, chạy app, xem CSDL, build APK, lỗi thường gặp |
| [`../docker/sqlite/README.md`](../docker/sqlite/README.md) | Tạo CSDL SQLite phát triển bằng Docker, schema, seed, shell |
| [`spec/README.md`](spec/README.md) | Danh sách task theo thứ tự phụ thuộc |
| [`_nguon/data.js`](_nguon/data.js) | Nguồn duy nhất của 36 task; sửa ở đây rồi sinh lại spec |
| [`Phan_cong_task_QLCSVC_Lab.csv`](Phan_cong_task_QLCSVC_Lab.csv) | Bảng phân công: dev, tester, tình trạng, hạn |

## 2. Phạm vi: 7 phân hệ, 36 task

Mã task (UC-xx, T-xx) giống nhau trong `data.js`, file spec, bảng phân công và tên PR.

| Mã | Phân hệ | Package / thành phần | Màn hình chính | Task |
| --- | --- | --- | --- | --- |
| A | Tài khoản & phân quyền | `ui/auth`, `ui/user`, `service/AuthService` | Đăng nhập, người dùng, đổi mật khẩu | 3 |
| B | Thiết bị & danh mục | `ui/equipment`, `ui/catalog`, `data/dao` | Danh sách, chi tiết, danh mục, phòng lab | 7 |
| C | Mượn – trả thiết bị | `ui/borrow`, `service/PhieuMuonService` | Phiếu mượn, duyệt, giao, trả | 7 |
| D | Bảo trì & sửa chữa | `ui/maintenance`, `service/BaoTriService` | Phiếu bảo trì, tiến độ, chi phí | 5 |
| E | Kiểm kê | `ui/inventory`, `service/KiemKeService` | Đợt kiểm kê, kết quả, chênh lệch | 3 |
| F | Báo cáo & thống kê | `ui/report`, `service/BaoCaoService` | Thống kê, báo cáo, xuất CSV | 4 |
| G | Nền tảng | `core`, `data`, `service`, `util` | Khung, CSDL, audit, thông báo, backup | 7 |

### Thứ tự triển khai

| Đợt | Nội dung | Task | Số lượng |
| --- | --- | --- | --- |
| 1 | Nền tảng và tài khoản: T-01 → T-04, UC-01 → UC-03 | Nền tảng + đăng nhập + người dùng | 7 |
| 2 | Thiết bị, danh mục và mượn – trả: UC-10 → UC-16, UC-20 → UC-24, UC-26 | Nghiệp vụ chính | 13 |
| 3 | Bảo trì, kiểm kê, báo cáo: T-05 → T-07, UC-25, UC-30 → UC-34, UC-40 → UC-42, UC-50 → UC-53 | Hoàn thiện | 16 |

Một task chỉ bắt đầu khi các task trong cột “Phụ thuộc” đã ở trạng thái “Đã kiểm thử” hoặc “Hoàn thành”.

## 3. Công nghệ

| Thành phần | Lựa chọn |
| --- | --- |
| Ngôn ngữ | Java 17 |
| Nền tảng | Android native, minSdk 26, targetSdk 34, compileSdk 34 |
| UI | Material Components, ViewBinding, RecyclerView, ConstraintLayout |
| CSDL | SQLite qua `SQLiteOpenHelper` |
| Điều hướng | Activity + Fragment, Intent tường minh |
| Thông báo | `NotificationManager`, `WorkManager` |
| Xuất tệp | CSV UTF-8 có BOM, `FileProvider` |
| Test | JUnit4, AndroidX Test, Espresso |
| Build | Gradle, `./gradlew` |
| IDE | Android Studio |

Không dùng ORM, DI framework, backend hay dịch vụ đám mây trong phạm vi bài tập lớn.

## 4. Khởi tạo dự án (task T-01)

Trong Android Studio chọn **New Project → Empty Views Activity**:

- Name: `ManageLabEquipment`
- Package name: `com.example.manage_lab_equipment`
- Language: Java
- Minimum SDK: API 26
- Build configuration language: Groovy

Cấu hình `app/build.gradle`:

```groovy
android {
    namespace 'com.example.manage_lab_equipment'
    compileSdk 34

    defaultConfig {
        applicationId "com.example.manage_lab_equipment"
        minSdk 26
        targetSdk 34
        versionCode 1
        versionName "1.0"
    }

    buildFeatures {
        viewBinding true
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
}

dependencies {
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.2.0'
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.work:work-runtime:2.9.1'
    testImplementation 'junit:junit:4.13.2'
    androidTestImplementation 'androidx.test.ext:junit:1.2.1'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.6.1'
}
```

Lệnh kiểm tra:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

## 5. Cấu trúc thư mục

```text
app/src/main/java/com/example/manage_lab_equipment/
  core/          DatabaseHelper, SessionManager, BaseDao, Constants
  data/
    dao/         UserDao, ThietBiDao, PhieuMuonDao, BaoTriDao, KiemKeDao, BaoCaoDao
    model/       User, ThietBi, DanhMuc, PhongLab, PhieuMuon, PhieuBaoTri, DotKiemKe...
  service/       AuthService, ThietBiService, PhieuMuonService, BaoTriService,
                 KiemKeService, BaoCaoService, NhatKyService
  ui/
    auth/        DangNhapActivity, DoiMatKhauActivity
    main/        MainActivity, BaseActivity, BaseFragment
    user/        NguoiDungActivity, NguoiDungFormActivity
    catalog/     DanhMucActivity, PhongLabActivity
    equipment/   ThietBiListActivity, ThietBiDetailActivity, ThietBiFormActivity, NhapKhoActivity
    borrow/      PhieuMuonListActivity, PhieuMuonFormActivity, PhieuMuonDetailActivity
    maintenance/ BaoTriListActivity, BaoTriDetailActivity, BaoTriFormActivity
    inventory/   KiemKeListActivity, KiemKeDetailActivity, KiemKeFormActivity
    report/      BaoCaoThietBiActivity, BaoCaoMuonTraActivity, BaoCaoBaoTriActivity
    common/      ThongBaoActivity, NhatKyActivity, SaoLuuActivity
  adapter/       RecyclerView adapters
  util/          DateUtils, MoneyUtils, Validator, CsvWriter, NotificationHelper

app/src/main/res/
  layout/        activity_*, fragment_*, item_*
  values/        strings.xml, colors.xml, themes.xml
  drawable/      icon và background
  menu/          menu bottom navigation, toolbar

app/src/test/java/...          unit test (JUnit)
app/src/androidTest/java/...   instrumentation test (Espresso)

docs/                          tài liệu dự án
```

Luồng một thao tác: Activity/Fragment → Service (kiểm tra nghiệp vụ, transaction, gọi nhật ký) → DAO (SQL) → `DatabaseHelper` → SQLite. Kết quả trả ngược lên UI; không viết SQL trong Activity.

## 6. Vai trò

| Vai trò | Người dùng | Màn hình chính | Quyền chính |
| --- | --- | --- | --- |
| `quantri` | Quản trị hệ thống | `MainActivity` → Quản trị | Toàn quyền; người dùng, danh mục, sao lưu/khôi phục, nhật ký |
| `canbo` | Cán bộ phụ trách phòng lab | `MainActivity` → Thiết bị | Thiết bị, mượn – trả, bảo trì, kiểm kê, báo cáo |
| `giangvien` | Giảng viên | `MainActivity` → Thiết bị | Xem thiết bị, tạo phiếu mượn, xem và huỷ phiếu của mình |

Quyền đặt tên `module.hanh-dong`, ví dụ `thiet_bi.them`, `phieu_muon.duyet`, `bao_cao.xuat`. Không viết cứng tên đăng nhập hay vai trò trong code.

## 7. Trạng thái

### 7.1. Phiếu mượn

Mọi chuyển trạng thái đi qua `PhieuMuonService.chuyenTrangThai()`. “Quá hạn” là cờ `qua_han`, không phải trạng thái.

| Trạng thái | Khi nào | Chuyển tiếp hợp lệ |
| --- | --- | --- |
| `cho_duyet` | Người dùng gửi phiếu | `da_duyet`, `tu_choi`, `da_huy` |
| `da_duyet` | Cán bộ duyệt | `dang_muon`, `da_huy` |
| `dang_muon` | Đã giao thiết bị | `da_tra` |
| `da_tra` | Đã nhận lại thiết bị | — |
| `tu_choi` | Cán bộ từ chối, bắt buộc lý do | — |
| `da_huy` | Người tạo hoặc cán bộ huỷ trước khi giao | — |

### 7.2. Thiết bị

| Trạng thái | Ý nghĩa |
| --- | --- |
| `san_sang` | Có thể cho mượn |
| `dang_muon` | Đang được mượn |
| `dang_bao_tri` | Đang bảo trì hoặc sửa chữa |
| `hong` | Hỏng, không sử dụng được |
| `thanh_ly` | Đã thanh lý, chỉ giữ lịch sử |

### 7.3. Phiếu bảo trì

`tiep_nhan` → `dang_sua` → `hoan_thanh`; có thể `huy` trước khi hoàn thành.

### 7.4. Đợt kiểm kê

`dang_kiem_ke` → `da_chot`; có thể `da_huy` trước khi chốt.

## 8. Dữ liệu

Thiết kế chi tiết từng bảng, quan hệ, chỉ mục và seed: [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md).

### Quy ước

- Tên bảng và cột: snake_case tiếng Việt không dấu.
- Mọi bảng có `created_at`, `updated_at`; bảng nghiệp vụ có `deleted_at` (xoá mềm).
- Có khoá ngoại thật; bật `PRAGMA foreign_keys = ON`.
- Ngày dùng `TEXT` ISO-8601; tiền dùng `INTEGER` đồng; cờ dùng `INTEGER` 0/1.
- Trạng thái dùng `TEXT` và hằng số Java, không dùng `ENUM`.
- Một CSDL duy nhất `qlcsvc_lab.db`; phiên bản schema trong `PRAGMA user_version`.

### Bảng chính

- Tài khoản: `users`.
- Danh mục: `danh_muc_thiet_bi`, `phong_lab`, `cau_hinh`.
- Thiết bị: `thiet_bi`, `lich_su_kho`.
- Mượn – trả: `phieu_muon`, `phieu_muon_chi_tiet`.
- Bảo trì: `phieu_bao_tri`.
- Kiểm kê: `dot_kiem_ke`, `kiem_ke_chi_tiet`.
- Nền tảng: `nhat_ky_thao_tac`, `thong_bao`.

### Dữ liệu seed

- Tài khoản: `admin` / `Admin@123` (bắt buộc đổi), `canbo01` / `Canbo@123`, `giangvien01` / `Giangvien@123`.
- Danh mục: Máy tính, Thiết bị mạng, Thiết bị điện tử, Dụng cụ đo, Thiết bị an toàn.
- Phòng lab: `LAB-A101`, `LAB-A102`, `LAB-B201`.
- Khoảng 10 thiết bị mẫu ở các trạng thái khác nhau.
- Cấu hình: số ngày nhắc trả trước, chu kỳ bảo trì mặc định, tên đơn vị.

Seed dùng `INSERT OR IGNORE` để chạy lại không tạo bản ghi trùng.

## 9. Màn hình và luồng chính

| Luồng | Màn hình | Task |
| --- | --- | --- |
| Đăng nhập | `DangNhapActivity` | UC-01 |
| Quản lý người dùng | `NguoiDungActivity` | UC-02 |
| Đổi mật khẩu | `DoiMatKhauActivity` | UC-03 |
| Danh mục thiết bị | `DanhMucActivity` | UC-10 |
| Phòng lab | `PhongLabActivity` | UC-11 |
| Danh sách thiết bị | `ThietBiListActivity` | UC-12 |
| Thêm/sửa thiết bị | `ThietBiFormActivity` | UC-13, UC-14 |
| Chi tiết thiết bị | `ThietBiDetailActivity` | UC-15 |
| Nhập kho | `NhapKhoActivity` | UC-16 |
| Tạo phiếu mượn | `PhieuMuonFormActivity` | UC-20 |
| Duyệt/giao/trả | `PhieuMuonDetailActivity` | UC-21, UC-22, UC-23 |
| Danh sách phiếu mượn | `PhieuMuonListActivity` | UC-24 |
| Bảo trì | `BaoTriListActivity`, `BaoTriDetailActivity`, `BaoTriFormActivity` | UC-30 → UC-34 |
| Kiểm kê | `KiemKeListActivity`, `KiemKeDetailActivity` | UC-40 → UC-42 |
| Báo cáo | `BaoCaoThietBiActivity`, `BaoCaoMuonTraActivity`, `BaoCaoBaoTriActivity` | UC-50 → UC-53 |
| Nhật ký, thông báo, sao lưu | `NhatKyActivity`, `ThongBaoActivity`, `SaoLuuActivity` | T-04, T-05, T-06 |

## 10. Quy tắc nghiệp vụ cần nhớ

- **Số lượng khả dụng:** `so_luong_kha_dung` là số có thể cho mượn ngay. Khi duyệt phiếu chỉ kiểm tra; khi giao mới trừ. Nếu đến lúc giao không đủ, cán bộ phải đổi thiết bị, từ chối hoặc huỷ phiếu.
- **Không xoá cứng:** thiết bị, phiếu mượn, phiếu bảo trì, đợt kiểm kê dùng xoá mềm hoặc trạng thái huỷ.
- **Không cho mượn vượt khả dụng:** kiểm tra ở cả lúc tạo phiếu, duyệt và giao.
- **Không tạo bảo trì cho thiết bị đang mượn:** phải nhận trả trước.
- **Quá hạn:** tác vụ kiểm tra hằng ngày đánh dấu `qua_han = 1` khi quá `thoi_gian_hen_tra` và phiếu còn `dang_muon`.
- **Gia hạn:** chỉ áp dụng cho phiếu `dang_muon`; thời gian hẹn trả mới phải sau thời gian cũ.
- **Kiểm kê:** khi tạo đợt, chụp số lượng hệ thống vào `kiem_ke_chi_tiet`; chênh lệch = thực tế − hệ thống. Chỉ điều chỉnh số lượng sau khi chốt và phải có lý do.
- **Bảo trì định kỳ:** tính từ lần bảo trì cuối (hoặc ngày mua nếu chưa từng bảo trì) cộng chu kỳ tháng; chu kỳ 0 là tắt nhắc.
- **Nhật ký:** mọi thao tác ghi dữ liệu phải gọi `NhatKyService`; nhật ký không sửa, không xoá.
- **Phân quyền:** kiểm tra ở Service, không chỉ ẩn nút trên UI. Giảng viên chỉ thao tác trên phiếu của mình.

## 11. Cách làm việc

- **Giao việc:** theo file `Phan_cong_task_QLCSVC_Lab.csv`. Tình trạng gồm: Chưa giao → Đã giao → Đang làm → Chờ review → Đang kiểm thử → (Lỗi – trả lại dev) → Đã kiểm thử → Hoàn thành; có thêm “Tạm dừng”.
- **Git:** `dev` là nhánh tích hợp, `main` là nhánh ổn định. Nhánh `feature/UC-23-giao-thiet-bi`; tiêu đề PR bắt đầu bằng mã task (`UC-23: Giao thiết bị`). Quy trình đầy đủ ở [`WORKFLOW.md`](WORKFLOW.md).
- **Code:**
  - Class PascalCase, method camelCase; tên nghiệp vụ tiếng Việt không dấu (`PhieuMuonService.chuyenTrangThai`).
  - Activity mỏng, không viết SQL; SQL nằm trong DAO.
  - Thao tác ghi dữ liệu nằm trong transaction và có nhật ký.
  - Chuỗi hiển thị đưa vào `strings.xml`.
- **Định nghĩa hoàn thành:** theo QĐ-14 trong [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md).

## 12. Câu hỏi còn mở

1. Có cần đồng bộ nhiều máy hoặc nhiều người dùng cùng lúc không? (Hiện tại: không, mỗi máy một CSDL.)
2. Có cần tài khoản cho sinh viên mượn thiết bị không? (Hiện tại: chỉ giảng viên và cán bộ.)
3. Mượn theo từng thiết bị hay theo bộ thiết bị? (Hiện tại: từng thiết bị.)
4. Có cần biên bản bàn giao hoặc chữ ký số khi giao – nhận không?
5. Chu kỳ bảo trì mặc định cho từng danh mục là bao nhiêu tháng?
6. Quy trình thanh lý thiết bị có cần hội đồng, biên bản riêng hay chỉ đổi trạng thái?
7. Có cần quét mã QR trên thiết bị để mở nhanh hồ sơ không?
8. Ứng dụng chỉ dùng tiếng Việt hay cần đa ngôn ngữ?

Nếu một câu trả lời làm đổi phạm vi hoặc tiêu chí nghiệm thu, sửa `docs/_nguon/data.js` theo mục 1 của `QUY_TAC_DA_CHOT.md` rồi sinh lại spec.

## 13. Quy ước đặt tên

| Loại | Quy ước | Ví dụ |
| --- | --- | --- |
| Package | chữ thường, không dấu | `ui.equipment` |
| Class | PascalCase | `ThietBiListActivity` |
| Method | camelCase | `layDanhSachThietBi()` |
| Hằng số | UPPER_SNAKE_CASE | `TRANG_THAI_SAN_SANG` |
| Bảng, cột | snake_case tiếng Việt không dấu | `phieu_muon_chi_tiet` |
| Layout | snake_case | `activity_thiet_bi_list.xml` |
| ID view | camelCase | `rvThietBi`, `btnLuu` |
| Nhánh git | `feature/UC-xx-mo-ta` | `feature/UC-20-tao-phieu-muon` |

## 14. Đọc thêm

| Tài liệu | Nội dung |
| --- | --- |
| [`HUONG_DAN_CHAY.md`](HUONG_DAN_CHAY.md) | Cài đặt, chạy app, xem CSDL, build APK |
| [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md) | Thiết kế CSDL chi tiết |
| [`WORKFLOW.md`](WORKFLOW.md) | Quy trình làm việc và CI |
| [`spec/`](spec/README.md) | Spec từng task |
| [`_nguon/README.md`](_nguon/README.md) | Cách sửa và sinh lại tài liệu |
