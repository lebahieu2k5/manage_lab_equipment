package com.example.manage_lab_equipment.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.ThietBiDao;
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.util.ThoiGian;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class ThietBiService {
    public enum KetQuaSua { DA_LUU, KHONG_TIM_THAY, SO_LUONG_QUA_THAP }

    public static final class LoiLuaChon extends IllegalArgumentException {
        public enum LyDo { TRUNG_MA, DANH_MUC_KHONG_CON_DUNG, PHONG_KHONG_CON_DUNG }

        private final LyDo lyDo;

        private LoiLuaChon(LyDo lyDo) {
            super(lyDo.name());
            this.lyDo = lyDo;
        }

        public LyDo lyDo() {
            return lyDo;
        }
    }

    private final DatabaseHelper helper;
    private final AuthService auth;
    private final ThietBiDao dao;

    public ThietBiService(Context context) {
        helper = DatabaseHelper.getInstance(context);
        auth = new AuthService(context);
        dao = new ThietBiDao(helper);
    }

    public void them(String ma, String ten, long danhMucId, long phongId, String donVi, int soLuong,
                     String hang, String model, String ngayMua, Long giaMua, String baoHanh,
                     String trangThai) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            long nguoiDungId = kiemTraQuyen();
            kiemTraLuaChon(db, null, ma, danhMucId, phongId);
            String thoiGian = ThoiGian.hienTai();
            ContentValues values = duLieu(ma, ten, danhMucId, phongId, donVi, soLuong,
                    hang, model, ngayMua, giaMua, baoHanh, trangThai);
            values.put("so_luong_kha_dung", soLuong);
            values.put("created_at", thoiGian);
            values.put("updated_at", thoiGian);
            long id = dao.them(db, values);
            NhatKyService.ghi(db, nguoiDungId, "thiet_bi.them", id, null,
                    "{\"ma_thiet_bi\":" + JSONObject.quote(ma) + "}", thoiGian);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public KetQuaSua sua(long id, String ma, String ten, long danhMucId, long phongId, String donVi,
                         int soLuong, String hang, String model, String ngayMua, Long giaMua,
                         String baoHanh, String trangThai) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            long nguoiDungId = kiemTraQuyen();
            ThietBi thietBi = dao.timTheoId(id);
            if (thietBi == null) {
                return KetQuaSua.KHONG_TIM_THAY;
            }
            kiemTraLuaChon(db, thietBi, ma, danhMucId, phongId);
            int soLuongKhaDung = thietBi.soLuongKhaDung();
            if (soLuong != thietBi.soLuongTong()) {
                long soLuongKhongKhaDung = Math.max(thietBi.soLuongTong() - soLuongKhaDung,
                        dao.soLuongDangMuon(db, id));
                if (soLuong < soLuongKhongKhaDung) {
                    return KetQuaSua.SO_LUONG_QUA_THAP;
                }
                soLuongKhaDung = (int) (soLuong - soLuongKhongKhaDung);
            }

            ContentValues cu = duLieu(thietBi.ma(), thietBi.ten(), thietBi.danhMucId(), thietBi.phongId(),
                    thietBi.donVi(), thietBi.soLuongTong(), thietBi.hang(), thietBi.model(),
                    thietBi.ngayMua(), thietBi.giaMua(), thietBi.baoHanh(), thietBi.trangThai());
            cu.put("so_luong_kha_dung", thietBi.soLuongKhaDung());
            ContentValues moi = duLieu(ma, ten, danhMucId, phongId, donVi, soLuong,
                    hang, model, ngayMua, giaMua, baoHanh, trangThai);
            moi.put("so_luong_kha_dung", soLuongKhaDung);

            Map<String, Object> truoc = new HashMap<>();
            Map<String, Object> sau = new HashMap<>();
            for (Map.Entry<String, Object> truong : cu.valueSet()) {
                String cot = truong.getKey();
                Object giaTriCu = truong.getValue();
                Object giaTriMoi = moi.get(cot);
                if (Objects.equals(giaTriCu, giaTriMoi) || (giaTriCu == null && "".equals(giaTriMoi))) {
                    moi.remove(cot);
                } else {
                    truoc.put(cot, giaTriCu == null ? JSONObject.NULL : giaTriCu);
                    sau.put(cot, giaTriMoi == null ? JSONObject.NULL : giaTriMoi);
                }
            }
            if (moi.size() > 0) {
                String thoiGian = ThoiGian.hienTai();
                moi.put("updated_at", thoiGian);
                if (!dao.capNhat(db, id, moi)) {
                    return KetQuaSua.KHONG_TIM_THAY;
                }
                NhatKyService.ghi(db, nguoiDungId, "thiet_bi.sua", id,
                        new JSONObject(truoc).toString(), new JSONObject(sau).toString(), thoiGian);
            }
            db.setTransactionSuccessful();
            return KetQuaSua.DA_LUU;
        } finally {
            db.endTransaction();
        }
    }

    private void kiemTraLuaChon(SQLiteDatabase db, ThietBi hienTai, String ma, long danhMucId, long phongId) {
        if ((hienTai == null || !hienTai.ma().equals(ma)) && dao.trungMa(db, ma)) {
            throw new LoiLuaChon(LoiLuaChon.LyDo.TRUNG_MA);
        }
        if ((hienTai == null || hienTai.danhMucId() != danhMucId) && !dao.danhMucConDung(db, danhMucId)) {
            throw new LoiLuaChon(LoiLuaChon.LyDo.DANH_MUC_KHONG_CON_DUNG);
        }
        if ((hienTai == null || hienTai.phongId() != phongId) && !dao.phongConDung(db, phongId)) {
            throw new LoiLuaChon(LoiLuaChon.LyDo.PHONG_KHONG_CON_DUNG);
        }
    }

    private ContentValues duLieu(String ma, String ten, long danhMucId, long phongId, String donVi,
                                int soLuong, String hang, String model, String ngayMua, Long giaMua,
                                String baoHanh, String trangThai) {
        ContentValues values = new ContentValues();
        values.put("ma_thiet_bi", ma);
        values.put("ten", ten);
        values.put("danh_muc_id", danhMucId);
        values.put("phong_id", phongId);
        values.put("don_vi", donVi);
        values.put("so_luong_tong", soLuong);
        values.put("hang_san_xuat", hang);
        values.put("model", model);
        values.put("ngay_mua", ngayMua);
        values.put("gia_mua", giaMua);
        values.put("han_bao_hanh", baoHanh);
        values.put("trang_thai", trangThai);
        return values;
    }

    public boolean xoa(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            long nguoiDungId = kiemTraQuyen();
            ThietBi thietBi = dao.timTheoId(id);
            String thoiGian = ThoiGian.hienTai();
            if (thietBi == null || !dao.xoaMem(db, id, thoiGian)) {
                return false;
            }
            NhatKyService.ghi(db, nguoiDungId, "thiet_bi.xoa", id,
                    "{\"deleted_at\":null}", "{\"deleted_at\":" + JSONObject.quote(thoiGian) + "}", thoiGian);
            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    private long kiemTraQuyen() {
        AuthService.TaiKhoan taiKhoan = auth.phienHienTai();
        if (taiKhoan == null || !taiKhoan.coQuyenGhi()) {
            throw new SecurityException("Không có quyền ghi thiết bị");
        }
        return taiKhoan.id();
    }
}
