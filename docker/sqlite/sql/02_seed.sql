-- Dữ liệu mẫu cho QLCSVC Lab.
-- Mật khẩu seed dùng PBKDF2-HMAC-SHA256, 120.000 vòng lặp,
-- salt 16 byte và hash 32 byte, lưu dạng hex (xem README.md).
-- Có thể đăng nhập bằng các tài khoản demo sau:
--   admin / Admin@123
--   canbo01 / Canbo@123
--   giangvien01 / Giangvien@123

PRAGMA foreign_keys = ON;

BEGIN;

INSERT OR IGNORE INTO users
    (username, password_hash, password_salt, ho_ten, email, sdt, vai_tro,
     dang_hoat_dong, bat_buoc_doi_mk, lan_dang_nhap_cuoi, created_at, updated_at, deleted_at)
VALUES
    ('admin',
     'c7d521ad5d9252b47da7b0022945b31e79a92e04c94e7907230fa25bbc68e417',
     '66b52f4059b8ea1df64b67602378441f',
     'Quản trị hệ thống', 'admin@lab.local', NULL, 'quantri',
     1, 1, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('canbo01',
     '24757d9553b101241729d1dab08b87fe1ad6917aa90b342605ab678c9f77a376',
     'bd83c15881261a38747646e5b5b22e31',
     'Cán bộ phòng Lab', 'canbo01@lab.local', NULL, 'canbo',
     1, 0, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('giangvien01',
     '1ba35d88b73813bdea567aead294def2307ccdd296b678e35aa98f54d29e9b5a',
     '1a369ac215c97f795f37bca859b45bea',
     'Giảng viên mẫu', 'giangvien01@lab.local', NULL, 'giangvien',
     1, 0, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL);

INSERT OR IGNORE INTO danh_muc_thiet_bi
    (ma_danh_muc, ten, mo_ta, created_at, updated_at, deleted_at)
VALUES
    ('MT', 'Máy tính', 'Máy tính để bàn, laptop và thiết bị ngoại vi', datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('NET', 'Thiết bị mạng', 'Switch, router, access point, cáp mạng', datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DT', 'Thiết bị điện tử', 'Bo mạch, máy hiện sóng, thiết bị thí nghiệm điện tử', datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DO', 'Dụng cụ đo', 'Đồng hồ vạn năng, máy đo LCR, thiết bị đo chính xác', datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('AT', 'Thiết bị an toàn', 'Sơ cứu, bình chữa cháy, thiết bị bảo hộ', datetime('now','localtime'), datetime('now','localtime'), NULL);

INSERT OR IGNORE INTO phong_lab
    (ma_phong, ten_phong, toa_nha, tang, suc_chua, ghi_chu, dang_su_dung, created_at, updated_at, deleted_at)
VALUES
    ('LAB-A101', 'Phòng Lab A101', 'Nhà A', 1, 30, 'Phòng máy tính và thiết bị mạng', 1, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('LAB-A102', 'Phòng Lab A102', 'Nhà A', 1, 25, 'Phòng máy tính và dụng cụ đo', 1, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('LAB-B201', 'Phòng Lab B201', 'Nhà B', 2, 40, 'Phòng điện tử và thí nghiệm', 1, datetime('now','localtime'), datetime('now','localtime'), NULL);

INSERT OR IGNORE INTO cau_hinh
    (khoa, gia_tri, mo_ta, created_at, updated_at)
VALUES
    ('so_ngay_nhac_tra_truoc', '2', 'Nhắc trước hạn trả bao nhiêu ngày', datetime('now','localtime'), datetime('now','localtime')),
    ('chu_ky_bao_tri_mac_dinh', '6', 'Chu kỳ bảo trì mặc định (tháng)', datetime('now','localtime'), datetime('now','localtime')),
    ('ten_don_vi', 'Phòng thí nghiệm', 'Tên đơn vị hiển thị trên báo cáo', datetime('now','localtime'), datetime('now','localtime')),
    ('cho_phep_tra_thieu', '0', '1 là cho phép ghi nhận trả thiếu', datetime('now','localtime'), datetime('now','localtime'));

INSERT OR IGNORE INTO thiet_bi
    (ma_thiet_bi, ten, danh_muc_id, phong_id, don_vi, so_luong_tong, so_luong_kha_dung,
     hang_san_xuat, model, so_serial, ngay_mua, gia_mua, han_bao_hanh, trang_thai,
     muc_do_hong, chu_ky_bao_tri_thang, lan_bao_tri_cuoi, ghi_chu, created_at, updated_at, deleted_at)
VALUES
    ('MT-001', 'Máy tính để bàn Dell OptiPlex',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'MT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A101'),
     'Cái', 10, 10, 'Dell', 'OptiPlex 7010', 'SN-MT-001', '2024-01-15', 12000000, '2027-01-15',
     'san_sang', NULL, 6, '2024-07-15', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('MT-002', 'Laptop HP ProBook',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'MT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A102'),
     'Cái', 5, 5, 'HP', 'ProBook 450', 'SN-MT-002', '2024-03-10', 18000000, '2027-03-10',
     'san_sang', NULL, NULL, NULL, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('NET-001', 'Switch Cisco 24 port',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'NET'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A101'),
     'Cái', 2, 2, 'Cisco', 'Catalyst 2960', 'SN-NET-001', '2023-11-20', 8000000, '2026-11-20',
     'san_sang', NULL, 12, '2024-11-20', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('NET-002', 'Router MikroTik',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'NET'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A101'),
     'Cái', 3, 3, 'MikroTik', 'RB4011', 'SN-NET-002', '2023-12-05', 5000000, '2026-12-05',
     'san_sang', NULL, 12, '2024-12-05', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DT-001', 'Máy hiện sóng',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'DT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-B201'),
     'Cái', 2, 2, 'Rigol', 'DS1054Z', 'SN-DT-001', '2022-09-01', 15000000, '2025-09-01',
     'san_sang', NULL, 12, '2023-09-01', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DT-002', 'Bo mạch Arduino Uno',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'DT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-B201'),
     'Bộ', 20, 20, 'Arduino', 'Uno R3', NULL, '2024-02-01', 500000, NULL,
     'san_sang', NULL, NULL, NULL, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DO-001', 'Đồng hồ vạn năng',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'DO'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-B201'),
     'Cái', 8, 8, 'Fluke', '17B+', 'SN-DO-001', '2023-05-10', 3000000, '2026-05-10',
     'san_sang', NULL, 6, '2024-05-10', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('DO-002', 'Máy đo LCR',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'DO'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A102'),
     'Cái', 1, 1, 'Keysight', 'E4980A', 'SN-DO-002', '2021-08-15', 50000000, '2024-08-15',
     'hong', 'nang', 6, '2023-08-15', 'Màn hình hiển thị chập chờn, cần sửa', datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('AT-001', 'Bộ sơ cứu',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'AT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A101'),
     'Bộ', 4, 4, NULL, NULL, NULL, '2024-01-01', 800000, NULL,
     'san_sang', NULL, NULL, NULL, NULL, datetime('now','localtime'), datetime('now','localtime'), NULL),
    ('AT-002', 'Bình chữa cháy CO2',
     (SELECT id FROM danh_muc_thiet_bi WHERE ma_danh_muc = 'AT'),
     (SELECT id FROM phong_lab WHERE ma_phong = 'LAB-A101'),
     'Bình', 6, 6, NULL, NULL, NULL, '2023-10-01', 1200000, '2028-10-01',
     'san_sang', NULL, 12, '2024-10-01', NULL, datetime('now','localtime'), datetime('now','localtime'), NULL);

-- Không seed phiếu mượn, phiếu bảo trì hay đợt kiểm kê.
-- Dùng app hoặc thêm dữ liệu thử khi cần kiểm thử các luồng nghiệp vụ.

COMMIT;
