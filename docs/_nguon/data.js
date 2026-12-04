// Nguồn dữ liệu duy nhất cho spec Markdown và bảng phân công task.
// Mỗi UC/T = một task. dot: đợt triển khai gợi ý.
//   Đợt 1: nền tảng và tài khoản
//   Đợt 2: thiết bị, danh mục, mượn – trả
//   Đợt 3: bảo trì, kiểm kê, báo cáo

const PHAN_HE = [
  {
    ma: "A", ten: "Tài khoản & phân quyền", module: "ui/auth, ui/user, service/AuthService",
    prefix: "Đăng nhập, người dùng, đổi mật khẩu",
    gioi_thieu: "Đăng nhập cục bộ, quản lý tài khoản và vai trò, đổi mật khẩu. Mọi phân hệ khác phụ thuộc vào phân hệ này."
  },
  {
    ma: "B", ten: "Thiết bị & danh mục", module: "ui/equipment, ui/catalog, data/dao",
    prefix: "Danh mục thiết bị, phòng lab, danh sách và chi tiết thiết bị",
    gioi_thieu: "Danh mục thiết bị, phòng lab, hồ sơ thiết bị, tìm kiếm – lọc, nhập kho và điều chỉnh số lượng."
  },
  {
    ma: "C", ten: "Mượn – trả thiết bị", module: "ui/borrow, service/PhieuMuonService",
    prefix: "Phiếu mượn, duyệt, giao, trả, gia hạn, huỷ",
    gioi_thieu: "Tạo phiếu mượn, duyệt hoặc từ chối, giao thiết bị, nhận trả, gia hạn và xử lý quá hạn."
  },
  {
    ma: "D", ten: "Bảo trì & sửa chữa", module: "ui/maintenance, service/BaoTriService",
    prefix: "Phiếu bảo trì, tiến độ, chi phí, nhắc định kỳ",
    gioi_thieu: "Tạo phiếu bảo trì – sửa chữa, cập nhật tiến độ và chi phí, hoàn tất, nhắc bảo trì định kỳ."
  },
  {
    ma: "E", ten: "Kiểm kê", module: "ui/inventory, service/KiemKeService",
    prefix: "Đợt kiểm kê, ghi nhận kết quả, chốt và báo cáo chênh lệch",
    gioi_thieu: "Tạo đợt kiểm kê theo phòng hoặc danh mục, ghi nhận số lượng thực tế, chốt đợt và xử lý chênh lệch."
  },
  {
    ma: "F", ten: "Báo cáo & thống kê", module: "ui/report, service/BaoCaoService",
    prefix: "Thống kê thiết bị, mượn – trả, bảo trì, xuất CSV",
    gioi_thieu: "Thống kê thiết bị theo danh mục – phòng – trạng thái, báo cáo mượn trả, bảo trì và xuất CSV."
  },
  {
    ma: "G", ten: "Nền tảng", module: "core, data, service, util",
    prefix: "Khung dự án, SQLite, điều hướng, nhật ký, thông báo, sao lưu",
    gioi_thieu: "Các task kỹ thuật dùng chung: khung Android, tầng SQLite, theme – điều hướng, nhật ký thao tác, thông báo cục bộ, sao lưu và xuất tệp."
  },
];

const UC = [
  // ───────────── G. Nền tảng
  {
    id: "T-01", ph: "G", name: "Khung dự án Android Java và cấu trúc package", actor: "Dev",
    loai: "NỀN TẢNG", dot: 1, screen: "Android Studio project, màn hình chính rỗng",
    tables: "—", deps: "—",
    desc: "Tạo khung ứng dụng Android native bằng Java, cấu hình Gradle, package, minSdk/targetSdk, theme Material và cấu trúc package theo phân lớp. Đây là task đầu tiên, mọi task khác phụ thuộc vào nó.",
    pre: ["Android Studio đã cài; JDK 17; Android SDK 34; thiết bị hoặc emulator API 26 trở lên."],
    flow: [
      "Tạo project Empty Views Activity, ngôn ngữ Java, package com.example.manage_lab_equipment.",
      "Cấu hình compileSdk 34, minSdk 26, targetSdk 34, Java 17 và bật viewBinding.",
      "Tạo cấu trúc package core, data, model, service, ui, adapter, util.",
      "Thêm Material Components, RecyclerView, ConstraintLayout và WorkManager.",
      "Build assembleDebug và chạy thử trên emulator."
    ],
    alt: [
      "Gradle sync lỗi do JDK: đổi Gradle JDK về 17 trong Android Studio.",
      "Thiếu SDK 34: cài qua SDK Manager rồi sync lại."
    ],
    ac: [
      "./gradlew assembleDebug tạo APK không lỗi.",
      "Ứng dụng mở được màn hình chính rỗng, không crash.",
      "Cấu trúc package và quy ước viewBinding có trong project.",
      "minSdk 26, targetSdk 34 và Java 17 được ghi trong build.gradle."
    ]
  },
  {
    id: "T-02", ph: "G", name: "Tầng CSDL SQLite: schema, seed và nâng cấp phiên bản", actor: "Dev",
    loai: "NỀN TẢNG", dot: 1, screen: "DatabaseHelper, BaseDao",
    tables: "tất cả bảng trong KIEN_TRUC_CSDL.md", deps: "T-01",
    desc: "Xây dựng tầng truy cập SQLite: DatabaseHelper tạo toàn bộ bảng, khoá ngoại, chỉ mục; seed dữ liệu mẫu; quản lý phiên bản schema bằng PRAGMA user_version và onUpgrade.",
    pre: ["T-01 hoàn thành."],
    flow: [
      "Khai báo hằng số tên bảng/cột và câu lệnh CREATE TABLE trong DatabaseHelper.",
      "Bật foreign_keys trong onConfigure; tạo bảng và index trong onCreate.",
      "Seed tài khoản quản trị, danh mục, phòng lab, thiết bị mẫu và cấu hình.",
      "Cung cấp BaseDao với helper mở/đóng kết nối và transaction.",
      "Tăng DATABASE_VERSION và viết nhánh onUpgrade khi schema thay đổi."
    ],
    alt: [
      "Tạo bảng lỗi: rollback transaction, ghi log và không để CSDL nửa vời.",
      "Nâng cấp schema thất bại: giữ nguyên dữ liệu cũ và báo lỗi rõ ràng."
    ],
    ac: [
      "CSDL qlcsvc_lab.db được tạo ở lần mở app đầu tiên.",
      "Khoá ngoại được bật và chặn xoá dữ liệu đang được tham chiếu.",
      "Seed chạy lại không tạo bản ghi trùng.",
      "PRAGMA user_version bằng DATABASE_VERSION.",
      "Có test kiểm tra việc tạo bảng và seed."
    ]
  },
  {
    id: "T-03", ph: "G", name: "Theme, điều hướng theo vai trò và tiện ích dùng chung", actor: "Dev",
    loai: "NỀN TẢNG", dot: 1, screen: "MainActivity, BaseActivity, BaseFragment",
    tables: "—", deps: "T-01",
    desc: "Tạo theme Material, màu trạng thái, icon, điều hướng theo vai trò và các tiện ích dùng chung: định dạng ngày, tiền, kiểm tra dữ liệu và hiển thị thông báo.",
    pre: ["T-01 hoàn thành."],
    flow: [
      "Định nghĩa theme sáng/tối và bộ màu trạng thái.",
      "Tạo màn hình chính với bottom navigation hoặc drawer theo vai trò.",
      "Viết Validator, DateUtils, MoneyUtils và UiUtils.",
      "Tạo BaseActivity/BaseFragment xử lý session và thông báo chung."
    ],
    alt: [
      "Người dùng chưa đăng nhập: chuyển về UC-01.",
      "Vai trò không có mục nào: hiển thị màn hình trống có hướng dẫn."
    ],
    ac: [
      "Màn hình chính hiển thị đúng mục theo vai trò.",
      "Định dạng ngày dd/MM/yyyy và tiền VND có unit test.",
      "Không hard-code màu hoặc chuỗi hiển thị trong Activity.",
      "Điều hướng bằng Intent tường minh, không dùng tên class dạng chuỗi."
    ]
  },
  {
    id: "T-04", ph: "G", name: "Nhật ký thao tác dùng chung", actor: "Hệ thống, Quản trị",
    loai: "NỀN TẢNG", dot: 1, screen: "NhatKyActivity, NhatKyService",
    tables: "nhat_ky_thao_tac", deps: "T-02",
    desc: "Dịch vụ ghi nhật ký thao tác dùng chung. Mọi thao tác thêm, sửa, xoá, đổi trạng thái gọi NhatKyService để lưu người thực hiện, hành động, đối tượng và dữ liệu trước/sau.",
    pre: ["T-02 hoàn thành."],
    flow: [
      "Tạo bảng nhat_ky_thao_tac và model NhatKy.",
      "Viết NhatKyService.ghi(userId, hanhDong, loaiDoiTuong, maDoiTuong, truoc, sau).",
      "Gọi service từ các Service nghiệp vụ trong cùng transaction.",
      "Tạo màn hình xem nhật ký cho quản trị, lọc theo thời gian và đối tượng."
    ],
    alt: [
      "Ghi nhật ký lỗi: không chặn nghiệp vụ chính nhưng ghi log kỹ thuật.",
      "Người dùng đã bị xoá: vẫn lưu user_id và hiển thị mã."
    ],
    ac: [
      "Mọi thao tác ghi dữ liệu ở các task sau đều tạo bản ghi nhật ký.",
      "Nhật ký chỉ ghi thêm, không sửa và không xoá.",
      "Quản trị xem và lọc được nhật ký.",
      "Dữ liệu trước/sau chỉ chứa các trường thay đổi."
    ]
  },
  {
    id: "T-05", ph: "G", name: "Thông báo cục bộ nhắc hạn mượn và bảo trì", actor: "Hệ thống",
    loai: "NỀN TẢNG", dot: 3, screen: "NotificationHelper, ThongBaoActivity",
    tables: "thong_bao, phieu_muon, thiet_bi", deps: "T-03",
    desc: "Thông báo cục bộ nhắc người dùng về phiếu mượn sắp đến hạn, quá hạn và thiết bị đến kỳ bảo trì. Dùng NotificationManager, channel riêng và kiểm tra quyền POST_NOTIFICATIONS trên Android 13 trở lên.",
    pre: ["T-03 hoàn thành."],
    flow: [
      "Tạo NotificationHelper và các channel nhac-tra, bao-tri.",
      "Tính danh sách cần nhắc khi app mở hoặc theo WorkManager định kỳ.",
      "Hiển thị thông báo; bấm vào mở đúng màn hình chi tiết.",
      "Lưu thông báo vào bảng thong_bao để xem lại."
    ],
    alt: [
      "Chưa được cấp quyền thông báo: hiển thị nhắc trong app.",
      "Thiết bị tắt thông báo: vẫn ghi vào bảng thong_bao."
    ],
    ac: [
      "Có thông báo trước hạn trả theo cấu hình.",
      "Phiếu quá hạn được đánh dấu và nhắc.",
      "Thiết bị đến chu kỳ bảo trì được nhắc.",
      "Android 13 trở lên xin quyền trước khi gửi."
    ]
  },
  {
    id: "T-06", ph: "G", name: "Sao lưu và khôi phục CSDL SQLite", actor: "Quản trị",
    loai: "NỀN TẢNG", dot: 3, screen: "SaoLuuActivity",
    tables: "—", deps: "T-02",
    desc: "Sao lưu và khôi phục CSDL SQLite qua Storage Access Framework. Quản trị xuất file .db kèm metadata, chọn file để khôi phục sau khi xác nhận.",
    pre: ["T-02 hoàn thành."],
    flow: [
      "Mở SAF để chọn nơi lưu; đóng kết nối tạm thời và copy file CSDL ra ngoài.",
      "Ghi kèm tên file, thời gian và phiên bản schema.",
      "Khi khôi phục, kiểm tra file, phiên bản và tính hợp lệ trước khi ghi đè.",
      "Sao lưu bản hiện tại trước khi khôi phục."
    ],
    alt: [
      "File không hợp lệ: báo lỗi và không ghi đè.",
      "Phiên bản schema mới hơn app: từ chối khôi phục."
    ],
    ac: [
      "Xuất được file sao lưu và mở lại được bằng SQLite.",
      "Khôi phục trả dữ liệu về đúng thời điểm sao lưu.",
      "Khôi phục file sai định dạng không làm hỏng CSDL hiện tại.",
      "Chỉ quản trị dùng được chức năng này."
    ]
  },
  {
    id: "T-07", ph: "G", name: "Xuất CSV UTF-8 và chia sẻ tệp", actor: "Dev",
    loai: "NỀN TẢNG", dot: 3, screen: "CsvWriter, FileProvider",
    tables: "—", deps: "T-03",
    desc: "Tiện ích xuất CSV UTF-8 có BOM để mở đúng tiếng Việt trong Excel, và chia sẻ tệp qua FileProvider. Dùng chung cho các báo cáo ở phân hệ F.",
    pre: ["T-03 hoàn thành."],
    flow: [
      "Viết CsvWriter nhận tiêu đề và danh sách dòng.",
      "Ghi file vào bộ nhớ trong hoặc cache với BOM UTF-8.",
      "Khai báo FileProvider và tạo Intent chia sẻ.",
      "Trả về đường dẫn và tên file cho màn hình báo cáo."
    ],
    alt: [
      "Không có ứng dụng chia sẻ: lưu file và báo đường dẫn.",
      "Ghi file lỗi: báo lỗi, không crash."
    ],
    ac: [
      "File CSV mở bằng Excel hiển thị đúng tiếng Việt.",
      "Có thể chia sẻ qua các ứng dụng trên máy.",
      "Tên file có tiền tố báo cáo và ngày xuất.",
      "Không ghi dữ liệu ngoài phạm vi báo cáo đang xem."
    ]
  },

  // ───────────── A. Tài khoản & phân quyền
  {
    id: "UC-01", ph: "A", name: "Đăng nhập", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 1, screen: "DangNhapActivity",
    tables: "users", deps: "T-01, T-02",
    desc: "Cán bộ và giảng viên đăng nhập vào ứng dụng bằng tài khoản cục bộ. Mật khẩu lưu dạng hash, phiên đăng nhập lưu trong SharedPreferences; màn hình chính thay đổi theo vai trò.",
    pre: ["T-01, T-02 hoàn thành.", "Có tài khoản seed hoặc tài khoản do quản trị tạo (UC-02)."],
    flow: [
      "Mở DangNhapActivity, nhập tên đăng nhập và mật khẩu.",
      "Kiểm tra dữ liệu không rỗng; tìm người dùng đang hoạt động.",
      "So khớp mật khẩu bằng hàm băm; nếu đúng tạo phiên.",
      "Nếu bắt buộc đổi mật khẩu, chuyển sang UC-03.",
      "Chuyển về màn hình chính theo vai trò."
    ],
    alt: [
      "Sai tài khoản hoặc mật khẩu: báo lỗi chung, không tiết lộ tài khoản có tồn tại.",
      "Tài khoản bị khoá: báo “Tài khoản đã bị khoá, liên hệ quản trị”.",
      "Để trống trường: báo lỗi ngay trên form."
    ],
    ac: [
      "Cột password_hash chỉ chứa hash, không có mật khẩu rõ.",
      "Đăng nhập đúng vai trò mở đúng màn hình chính.",
      "Sai vai trò không mở được màn hình quản trị.",
      "Đăng xuất xoá phiên; nhấn Back không vào lại màn hình cần đăng nhập.",
      "Phiên đăng nhập còn hiệu lực khi mở lại app."
    ]
  },
  {
    id: "UC-02", ph: "A", name: "Quản lý người dùng và vai trò", actor: "Quản trị",
    loai: "MỚI", dot: 1, screen: "NguoiDungActivity, NguoiDungFormActivity",
    tables: "users, nhat_ky_thao_tac", deps: "UC-01",
    desc: "Quản trị quản lý tài khoản: thêm, sửa, khoá/mở khoá, đặt lại mật khẩu và gán vai trò. Không cho xoá tài khoản quản trị cuối cùng hoặc tự khoá chính mình.",
    pre: ["UC-01 hoàn thành; đăng nhập với vai trò quản trị."],
    flow: [
      "Mở danh sách người dùng, tìm theo tên hoặc tên đăng nhập.",
      "Thêm người dùng: nhập họ tên, tên đăng nhập, vai trò và mật khẩu tạm.",
      "Sửa thông tin hoặc đổi vai trò; ghi nhật ký.",
      "Khoá/mở khoá tài khoản; đặt lại mật khẩu và bật bắt buộc đổi."
    ],
    alt: [
      "Tên đăng nhập trùng: báo lỗi.",
      "Tự khoá hoặc xoá chính mình: chặn.",
      "Xoá quản trị cuối cùng: chặn."
    ],
    ac: [
      "Quản trị tạo được tài khoản cho cả ba vai trò.",
      "Tài khoản bị khoá không đăng nhập được.",
      "Đặt lại mật khẩu buộc đổi ở lần đăng nhập sau.",
      "Mọi thay đổi có nhật ký."
    ]
  },
  {
    id: "UC-03", ph: "A", name: "Đổi mật khẩu", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 1, screen: "DoiMatKhauActivity",
    tables: "users, nhat_ky_thao_tac", deps: "UC-01",
    desc: "Người dùng đổi mật khẩu của mình. Tài khoản mới hoặc vừa được đặt lại mật khẩu bị buộc đổi trước khi dùng các chức năng khác.",
    pre: ["UC-01 hoàn thành."],
    flow: [
      "Mở màn hình đổi mật khẩu.",
      "Nhập mật khẩu hiện tại, mật khẩu mới và xác nhận.",
      "Kiểm tra độ mạnh tối thiểu, khớp xác nhận và khác mật khẩu cũ.",
      "Cập nhật hash, tắt cờ bắt buộc đổi và ghi nhật ký."
    ],
    alt: [
      "Mật khẩu hiện tại sai: báo lỗi.",
      "Mật khẩu mới quá yếu hoặc trùng cũ: báo lỗi.",
      "Xác nhận không khớp: báo lỗi."
    ],
    ac: [
      "Mật khẩu mới tối thiểu 8 ký tự, có chữ và số.",
      "Sau khi đổi, đăng nhập bằng mật khẩu mới thành công.",
      "Tài khoản bắt buộc đổi không vào được màn hình khác trước khi đổi.",
      "Không lưu mật khẩu rõ ở bất kỳ đâu."
    ]
  },

  // ───────────── B. Thiết bị & danh mục
  {
    id: "UC-10", ph: "B", name: "Quản lý danh mục thiết bị", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "DanhMucActivity, DanhMucFormActivity",
    tables: "danh_muc_thiet_bi, nhat_ky_thao_tac", deps: "T-02",
    desc: "Quản lý danh mục thiết bị như máy tính, thiết bị mạng, dụng cụ đo. Danh mục dùng để phân loại, lọc và thống kê thiết bị.",
    pre: ["T-02 hoàn thành."],
    flow: [
      "Mở danh sách danh mục.",
      "Thêm danh mục với mã và tên duy nhất.",
      "Sửa tên, mô tả; xoá mềm nếu chưa có thiết bị.",
      "Ghi nhật ký thay đổi."
    ],
    alt: [
      "Mã hoặc tên trùng: báo lỗi.",
      "Danh mục đang được thiết bị sử dụng: chặn xoá."
    ],
    ac: [
      "Thêm, sửa, xoá mềm danh mục.",
      "Không xoá được danh mục đang có thiết bị.",
      "Danh mục đã xoá không hiện trong form chọn.",
      "Có tìm kiếm theo tên."
    ]
  },
  {
    id: "UC-11", ph: "B", name: "Quản lý phòng lab", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "PhongLabActivity, PhongLabFormActivity",
    tables: "phong_lab, nhat_ky_thao_tac", deps: "T-02",
    desc: "Quản lý phòng lab: mã phòng, tên, toà nhà, tầng, sức chứa. Phòng lab là vị trí của thiết bị và là bộ lọc trong danh sách, kiểm kê.",
    pre: ["T-02 hoàn thành."],
    flow: [
      "Mở danh sách phòng lab.",
      "Thêm phòng với mã duy nhất.",
      "Sửa thông tin; ngừng sử dụng phòng khi không còn thiết bị.",
      "Ghi nhật ký."
    ],
    alt: [
      "Mã phòng trùng: báo lỗi.",
      "Phòng còn thiết bị: chặn xoá hoặc yêu cầu chuyển thiết bị trước."
    ],
    ac: [
      "CRUD phòng lab, xoá mềm.",
      "Không xoá phòng còn thiết bị.",
      "Phòng đã ngừng dùng không hiện trong form chọn.",
      "Danh sách có tìm kiếm."
    ]
  },
  {
    id: "UC-12", ph: "B", name: "Danh sách, tìm kiếm và lọc thiết bị", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 2, screen: "ThietBiListActivity",
    tables: "thiet_bi, danh_muc_thiet_bi, phong_lab", deps: "UC-10, UC-11",
    desc: "Màn hình danh sách thiết bị có tìm kiếm theo mã/tên, lọc theo danh mục, phòng lab, trạng thái và sắp xếp. Hiển thị số lượng tổng và khả dụng.",
    pre: ["UC-10, UC-11 hoàn thành."],
    flow: [
      "Mở danh sách thiết bị.",
      "Nhập từ khoá hoặc chọn bộ lọc.",
      "Truy vấn DAO với điều kiện; phân trang nếu cần.",
      "Hiển thị RecyclerView và trạng thái rỗng khi không có kết quả."
    ],
    alt: [
      "Không có kết quả: hiển thị thông báo và nút xoá lọc.",
      "Dữ liệu bị xoá mềm: không hiển thị."
    ],
    ac: [
      "Tìm được theo mã và tên, không phân biệt hoa thường.",
      "Lọc kết hợp được nhiều tiêu chí.",
      "Hiển thị đúng số lượng khả dụng.",
      "Danh sách cập nhật sau khi thêm hoặc sửa."
    ]
  },
  {
    id: "UC-13", ph: "B", name: "Thêm mới thiết bị", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "ThietBiFormActivity",
    tables: "thiet_bi, nhat_ky_thao_tac", deps: "UC-12",
    desc: "Thêm thiết bị mới với mã duy nhất, danh mục, phòng lab, số lượng, đơn vị, hãng, model, ngày mua, giá, bảo hành và trạng thái ban đầu.",
    pre: ["UC-12 hoàn thành."],
    flow: [
      "Mở form thêm thiết bị.",
      "Nhập và kiểm tra dữ liệu bắt buộc.",
      "Lưu thiết bị; khởi tạo số lượng khả dụng bằng số lượng tổng.",
      "Ghi nhật ký và quay lại danh sách."
    ],
    alt: [
      "Mã thiết bị trùng: báo lỗi.",
      "Số lượng hoặc giá âm: chặn.",
      "Ngày mua sau ngày hiện tại: cảnh báo hoặc chặn theo cấu hình."
    ],
    ac: [
      "Thêm thiết bị thành công và hiện trong danh sách.",
      "Mã thiết bị là duy nhất.",
      "Số lượng khả dụng ban đầu bằng tổng.",
      "Có nhật ký thêm mới."
    ]
  },
  {
    id: "UC-14", ph: "B", name: "Cập nhật và xoá mềm thiết bị", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "ThietBiFormActivity, ThietBiDetailActivity",
    tables: "thiet_bi, nhat_ky_thao_tac", deps: "UC-13",
    desc: "Cập nhật thông tin thiết bị và xoá mềm. Không cho xoá thiết bị đang được mượn hoặc đang bảo trì.",
    pre: ["UC-13 hoàn thành."],
    flow: [
      "Mở chi tiết, chọn sửa.",
      "Thay đổi thông tin; kiểm tra ràng buộc số lượng.",
      "Lưu thay đổi, ghi nhật ký trước/sau.",
      "Xoá mềm khi không còn ràng buộc."
    ],
    alt: [
      "Giảm số lượng tổng xuống dưới số đang mượn: chặn.",
      "Thiết bị đang mượn hoặc bảo trì: chặn xoá."
    ],
    ac: [
      "Cập nhật được thông tin và trạng thái.",
      "Không xoá được thiết bị đang mượn hoặc bảo trì.",
      "Thiết bị xoá mềm không hiện trong danh sách.",
      "Nhật ký lưu đúng trường thay đổi."
    ]
  },
  {
    id: "UC-15", ph: "B", name: "Chi tiết thiết bị và lịch sử", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 2, screen: "ThietBiDetailActivity",
    tables: "thiet_bi, phieu_muon_chi_tiet, phieu_bao_tri, kiem_ke_chi_tiet, lich_su_kho", deps: "UC-13, T-04",
    desc: "Xem chi tiết thiết bị: thông tin, số lượng, trạng thái, vị trí và lịch sử mượn – trả, bảo trì, kiểm kê, điều chỉnh kho.",
    pre: ["UC-13, T-04 hoàn thành."],
    flow: [
      "Mở chi tiết từ danh sách.",
      "Hiển thị thông tin và các tab lịch sử.",
      "Truy vấn lịch sử từ các bảng liên quan.",
      "Cho phép chuyển nhanh sang tạo phiếu mượn hoặc bảo trì."
    ],
    alt: [
      "Không có lịch sử: hiển thị trạng thái rỗng.",
      "Thiết bị đã xoá mềm: chỉ quản trị xem được."
    ],
    ac: [
      "Chi tiết hiển thị đủ thông tin chính và số lượng khả dụng.",
      "Lịch sử mượn, bảo trì, kiểm kê hiển thị đúng thứ tự thời gian.",
      "Có nút tạo phiếu mượn hoặc bảo trì khi có quyền."
    ]
  },
  {
    id: "UC-16", ph: "B", name: "Nhập kho và điều chỉnh số lượng", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "NhapKhoActivity",
    tables: "thiet_bi, lich_su_kho, nhat_ky_thao_tac", deps: "UC-13, T-04",
    desc: "Nhập thêm số lượng hoặc điều chỉnh số lượng thiết bị, có lý do. Mỗi lần thay đổi ghi vào lich_su_kho và cập nhật số lượng tổng, khả dụng.",
    pre: ["UC-13, T-04 hoàn thành."],
    flow: [
      "Mở chức năng nhập kho từ chi tiết thiết bị.",
      "Chọn loại nhập hoặc điều chỉnh, nhập số lượng và lý do.",
      "Cập nhật trong transaction và ghi lịch sử kho.",
      "Ghi nhật ký."
    ],
    alt: [
      "Điều chỉnh làm số lượng âm: chặn.",
      "Số lượng thay đổi bằng 0: báo lỗi."
    ],
    ac: [
      "Số lượng tổng và khả dụng thay đổi đúng.",
      "Mỗi lần thay đổi có bản ghi lich_su_kho.",
      "Không điều chỉnh xuống dưới số đang mượn.",
      "Có nhật ký."
    ]
  },

  // ───────────── C. Mượn – trả
  {
    id: "UC-20", ph: "C", name: "Tạo phiếu mượn thiết bị", actor: "Cán bộ, Giảng viên",
    loai: "MỚI", dot: 2, screen: "PhieuMuonFormActivity",
    tables: "phieu_muon, phieu_muon_chi_tiet, thiet_bi, nhat_ky_thao_tac", deps: "UC-12, UC-02",
    desc: "Tạo phiếu mượn thiết bị cho giảng viên hoặc cán bộ. Phiếu gồm người mượn, thời gian mượn, hẹn trả và danh sách thiết bị với số lượng.",
    pre: ["UC-12, UC-02 hoàn thành."],
    flow: [
      "Mở form tạo phiếu.",
      "Chọn người mượn, thời gian mượn và thời gian hẹn trả.",
      "Thêm từng thiết bị và kiểm tra số lượng khả dụng.",
      "Lưu phiếu ở trạng thái cho_duyet, ghi nhật ký."
    ],
    alt: [
      "Số lượng vượt khả dụng: báo lỗi.",
      "Hẹn trả trước thời gian mượn: báo lỗi.",
      "Không có thiết bị nào: chặn lưu."
    ],
    ac: [
      "Tạo được phiếu với nhiều thiết bị.",
      "Không cho mượn vượt số lượng khả dụng.",
      "Phiếu mới ở trạng thái cho_duyet.",
      "Có nhật ký tạo phiếu."
    ]
  },
  {
    id: "UC-21", ph: "C", name: "Duyệt hoặc từ chối phiếu mượn", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "PhieuMuonDetailActivity",
    tables: "phieu_muon, thiet_bi, nhat_ky_thao_tac", deps: "UC-20",
    desc: "Cán bộ duyệt hoặc từ chối phiếu mượn. Từ chối bắt buộc nhập lý do; duyệt chuyển trạng thái sang da_duyet.",
    pre: ["UC-20 hoàn thành."],
    flow: [
      "Mở danh sách phiếu chờ duyệt.",
      "Xem chi tiết và kiểm tra khả dụng.",
      "Chọn duyệt hoặc từ chối; nhập lý do nếu từ chối.",
      "Cập nhật trạng thái qua PhieuMuonService.chuyenTrangThai và ghi nhật ký."
    ],
    alt: [
      "Thiết bị không còn đủ: không cho duyệt, gợi ý sửa phiếu.",
      "Phiếu đã được xử lý: chặn thao tác lặp."
    ],
    ac: [
      "Duyệt chuyển đúng trạng thái và ghi người duyệt.",
      "Từ chối không có lý do bị chặn.",
      "Không duyệt được phiếu khi thiếu số lượng.",
      "Mọi chuyển trạng thái có nhật ký."
    ]
  },
  {
    id: "UC-22", ph: "C", name: "Giao thiết bị cho người mượn", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "PhieuMuonDetailActivity",
    tables: "phieu_muon, phieu_muon_chi_tiet, thiet_bi, nhat_ky_thao_tac", deps: "UC-21",
    desc: "Cán bộ giao thiết bị cho người mượn. Phiếu chuyển từ da_duyet sang dang_muon; số lượng khả dụng giảm theo từng thiết bị.",
    pre: ["UC-21 hoàn thành."],
    flow: [
      "Mở phiếu đã duyệt.",
      "Kiểm tra thiết bị và tình trạng khi giao.",
      "Xác nhận giao; trừ số lượng khả dụng trong transaction.",
      "Cập nhật trạng thái, ghi người giao và nhật ký."
    ],
    alt: [
      "Thiết bị hỏng khi giao: cho phép đổi thiết bị hoặc huỷ phiếu.",
      "Số lượng không đủ tại thời điểm giao: chặn."
    ],
    ac: [
      "Phiếu chuyển sang dang_muon.",
      "Số lượng khả dụng giảm đúng.",
      "Lưu tình trạng khi giao.",
      "Không giao vượt khả dụng."
    ]
  },
  {
    id: "UC-23", ph: "C", name: "Trả thiết bị và ghi nhận tình trạng", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 2, screen: "PhieuMuonDetailActivity",
    tables: "phieu_muon, phieu_muon_chi_tiet, thiet_bi, nhat_ky_thao_tac", deps: "UC-22",
    desc: "Cán bộ nhận lại thiết bị khi người mượn trả. Phiếu chuyển sang da_tra; số lượng khả dụng tăng lại; ghi nhận tình trạng khi trả.",
    pre: ["UC-22 hoàn thành."],
    flow: [
      "Mở phiếu đang mượn.",
      "Nhập tình trạng từng thiết bị khi trả, ghi chú hư hỏng nếu có.",
      "Xác nhận trả; cộng lại số lượng khả dụng.",
      "Cập nhật trạng thái, thời gian trả thực tế và nhật ký."
    ],
    alt: [
      "Thiết bị hỏng khi trả: ghi nhận và gợi ý tạo phiếu bảo trì.",
      "Trả thiếu số lượng: chặn hoặc ghi nhận theo cấu hình."
    ],
    ac: [
      "Phiếu chuyển sang da_tra và lưu thời gian trả thực tế.",
      "Số lượng khả dụng tăng đúng.",
      "Tình trạng khi trả được lưu.",
      "Thiết bị hỏng có thể chuyển sang bảo trì."
    ]
  },
  {
    id: "UC-24", ph: "C", name: "Danh sách và lọc phiếu mượn", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 2, screen: "PhieuMuonListActivity",
    tables: "phieu_muon, users, thiet_bi", deps: "UC-20",
    desc: "Danh sách phiếu mượn có lọc theo trạng thái, người mượn, khoảng thời gian và tìm theo mã phiếu. Mở được chi tiết phiếu.",
    pre: ["UC-20 hoàn thành."],
    flow: [
      "Mở danh sách phiếu mượn.",
      "Chọn bộ lọc hoặc nhập mã, tên người mượn.",
      "Hiển thị danh sách kèm màu trạng thái.",
      "Bấm vào mở chi tiết và các thao tác phù hợp vai trò."
    ],
    alt: [
      "Không có kết quả: hiển thị trạng thái rỗng.",
      "Phiếu quá hạn: hiển thị nhãn quá hạn."
    ],
    ac: [
      "Lọc được theo trạng thái và khoảng thời gian.",
      "Hiển thị đúng màu hoặc nhãn trạng thái.",
      "Giảng viên chỉ thấy phiếu của mình; cán bộ thấy tất cả.",
      "Mở chi tiết đúng phiếu."
    ]
  },
  {
    id: "UC-25", ph: "C", name: "Gia hạn và xử lý phiếu quá hạn", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "PhieuMuonDetailActivity, ThongBaoActivity",
    tables: "phieu_muon, thong_bao, nhat_ky_thao_tac", deps: "UC-24, T-05",
    desc: "Gia hạn thời gian trả và xử lý phiếu quá hạn. Cán bộ có thể duyệt gia hạn; hệ thống đánh dấu quá hạn khi quá thời gian hẹn trả.",
    pre: ["UC-24, T-05 hoàn thành."],
    flow: [
      "Mở phiếu đang mượn, chọn gia hạn.",
      "Nhập thời gian hẹn trả mới và lý do.",
      "Cập nhật thời gian hẹn trả, ghi nhật ký.",
      "Tác vụ kiểm tra hằng ngày đánh dấu qua_han cho phiếu quá hạn."
    ],
    alt: [
      "Thời gian mới không sau thời gian cũ: chặn.",
      "Phiếu đã trả hoặc đã huỷ: không cho gia hạn."
    ],
    ac: [
      "Gia hạn cập nhật đúng thời gian hẹn trả.",
      "Phiếu quá hạn có cờ qua_han = 1.",
      "Có thông báo nhắc trước hạn và khi quá hạn.",
      "Mọi thay đổi có nhật ký."
    ]
  },
  {
    id: "UC-26", ph: "C", name: "Huỷ phiếu mượn", actor: "Quản trị, Cán bộ, Giảng viên",
    loai: "MỚI", dot: 2, screen: "PhieuMuonDetailActivity",
    tables: "phieu_muon, nhat_ky_thao_tac", deps: "UC-20, T-04",
    desc: "Huỷ phiếu mượn khi phiếu còn ở trạng thái cho_duyet hoặc da_duyet và chưa giao thiết bị. Bắt buộc nhập lý do.",
    pre: ["UC-20, T-04 hoàn thành."],
    flow: [
      "Mở phiếu của mình hoặc phiếu cán bộ quản lý.",
      "Chọn huỷ và nhập lý do.",
      "Chuyển trạng thái sang da_huy; không thay đổi số lượng vì chưa giao.",
      "Ghi nhật ký."
    ],
    alt: [
      "Phiếu đã giao: không cho huỷ, phải trả thiết bị.",
      "Không có lý do: chặn."
    ],
    ac: [
      "Huỷ được phiếu chưa giao.",
      "Không huỷ được phiếu đang mượn hoặc đã trả.",
      "Lý do được lưu và hiển thị.",
      "Có nhật ký huỷ."
    ]
  },

  // ───────────── D. Bảo trì & sửa chữa
  {
    id: "UC-30", ph: "D", name: "Tạo phiếu bảo trì hoặc sửa chữa", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoTriFormActivity",
    tables: "phieu_bao_tri, thiet_bi, nhat_ky_thao_tac", deps: "UC-15",
    desc: "Tạo phiếu bảo trì hoặc sửa chữa cho thiết bị. Ghi nhận loại, mô tả, ngày bắt đầu, chi phí dự kiến và nhà cung cấp.",
    pre: ["UC-15 hoàn thành."],
    flow: [
      "Mở form tạo phiếu bảo trì từ chi tiết thiết bị.",
      "Chọn loại định kỳ hoặc sửa chữa, nhập mô tả và ngày bắt đầu.",
      "Lưu phiếu ở trạng thái tiep_nhan.",
      "Nếu thiết bị không còn dùng được, chuyển trạng thái thiết bị sang dang_bao_tri."
    ],
    alt: [
      "Thiết bị đang mượn: chặn tạo phiếu bảo trì.",
      "Thiết bị đã thanh lý: chặn."
    ],
    ac: [
      "Tạo được phiếu bảo trì cho thiết bị hợp lệ.",
      "Thiết bị chuyển trạng thái phù hợp.",
      "Có nhật ký tạo phiếu.",
      "Không tạo được cho thiết bị đang mượn."
    ]
  },
  {
    id: "UC-31", ph: "D", name: "Cập nhật tiến độ và chi phí bảo trì", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoTriDetailActivity",
    tables: "phieu_bao_tri, nhat_ky_thao_tac", deps: "UC-30",
    desc: "Cập nhật tiến độ phiếu bảo trì: trạng thái, chi phí thực tế, nhà cung cấp, ghi chú và ngày kết thúc dự kiến.",
    pre: ["UC-30 hoàn thành."],
    flow: [
      "Mở phiếu bảo trì.",
      "Cập nhật trạng thái tiep_nhan sang dang_sua.",
      "Nhập chi phí thực tế và ghi chú.",
      "Lưu thay đổi, ghi nhật ký trước/sau."
    ],
    alt: [
      "Phiếu đã hoàn thành: không sửa chi phí.",
      "Chi phí âm: chặn."
    ],
    ac: [
      "Cập nhật được trạng thái và chi phí.",
      "Không sửa được phiếu đã chốt.",
      "Nhật ký lưu đúng thay đổi."
    ]
  },
  {
    id: "UC-32", ph: "D", name: "Hoàn tất bảo trì và cập nhật thiết bị", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoTriDetailActivity",
    tables: "phieu_bao_tri, thiet_bi, nhat_ky_thao_tac", deps: "UC-31",
    desc: "Hoàn tất bảo trì: chốt chi phí, ghi ngày kết thúc và đưa thiết bị về trạng thái phù hợp (sẵn sàng, hỏng hoặc thanh lý).",
    pre: ["UC-31 hoàn thành."],
    flow: [
      "Mở phiếu đang sửa.",
      "Nhập kết quả và chi phí cuối cùng.",
      "Chọn trạng thái mới của thiết bị.",
      "Chuyển phiếu sang hoan_thanh, cập nhật thiết bị và ghi nhật ký."
    ],
    alt: [
      "Không sửa được: chọn trạng thái hỏng hoặc thanh lý.",
      "Thiếu chi phí: cảnh báo nhưng cho phép nếu có lý do."
    ],
    ac: [
      "Phiếu chuyển sang hoan_thanh.",
      "Thiết bị được cập nhật trạng thái đúng.",
      "Chi phí cuối cùng được lưu.",
      "Có nhật ký."
    ]
  },
  {
    id: "UC-33", ph: "D", name: "Danh sách và lọc phiếu bảo trì", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoTriListActivity",
    tables: "phieu_bao_tri, thiet_bi", deps: "UC-30",
    desc: "Danh sách và lọc phiếu bảo trì theo trạng thái, loại, thiết bị, khoảng thời gian; xem chi tiết và chi phí.",
    pre: ["UC-30 hoàn thành."],
    flow: [
      "Mở danh sách phiếu bảo trì.",
      "Chọn bộ lọc.",
      "Hiển thị danh sách kèm trạng thái và chi phí.",
      "Bấm mở chi tiết."
    ],
    alt: [
      "Không có kết quả: trạng thái rỗng.",
      "Thiết bị đã xoá: vẫn hiển thị tên trong lịch sử."
    ],
    ac: [
      "Lọc được theo trạng thái, loại và thời gian.",
      "Tổng chi phí hiển thị theo bộ lọc.",
      "Mở chi tiết đúng phiếu."
    ]
  },
  {
    id: "UC-34", ph: "D", name: "Nhắc bảo trì định kỳ", actor: "Quản trị, Cán bộ, Hệ thống",
    loai: "MỚI", dot: 3, screen: "BaoTriCauHinhActivity, ThongBaoActivity",
    tables: "thiet_bi, phieu_bao_tri, thong_bao", deps: "UC-32, T-05",
    desc: "Cấu hình chu kỳ bảo trì định kỳ cho thiết bị và nhắc khi đến hạn. Hệ thống tính ngày đến hạn từ lần bảo trì cuối và chu kỳ tháng.",
    pre: ["UC-32, T-05 hoàn thành."],
    flow: [
      "Cấu hình chu kỳ bảo trì trong chi tiết thiết bị hoặc danh mục.",
      "Tác vụ kiểm tra hằng ngày tính thiết bị đến hạn.",
      "Tạo thông báo nhắc và ghi vào bảng thong_bao.",
      "Cán bộ có thể tạo phiếu bảo trì từ thông báo."
    ],
    alt: [
      "Thiết bị chưa từng bảo trì: tính từ ngày mua.",
      "Chu kỳ bằng 0: tắt nhắc."
    ],
    ac: [
      "Thiết bị đến hạn được nhắc đúng.",
      "Tắt chu kỳ thì không nhắc.",
      "Từ thông báo tạo được phiếu bảo trì.",
      "Cấu hình lưu trong CSDL."
    ]
  },

  // ───────────── E. Kiểm kê
  {
    id: "UC-40", ph: "E", name: "Tạo đợt kiểm kê", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "KiemKeFormActivity",
    tables: "dot_kiem_ke, kiem_ke_chi_tiet, thiet_bi, nhat_ky_thao_tac", deps: "UC-12",
    desc: "Tạo đợt kiểm kê theo phòng lab hoặc danh mục. Hệ thống chụp số lượng hiện tại của các thiết bị trong phạm vi vào chi tiết kiểm kê.",
    pre: ["UC-12 hoàn thành."],
    flow: [
      "Mở form tạo đợt kiểm kê.",
      "Nhập tên, phạm vi phòng hoặc danh mục, thời gian.",
      "Tạo đợt ở trạng thái dang_kiem_ke và sinh chi tiết cho từng thiết bị.",
      "Ghi nhật ký."
    ],
    alt: [
      "Phạm vi không có thiết bị: báo lỗi.",
      "Đợt đang mở cùng phạm vi: cảnh báo."
    ],
    ac: [
      "Tạo đợt và sinh đủ dòng chi tiết.",
      "Số lượng hệ thống đúng tại thời điểm tạo.",
      "Đợt mới ở trạng thái dang_kiem_ke.",
      "Có nhật ký."
    ]
  },
  {
    id: "UC-41", ph: "E", name: "Ghi nhận kết quả kiểm kê", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "KiemKeDetailActivity",
    tables: "kiem_ke_chi_tiet, thiet_bi", deps: "UC-40",
    desc: "Ghi nhận kết quả kiểm kê thực tế cho từng thiết bị: số lượng thực tế, tình trạng, ghi chú. Hệ thống tính chênh lệch.",
    pre: ["UC-40 hoàn thành."],
    flow: [
      "Mở đợt kiểm kê đang thực hiện.",
      "Chọn thiết bị và nhập số lượng thực tế.",
      "Hệ thống tính chenh_lech = thực tế − hệ thống.",
      "Lưu nháp; cho phép sửa trước khi chốt."
    ],
    alt: [
      "Số lượng thực tế âm: chặn.",
      "Bỏ trống dòng: giữ trạng thái chưa kiểm."
    ],
    ac: [
      "Lưu được kết quả từng dòng.",
      "Chênh lệch tính đúng.",
      "Có thể sửa trước khi chốt.",
      "Hiển thị tiến độ đã kiểm."
    ]
  },
  {
    id: "UC-42", ph: "E", name: "Chốt đợt kiểm kê và báo cáo chênh lệch", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "KiemKeDetailActivity, KiemKeReportActivity",
    tables: "dot_kiem_ke, kiem_ke_chi_tiet, thiet_bi, lich_su_kho, nhat_ky_thao_tac", deps: "UC-41, T-04",
    desc: "Chốt đợt kiểm kê, khoá dữ liệu và hiển thị báo cáo chênh lệch. Cán bộ có thể điều chỉnh số lượng thiết bị theo chênh lệch kèm lý do.",
    pre: ["UC-41, T-04 hoàn thành."],
    flow: [
      "Mở đợt kiểm kê đã nhập đủ.",
      "Chốt đợt; chuyển trạng thái sang da_chot.",
      "Hiển thị báo cáo chênh lệch theo thiết bị.",
      "Nếu chọn điều chỉnh, cập nhật số lượng, ghi lich_su_kho và nhật ký."
    ],
    alt: [
      "Còn dòng chưa kiểm: chặn chốt hoặc xác nhận bỏ qua.",
      "Đợt đã chốt: không sửa."
    ],
    ac: [
      "Chốt được đợt khi đã kiểm đủ.",
      "Báo cáo chênh lệch chính xác.",
      "Điều chỉnh số lượng có lý do và lịch sử kho.",
      "Đợt đã chốt không sửa được."
    ]
  },

  // ───────────── F. Báo cáo & thống kê
  {
    id: "UC-50", ph: "F", name: "Thống kê thiết bị theo danh mục, phòng và trạng thái", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoCaoThietBiActivity",
    tables: "thiet_bi, danh_muc_thiet_bi, phong_lab", deps: "UC-12",
    desc: "Thống kê số lượng thiết bị theo danh mục, phòng lab và trạng thái; hiển thị bảng và biểu đồ đơn giản.",
    pre: ["UC-12 hoàn thành."],
    flow: [
      "Mở màn hình thống kê thiết bị.",
      "Chọn khoảng thời gian hoặc bộ lọc.",
      "Truy vấn số liệu tổng hợp.",
      "Hiển thị bảng, biểu đồ và số lượng khả dụng."
    ],
    alt: [
      "Không có dữ liệu: hiển thị trạng thái rỗng.",
      "Bộ lọc không hợp lệ: giữ bộ lọc trước."
    ],
    ac: [
      "Số liệu khớp với danh sách thiết bị.",
      "Lọc theo phòng, danh mục, trạng thái.",
      "Biểu đồ hiển thị đúng tỷ lệ.",
      "Có thể xuất CSV qua UC-53."
    ]
  },
  {
    id: "UC-51", ph: "F", name: "Báo cáo mượn – trả theo thời gian", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoCaoMuonTraActivity",
    tables: "phieu_muon, phieu_muon_chi_tiet, thiet_bi, users", deps: "UC-24",
    desc: "Báo cáo mượn – trả theo khoảng thời gian: số phiếu, số lượt mượn, đang mượn, quá hạn, đã trả; thống kê thiết bị được mượn nhiều.",
    pre: ["UC-24 hoàn thành."],
    flow: [
      "Mở báo cáo mượn – trả.",
      "Chọn khoảng thời gian và bộ lọc.",
      "Tổng hợp theo trạng thái và thiết bị.",
      "Hiển thị bảng và top thiết bị mượn nhiều."
    ],
    alt: [
      "Khoảng thời gian không hợp lệ: báo lỗi.",
      "Không có phiếu: hiển thị rỗng."
    ],
    ac: [
      "Số liệu khớp với danh sách phiếu.",
      "Tính đúng phiếu quá hạn.",
      "Có top thiết bị mượn nhiều.",
      "Xuất CSV được."
    ]
  },
  {
    id: "UC-52", ph: "F", name: "Báo cáo bảo trì và chi phí", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoCaoBaoTriActivity",
    tables: "phieu_bao_tri, thiet_bi", deps: "UC-33",
    desc: "Báo cáo bảo trì và chi phí theo khoảng thời gian, loại bảo trì, thiết bị; tổng hợp chi phí dự kiến và thực tế.",
    pre: ["UC-33 hoàn thành."],
    flow: [
      "Mở báo cáo bảo trì.",
      "Chọn khoảng thời gian, loại, thiết bị.",
      "Tổng hợp số phiếu và chi phí.",
      "Hiển thị bảng chi tiết."
    ],
    alt: [
      "Không có phiếu: hiển thị rỗng.",
      "Thiếu chi phí thực tế: hiển thị 0 và ghi chú."
    ],
    ac: [
      "Tổng chi phí thực tế đúng.",
      "Lọc theo loại và thiết bị.",
      "Hiển thị số phiếu theo trạng thái.",
      "Xuất CSV được."
    ]
  },
  {
    id: "UC-53", ph: "F", name: "Xuất báo cáo CSV và chia sẻ", actor: "Quản trị, Cán bộ",
    loai: "MỚI", dot: 3, screen: "BaoCaoThietBiActivity, BaoCaoMuonTraActivity, BaoCaoBaoTriActivity",
    tables: "nhat_ky_thao_tac", deps: "UC-50, UC-51, UC-52, T-07",
    desc: "Xuất báo cáo đang xem ra CSV UTF-8 và chia sẻ qua ứng dụng khác. Chỉ người có quyền báo cáo mới dùng được.",
    pre: ["UC-50, UC-51, UC-52, T-07 hoàn thành."],
    flow: [
      "Từ màn hình báo cáo, chọn xuất CSV.",
      "Sinh file theo bộ lọc hiện tại.",
      "Mở hộp thoại chia sẻ hoặc lưu file.",
      "Ghi nhật ký xuất báo cáo."
    ],
    alt: [
      "Không có dữ liệu: chặn xuất và báo lỗi.",
      "Người dùng huỷ chia sẻ: file vẫn được lưu tạm."
    ],
    ac: [
      "File CSV đúng dữ liệu và bộ lọc.",
      "Tiếng Việt hiển thị đúng trong Excel.",
      "Chia sẻ được qua FileProvider.",
      "Có nhật ký xuất báo cáo."
    ]
  }
];

module.exports = { PHAN_HE, UC };
