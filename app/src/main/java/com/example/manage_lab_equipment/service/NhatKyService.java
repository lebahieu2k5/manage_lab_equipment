package com.example.manage_lab_equipment.service;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

final class NhatKyService {
    private NhatKyService() {
    }

    static void ghi(SQLiteDatabase db, long userId, String hanhDong, long id,
                    String truoc, String sau, String thoiGian) {
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("hanh_dong", hanhDong);
        values.put("loai_doi_tuong", "thiet_bi");
        values.put("ma_doi_tuong", Long.toString(id));
        values.put("du_lieu_truoc", truoc);
        values.put("du_lieu_sau", sau);
        values.put("thoi_gian", thoiGian);
        values.put("created_at", thoiGian);
        values.put("updated_at", thoiGian);
        try {
            db.insertOrThrow("nhat_ky_thao_tac", null, values);
        } catch (SQLiteException e) {
            Log.e("NhatKyService", "Không thể ghi nhật ký cho " + hanhDong, e);
        }
    }
}
