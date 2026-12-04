-- Schema SQLite cho QLCSVC Lab.
-- Chạy tự động bởi ../create_db.sh. Có thể chạy tay:
--   sqlite3 data/qlcsvc_lab.db < sql/01_schema.sql

PRAGMA foreign_keys = ON;
PRAGMA journal_mode = WAL;
PRAGMA user_version = 1;

BEGIN;

CREATE TABLE IF NOT EXISTS users (
    id                  INTEGER PRIMARY KEY AUTOINCREMENT,
    username            TEXT NOT NULL UNIQUE,
    password_hash       TEXT NOT NULL,
    password_salt       TEXT NOT NULL,
    ho_ten              TEXT NOT NULL,
    email               TEXT,
    sdt                 TEXT,
    vai_tro             TEXT NOT NULL CHECK (vai_tro IN ('quantri', 'canbo', 'giangvien')),
    dang_hoat_dong      INTEGER NOT NULL DEFAULT 1 CHECK (dang_hoat_dong IN (0, 1)),
    bat_buoc_doi_mk     INTEGER NOT NULL DEFAULT 0 CHECK (bat_buoc_doi_mk IN (0, 1)),
    lan_dang_nhap_cuoi  TEXT,
    created_at          TEXT NOT NULL,
    updated_at          TEXT NOT NULL,
    deleted_at          TEXT
);

CREATE TABLE IF NOT EXISTS danh_muc_thiet_bi (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_danh_muc     TEXT NOT NULL UNIQUE,
    ten             TEXT NOT NULL,
    mo_ta           TEXT,
    created_at      TEXT NOT NULL,
    updated_at      TEXT NOT NULL,
    deleted_at      TEXT
);

CREATE TABLE IF NOT EXISTS phong_lab (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_phong        TEXT NOT NULL UNIQUE,
    ten_phong       TEXT NOT NULL,
    toa_nha         TEXT,
    tang            INTEGER,
    suc_chua        INTEGER,
    ghi_chu         TEXT,
    dang_su_dung    INTEGER NOT NULL DEFAULT 1 CHECK (dang_su_dung IN (0, 1)),
    created_at      TEXT NOT NULL,
    updated_at      TEXT NOT NULL,
    deleted_at      TEXT
);

CREATE TABLE IF NOT EXISTS cau_hinh (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    khoa        TEXT NOT NULL UNIQUE,
    gia_tri     TEXT,
    mo_ta       TEXT,
    created_at  TEXT NOT NULL,
    updated_at  TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS thiet_bi (
    id                      INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_thiet_bi             TEXT NOT NULL UNIQUE,
    ten                     TEXT NOT NULL,
    danh_muc_id             INTEGER NOT NULL REFERENCES danh_muc_thiet_bi (id) ON DELETE RESTRICT,
    phong_id                INTEGER NOT NULL REFERENCES phong_lab (id) ON DELETE RESTRICT,
    don_vi                  TEXT,
    so_luong_tong           INTEGER NOT NULL DEFAULT 0 CHECK (so_luong_tong >= 0),
    so_luong_kha_dung       INTEGER NOT NULL DEFAULT 0 CHECK (so_luong_kha_dung >= 0),
    hang_san_xuat           TEXT,
    model                   TEXT,
    so_serial               TEXT,
    ngay_mua                TEXT,
    gia_mua                 INTEGER CHECK (gia_mua IS NULL OR gia_mua >= 0),
    han_bao_hanh            TEXT,
    trang_thai              TEXT NOT NULL DEFAULT 'san_sang',
    muc_do_hong             TEXT,
    chu_ky_bao_tri_thang    INTEGER CHECK (chu_ky_bao_tri_thang IS NULL OR chu_ky_bao_tri_thang >= 0),
    lan_bao_tri_cuoi        TEXT,
    ghi_chu                 TEXT,
    created_at              TEXT NOT NULL,
    updated_at              TEXT NOT NULL,
    deleted_at              TEXT,
    CHECK (so_luong_kha_dung <= so_luong_tong)
);

CREATE TABLE IF NOT EXISTS lich_su_kho (
    id                  INTEGER PRIMARY KEY AUTOINCREMENT,
    thiet_bi_id         INTEGER NOT NULL REFERENCES thiet_bi (id) ON DELETE RESTRICT,
    loai                TEXT NOT NULL,
    so_luong_thay_doi   INTEGER NOT NULL,
    so_luong_truoc      INTEGER NOT NULL,
    so_luong_sau        INTEGER NOT NULL,
    ly_do               TEXT NOT NULL,
    nguoi_thuc_hien_id  INTEGER REFERENCES users (id) ON DELETE RESTRICT,
    created_at          TEXT NOT NULL,
    updated_at          TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS phieu_muon (
    id                      INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_phieu                TEXT NOT NULL UNIQUE,
    nguoi_muon_id           INTEGER NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    nguoi_duyet_id          INTEGER REFERENCES users (id) ON DELETE RESTRICT,
    nguoi_giao_id           INTEGER REFERENCES users (id) ON DELETE RESTRICT,
    thoi_gian_muon          TEXT NOT NULL,
    thoi_gian_hen_tra       TEXT NOT NULL,
    thoi_gian_tra_thuc_te   TEXT,
    trang_thai              TEXT NOT NULL DEFAULT 'cho_duyet',
    qua_han                 INTEGER NOT NULL DEFAULT 0 CHECK (qua_han IN (0, 1)),
    ly_do_tu_choi           TEXT,
    ly_do_huy               TEXT,
    ly_do_gia_han           TEXT,
    ghi_chu                 TEXT,
    created_at              TEXT NOT NULL,
    updated_at              TEXT NOT NULL,
    deleted_at              TEXT
);

CREATE TABLE IF NOT EXISTS phieu_muon_chi_tiet (
    id                      INTEGER PRIMARY KEY AUTOINCREMENT,
    phieu_muon_id           INTEGER NOT NULL REFERENCES phieu_muon (id) ON DELETE CASCADE,
    thiet_bi_id             INTEGER NOT NULL REFERENCES thiet_bi (id) ON DELETE RESTRICT,
    so_luong                INTEGER NOT NULL CHECK (so_luong > 0),
    tinh_trang_khi_muon     TEXT,
    tinh_trang_khi_tra      TEXT,
    ghi_chu                 TEXT,
    created_at              TEXT NOT NULL,
    updated_at              TEXT NOT NULL,
    UNIQUE (phieu_muon_id, thiet_bi_id)
);

CREATE TABLE IF NOT EXISTS phieu_bao_tri (
    id                  INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_phieu            TEXT NOT NULL UNIQUE,
    thiet_bi_id         INTEGER NOT NULL REFERENCES thiet_bi (id) ON DELETE RESTRICT,
    nguoi_tao_id        INTEGER NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    loai                TEXT NOT NULL,
    mo_ta               TEXT NOT NULL,
    ngay_bat_dau        TEXT NOT NULL,
    ngay_ket_thuc       TEXT,
    chi_phi_du_kien     INTEGER CHECK (chi_phi_du_kien IS NULL OR chi_phi_du_kien >= 0),
    chi_phi_thuc_te     INTEGER CHECK (chi_phi_thuc_te IS NULL OR chi_phi_thuc_te >= 0),
    nha_cung_cap        TEXT,
    trang_thai          TEXT NOT NULL DEFAULT 'tiep_nhan',
    ghi_chu             TEXT,
    created_at          TEXT NOT NULL,
    updated_at          TEXT NOT NULL,
    deleted_at          TEXT
);

CREATE TABLE IF NOT EXISTS dot_kiem_ke (
    id                      INTEGER PRIMARY KEY AUTOINCREMENT,
    ma_dot                  TEXT NOT NULL UNIQUE,
    ten                     TEXT NOT NULL,
    pham_vi_phong_id        INTEGER REFERENCES phong_lab (id) ON DELETE RESTRICT,
    pham_vi_danh_muc_id     INTEGER REFERENCES danh_muc_thiet_bi (id) ON DELETE RESTRICT,
    ngay_bat_dau            TEXT NOT NULL,
    ngay_ket_thuc           TEXT,
    nguoi_tao_id            INTEGER NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    trang_thai              TEXT NOT NULL DEFAULT 'dang_kiem_ke',
    ghi_chu                 TEXT,
    created_at              TEXT NOT NULL,
    updated_at              TEXT NOT NULL,
    deleted_at              TEXT
);

CREATE TABLE IF NOT EXISTS kiem_ke_chi_tiet (
    id                  INTEGER PRIMARY KEY AUTOINCREMENT,
    dot_kiem_ke_id      INTEGER NOT NULL REFERENCES dot_kiem_ke (id) ON DELETE CASCADE,
    thiet_bi_id         INTEGER NOT NULL REFERENCES thiet_bi (id) ON DELETE RESTRICT,
    so_luong_he_thong   INTEGER NOT NULL CHECK (so_luong_he_thong >= 0),
    so_luong_thuc_te    INTEGER CHECK (so_luong_thuc_te IS NULL OR so_luong_thuc_te >= 0),
    chenh_lech          INTEGER,
    tinh_trang          TEXT,
    ghi_chu             TEXT,
    created_at          TEXT NOT NULL,
    updated_at          TEXT NOT NULL,
    UNIQUE (dot_kiem_ke_id, thiet_bi_id)
);

CREATE TABLE IF NOT EXISTS nhat_ky_thao_tac (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id         INTEGER REFERENCES users (id) ON DELETE RESTRICT,
    hanh_dong       TEXT NOT NULL,
    loai_doi_tuong  TEXT NOT NULL,
    ma_doi_tuong    TEXT,
    du_lieu_truoc   TEXT,
    du_lieu_sau     TEXT,
    thoi_gian       TEXT NOT NULL,
    created_at      TEXT NOT NULL,
    updated_at      TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS thong_bao (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id         INTEGER REFERENCES users (id) ON DELETE RESTRICT,
    tieu_de         TEXT NOT NULL,
    noi_dung        TEXT NOT NULL,
    loai            TEXT NOT NULL,
    da_doc          INTEGER NOT NULL DEFAULT 0 CHECK (da_doc IN (0, 1)),
    lien_ket_loai   TEXT,
    lien_ket_id     INTEGER,
    created_at      TEXT NOT NULL,
    updated_at      TEXT NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_thiet_bi_loc
    ON thiet_bi (danh_muc_id, phong_id, trang_thai);
CREATE INDEX IF NOT EXISTS idx_thiet_bi_deleted
    ON thiet_bi (deleted_at);
CREATE INDEX IF NOT EXISTS idx_lich_su_kho_thiet_bi
    ON lich_su_kho (thiet_bi_id, created_at);
CREATE INDEX IF NOT EXISTS idx_phieu_muon_trang_thai_hen
    ON phieu_muon (trang_thai, thoi_gian_hen_tra);
CREATE INDEX IF NOT EXISTS idx_phieu_muon_nguoi_muon
    ON phieu_muon (nguoi_muon_id);
CREATE INDEX IF NOT EXISTS idx_phieu_muon_chi_tiet_thiet_bi
    ON phieu_muon_chi_tiet (thiet_bi_id);
CREATE INDEX IF NOT EXISTS idx_phieu_bao_tri_trang_thai_ngay
    ON phieu_bao_tri (trang_thai, ngay_bat_dau);
CREATE INDEX IF NOT EXISTS idx_phieu_bao_tri_thiet_bi
    ON phieu_bao_tri (thiet_bi_id);
CREATE INDEX IF NOT EXISTS idx_dot_kiem_ke_trang_thai_ngay
    ON dot_kiem_ke (trang_thai, ngay_bat_dau);
CREATE INDEX IF NOT EXISTS idx_kiem_ke_chi_tiet_thiet_bi
    ON kiem_ke_chi_tiet (thiet_bi_id);
CREATE INDEX IF NOT EXISTS idx_nhat_ky_doi_tuong
    ON nhat_ky_thao_tac (loai_doi_tuong, ma_doi_tuong);
CREATE INDEX IF NOT EXISTS idx_nhat_ky_user_created
    ON nhat_ky_thao_tac (user_id, created_at);
CREATE INDEX IF NOT EXISTS idx_nhat_ky_hanh_dong_created
    ON nhat_ky_thao_tac (hanh_dong, created_at);
CREATE INDEX IF NOT EXISTS idx_thong_bao_user_da_doc
    ON thong_bao (user_id, da_doc);

COMMIT;
