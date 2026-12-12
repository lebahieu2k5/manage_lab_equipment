package com.example.manage_lab_equipment.data.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.manage_lab_equipment.data.DatabaseHelper;

public final class TaiKhoanDao {
    public record BanGhi(long id, String vaiTro, boolean doiMatKhau, String hash, String salt) {
    }

    private final DatabaseHelper helper;

    public TaiKhoanDao(DatabaseHelper helper) {
        this.helper = helper;
    }

    public BanGhi theoTen(String ten) {
        return tim("username = ?", ten);
    }

    public BanGhi theoId(long id) {
        return tim("id = ?", Long.toString(id));
    }

    private BanGhi tim(String dieuKien, String thamSo) {
        String[] cot = {"id", "vai_tro", "bat_buoc_doi_mk", "password_hash", "password_salt"};
        try (Cursor cursor = helper.getReadableDatabase().query(
                "users", cot, dieuKien + " AND dang_hoat_dong = 1 AND deleted_at IS NULL",
                new String[]{thamSo}, null, null, null)) {
            if (!cursor.moveToFirst()) {
                return null;
            }
            return new BanGhi(cursor.getLong(0), cursor.getString(1), cursor.getInt(2) != 0,
                    cursor.getString(3), cursor.getString(4));
        }
    }

    public boolean doiMatKhau(long id, String hashCu, String hash, String salt, String thoiGian) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("password_hash", hash);
        values.put("password_salt", salt);
        values.put("bat_buoc_doi_mk", 0);
        values.put("updated_at", thoiGian);
        return db.update("users", values,
                "id = ? AND password_hash = ? AND dang_hoat_dong = 1 AND deleted_at IS NULL",
                new String[]{Long.toString(id), hashCu}) == 1;
    }
}
