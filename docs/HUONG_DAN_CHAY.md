# Hướng dẫn chạy project – QLCSVC Lab

Hướng dẫn cài đặt, chạy ứng dụng Android, xem CSDL SQLite, build APK và xử lý lỗi thường gặp.

Quy trình làm việc (nhánh, PR, review) nằm ở [`WORKFLOW.md`](WORKFLOW.md).

Cập nhật: 04/12/2026.

## 1. Cần cài sẵn

| Phần mềm | Phiên bản | Ghi chú |
| --- | --- | --- |
| Android Studio | Ladybug hoặc mới hơn | Có sẵn Android SDK Manager và emulator |
| JDK | 17 | Android Studio thường đóng gói sẵn; không dùng JDK 21 cho Gradle nếu chưa cấu hình |
| Android SDK | API 34 | Cài trong **Tools → SDK Manager** |
| Git | | |
| Thiết bị/emulator | API 26 trở lên | Emulator Pixel 6 API 34 là đủ |
| Docker + Compose | Tuỳ chọn | Dùng để tạo CSDL phát triển trong `docker/sqlite` |

Kiểm tra nhanh trong terminal:

```bash
java -version        # phải là 17.x
git --version
adb devices          # phải thấy emulator hoặc thiết bị
```

Nếu `adb` chưa có trong PATH, dùng đường dẫn trong `~/Android/Sdk/platform-tools/adb` hoặc thêm vào PATH.

## 2. Lấy code

```bash
git clone <URL-repo>
cd manage_lab_equipment
git switch dev
```

Nếu repo chưa có nhánh `dev`, tạo từ `main` theo QĐ-11 trước khi bắt đầu làm task.

## 3. Mở Android Studio và sync

1. **File → Open**, chọn thư mục gốc dự án.
2. Đợi Gradle sync lần đầu (có thể vài phút).
3. Kiểm tra **File → Project Structure → SDK Location**:
   - JDK: 17
   - Android SDK: đường dẫn SDK đã cài
4. Nếu Gradle báo thiếu SDK 34, mở **Tools → SDK Manager**, cài **Android 14 (API 34)** và **Android SDK Build-Tools**.
5. Chạy:

   ```bash
   ./gradlew --version
   ./gradlew tasks
   ```

Trên Windows dùng `gradlew.bat`. Trong Git Bash có thể dùng `./gradlew`.

## 4. Chạy app

### 4.1. Bằng Android Studio

1. Chọn cấu hình `app` ở thanh trên.
2. Chọn emulator hoặc thiết bị thật.
3. Bấm **Run ▶** (Shift+F10).

### 4.2. Bằng dòng lệnh

```bash
./gradlew installDebug
adb shell am start -n com.example.manage_lab_equipment/.ui.main.MainActivity
```

Nếu màn hình chính nằm ở package khác, xem `AndroidManifest.xml` để lấy tên Activity đúng.

### 4.3. Lần chạy đầu

- App tạo CSDL `qlcsvc_lab.db`, bảng và dữ liệu seed ở lần mở đầu tiên.
- Đăng nhập bằng tài khoản demo ở mục 5.
- Tài khoản `admin` bị bắt buộc đổi mật khẩu ở lần đầu.

## 5. Tài khoản demo

| Tài khoản | Mật khẩu | Vai trò | Dùng để |
| --- | --- | --- | --- |
| `admin` | `Admin@123` | Quản trị | Quản lý người dùng, danh mục, sao lưu, nhật ký |
| `canbo01` | `Canbo@123` | Cán bộ | Thiết bị, mượn – trả, bảo trì, kiểm kê, báo cáo |
| `giangvien01` | `Giangvien@123` | Giảng viên | Xem thiết bị, tạo phiếu mượn của mình |

Đây là tài khoản demo cho phát triển. Khi nghiệm thu hoặc dùng thật, đổi mật khẩu và không đưa tài khoản thật vào repo.

## 6. Xem CSDL SQLite

### 6.1. Tạo CSDL phát triển bằng Docker (tuỳ chọn)

Docker trong `docker/sqlite/` cung cấp `sqlite3` CLI, schema và seed để tạo `qlcsvc_lab.db` trên máy, dùng để đối chiếu hoặc thử truy vấn. SQLite là CSDL dạng tệp, container không mở cổng và không chạy server.

```bash
cd docker/sqlite
docker compose build
docker compose run --rm sqlite ./create_db.sh
docker compose run --rm sqlite ./shell.sh
```

CSDL nằm ở `docker/sqlite/data/qlcsvc_lab.db`. Tạo lại bằng `./create_db.sh --force`. Chi tiết ở [`../docker/sqlite/README.md`](../docker/sqlite/README.md).

### 6.2. Database Inspector (khuyến nghị)

1. Chạy app trên emulator/thiết bị.
2. Trong Android Studio: **View → Tool Windows → App Inspection**.
3. Chọn tiến trình `com.example.manage_lab_equipment`.
4. Mở tab **Database Inspector**, chọn `qlcsvc_lab.db`.
5. Có thể chạy truy vấn SQL trực tiếp trong cửa sổ Inspector.

### 6.3. Lấy tệp CSDL ra ngoài

```bash
adb shell "run-as com.example.manage_lab_equipment ls -l databases"
adb exec-out run-as com.example.manage_lab_equipment cat databases/qlcsvc_lab.db > qlcsvc_lab.db
```

Mở `qlcsvc_lab.db` bằng DB Browser for SQLite hoặc DBeaver. Nếu app dùng WAL, lấy thêm `qlcsvc_lab.db-wal` và `qlcsvc_lab.db-shm`, hoặc tắt app trước khi copy.

### 6.4. Đường dẫn trên thiết bị

```text
/data/data/com.example.manage_lab_equipment/databases/qlcsvc_lab.db
```

Không thể truy cập đường dẫn này nếu thiết bị chưa root, trừ khi dùng `run-as` với app debuggable.

## 7. Reset dữ liệu

Chọn một trong các cách:

```bash
# Xoá dữ liệu app, giữ app đã cài
adb shell pm clear com.example.manage_lab_equipment

# Gỡ rồi cài lại
adb uninstall com.example.manage_lab_equipment
./gradlew installDebug
```

Hoặc trên emulator: **Settings → Apps → ManageLabEquipment → Storage → Clear data**.

Sau khi reset, mở app để seed lại dữ liệu mẫu.

## 8. Build APK

### 8.1. APK debug

```bash
./gradlew clean assembleDebug
```

Tệp ra:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Cài lên thiết bị:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 8.2. APK release

Với bài tập lớn, có thể dùng APK debug để nộp. Nếu cần APK release:

1. Tạo keystore (không commit keystore và mật khẩu):

   ```bash
   keytool -genkeypair -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias qlcsvc
   ```

2. Khai báo `signingConfigs` trong `app/build.gradle` và đọc mật khẩu từ biến môi trường hoặc `keystore.properties` đã gitignore.
3. Build:

   ```bash
   ./gradlew assembleRelease
   ```

4. Tệp ra: `app/build/outputs/apk/release/app-release.apk`.

Không commit `release.jks`, `keystore.properties` hay mật khẩu keystore.

## 9. Test và lint

```bash
./gradlew testDebugUnitTest          # unit test
./gradlew connectedDebugAndroidTest  # instrumentation, cần emulator/thiết bị
./gradlew lint                       # kiểm tra lint
./gradlew lintDebug                  # chỉ variant debug
```

Chạy một test cụ thể:

```bash
./gradlew testDebugUnitTest --tests "*PhieuMuonServiceTest"
./gradlew testDebugUnitTest --tests "*PhieuMuonServiceTest.testKhongChoMuonVuotSoLuongKhaDung"
```

Trước khi mở PR, chạy tối thiểu:

```bash
./gradlew lint testDebugUnitTest assembleDebug
```

## 10. Sao lưu và khôi phục

Chức năng nằm ở màn hình `SaoLuuActivity`, chỉ vai trò quản trị dùng được (T-06).

- **Sao lưu:** chọn vị trí qua Storage Access Framework, app copy `qlcsvc_lab.db` ra ngoài.
- **Khôi phục:** chọn tệp `.db`, app kiểm tra định dạng và phiên bản schema, sao lưu bản hiện tại rồi ghi đè.
- Không khôi phục tệp từ phiên bản schema mới hơn app.
- Tệp sao lưu có dữ liệu người dùng; không commit hoặc gửi công khai.

## 11. Lỗi thường gặp

| Hiện tượng | Nguyên nhân, cách xử lý |
| --- | --- |
| `Unsupported class file major version` hoặc Gradle sync lỗi JDK | Gradle đang dùng JDK sai. Vào **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK**, chọn 17 |
| `SDK location not found` | Chưa cấu hình SDK. Tạo `local.properties` với `sdk.dir=...` hoặc mở lại project trong Android Studio |
| `Failed to find target with hash string 'android-34'` | Chưa cài API 34. Mở SDK Manager và cài |
| Emulator không khởi động | Kiểm tra virtualization (HAXM/WHPX) hoặc dùng thiết bị thật |
| `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | App đã cài với chữ ký khác. Gỡ app rồi cài lại |
| `android.database.sqlite.SQLiteConstraintException: FOREIGN KEY constraint failed` | Xoá dữ liệu đang được tham chiếu. Kiểm tra thứ tự xoá hoặc dùng xoá mềm |
| `SQLiteDatabaseLockedException` | Có kết nối chưa đóng hoặc thao tác ghi song song. Dùng một kết nối quản lý và transaction ngắn |
| `IllegalStateException: Chưa có bước nâng cấp cho phiên bản N` | Tăng `DATABASE_VERSION` nhưng chưa viết nhánh `onUpgrade`. Bổ sung bước nâng cấp |
| App crash khi mở màn hình có RecyclerView | Kiểm tra adapter, layout item và dữ liệu null |
| Thông báo không hiện trên Android 13+ | Chưa cấp quyền `POST_NOTIFICATIONS`. Xin quyền trong màn hình cài đặt hoặc lần đầu dùng |
| Mở app thấy dữ liệu cũ sau khi sửa seed | Seed chỉ chạy khi tạo CSDL. Xoá dữ liệu app rồi mở lại |
| File CSV mở bằng Excel bị lỗi tiếng Việt | Kiểm tra ghi BOM UTF-8. Dùng `CsvWriter` của T-07, không tự ghi bằng `FileWriter` mặc định |
| `lint` báo lỗi nhưng app vẫn chạy | Đọc báo cáo `app/build/reports/lint-results-debug.html`, sửa hoặc suppress có lý do |

## 12. Đọc thêm

| Tài liệu | Nội dung |
| --- | --- |
| [`QUY_TAC_DA_CHOT.md`](QUY_TAC_DA_CHOT.md) | Các quy tắc đã chốt; mâu thuẫn thì file này đúng |
| [`TONG_QUAN_DU_AN.md`](TONG_QUAN_DU_AN.md) | Tổng quan dự án, vai trò, trạng thái, nghiệp vụ |
| [`WORKFLOW.md`](WORKFLOW.md) | Quy trình từ đọc spec đến kiểm thử, nhánh git, CI |
| [`KIEN_TRUC_CSDL.md`](KIEN_TRUC_CSDL.md) | Thiết kế CSDL |
| [`spec/`](spec/README.md) | Spec theo task, xếp theo đợt và phụ thuộc |
| [`_nguon/README.md`](_nguon/README.md) | Cách sửa `data.js` và sinh lại spec, bảng phân công |
