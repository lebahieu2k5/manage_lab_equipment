package com.example.manage_lab_equipment.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.ThietBiDao;
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.util.ThoiGian;

import org.json.JSONObject;

public final class ThietBiService {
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
            String thoiGian = ThoiGian.hienTai();
            ContentValues values = new ContentValues();
            values.put("ma_thiet_bi", ma);
            values.put("ten", ten);
            values.put("danh_muc_id", danhMucId);
            values.put("phong_id", phongId);
            values.put("don_vi", donVi);
            values.put("so_luong_tong", soLuong);
            values.put("so_luong_kha_dung", soLuong);
            values.put("hang_san_xuat", hang);
            values.put("model", model);
            values.put("ngay_mua", ngayMua);
            values.put("gia_mua", giaMua);
            values.put("han_bao_hanh", baoHanh);
            values.put("trang_thai", trangThai);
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
