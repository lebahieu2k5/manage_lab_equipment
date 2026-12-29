package com.example.manage_lab_equipment.data.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;

import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.model.LuaChon;
import com.example.manage_lab_equipment.data.model.ThietBi;

import java.util.ArrayList;
import java.util.List;

public final class ThietBiDao {
    private static final String SELECT = """
            SELECT tb.id, tb.ma_thiet_bi, tb.ten, dm.id, dm.ten, pl.id, pl.ten_phong, tb.don_vi,
                   tb.so_luong_tong, tb.so_luong_kha_dung, tb.trang_thai, tb.hang_san_xuat,
                   tb.model, tb.ngay_mua, tb.gia_mua, tb.han_bao_hanh
            FROM thiet_bi tb
            JOIN danh_muc_thiet_bi dm ON dm.id = tb.danh_muc_id
            JOIN phong_lab pl ON pl.id = tb.phong_id
            WHERE tb.deleted_at IS NULL
            """;

    private final DatabaseHelper helper;

    public ThietBiDao(DatabaseHelper helper) {
        this.helper = helper;
    }

    public List<ThietBi> danhSach() {
        List<ThietBi> ketQua = new ArrayList<>();
        try (Cursor cursor = helper.getReadableDatabase().rawQuery(SELECT + " ORDER BY tb.ma_thiet_bi", null)) {
            while (cursor.moveToNext()) {
                ketQua.add(docThietBi(cursor));
            }
        }
        return ketQua;
    }

    public ThietBi timTheoId(long id) {
        try (Cursor cursor = helper.getReadableDatabase().rawQuery(
                SELECT + " AND tb.id = ?", new String[]{Long.toString(id)})) {
            return cursor.moveToFirst() ? docThietBi(cursor) : null;
        }
    }

    private ThietBi docThietBi(Cursor cursor) {
        return new ThietBi(cursor.getLong(0), cursor.getString(1), cursor.getString(2),
                cursor.getLong(3), cursor.getString(4), cursor.getLong(5), cursor.getString(6),
                cursor.getString(7), cursor.getInt(8), cursor.getInt(9), cursor.getString(10),
                cursor.getString(11), cursor.getString(12), cursor.getString(13),
                cursor.isNull(14) ? null : cursor.getLong(14), cursor.getString(15));
    }

    public List<LuaChon> danhMuc() {
        return docLuaChon("""
                SELECT id, ma_danh_muc || ' · ' || ten FROM danh_muc_thiet_bi
                WHERE deleted_at IS NULL ORDER BY ten
                """);
    }

    public List<LuaChon> phongLab(boolean chiPhongDangDung) {
        return docLuaChon("""
                SELECT id, ten_phong FROM phong_lab WHERE deleted_at IS NULL
                """ + (chiPhongDangDung ? " AND dang_su_dung = 1" : "") + " ORDER BY ten_phong");
    }

    private List<LuaChon> docLuaChon(String sql) {
        List<LuaChon> ketQua = new ArrayList<>();
        try (Cursor cursor = helper.getReadableDatabase().rawQuery(sql, null)) {
            while (cursor.moveToNext()) {
                ketQua.add(new LuaChon(cursor.getLong(0), cursor.getString(1)));
            }
        }
        return ketQua;
    }

    public long them(SQLiteDatabase db, ContentValues values) {
        return db.insertOrThrow("thiet_bi", null, values);
    }

    public boolean trungMa(SQLiteDatabase db, String ma) {
        return DatabaseUtils.longForQuery(db, """
                SELECT EXISTS(SELECT 1 FROM thiet_bi WHERE ma_thiet_bi = ?)
                """, new String[]{ma}) != 0;
    }

    public boolean danhMucConDung(SQLiteDatabase db, long id) {
        return DatabaseUtils.longForQuery(db, """
                SELECT EXISTS(SELECT 1 FROM danh_muc_thiet_bi WHERE id = ? AND deleted_at IS NULL)
                """, new String[]{Long.toString(id)}) != 0;
    }

    public boolean phongConDung(SQLiteDatabase db, long id) {
        return DatabaseUtils.longForQuery(db, """
                SELECT EXISTS(SELECT 1 FROM phong_lab WHERE id = ? AND deleted_at IS NULL AND dang_su_dung = 1)
                """, new String[]{Long.toString(id)}) != 0;
    }

    public boolean capNhat(SQLiteDatabase db, long id, ContentValues values) {
        return db.update("thiet_bi", values, "id = ? AND deleted_at IS NULL",
                new String[]{Long.toString(id)}) == 1;
    }

    public long soLuongDangMuon(SQLiteDatabase db, long id) {
        return DatabaseUtils.longForQuery(db, """
                SELECT COALESCE(SUM(ct.so_luong), 0) FROM phieu_muon_chi_tiet ct
                JOIN phieu_muon pm ON pm.id = ct.phieu_muon_id
                WHERE ct.thiet_bi_id = ? AND pm.deleted_at IS NULL AND pm.trang_thai = 'dang_muon'
                """, new String[]{Long.toString(id)});
    }

    public boolean xoaMem(SQLiteDatabase db, long id, String thoiGian) {
        ContentValues values = new ContentValues();
        values.put("deleted_at", thoiGian);
        values.put("updated_at", thoiGian);
        String dieuKien = """
                id = ? AND deleted_at IS NULL
                AND trang_thai NOT IN ('dang_muon', 'dang_bao_tri')
                AND so_luong_kha_dung = so_luong_tong
                AND NOT EXISTS (
                    SELECT 1 FROM phieu_muon_chi_tiet ct
                    JOIN phieu_muon pm ON pm.id = ct.phieu_muon_id
                    WHERE ct.thiet_bi_id = thiet_bi.id AND pm.deleted_at IS NULL
                    AND pm.trang_thai = 'dang_muon'
                )
                AND NOT EXISTS (
                    SELECT 1 FROM phieu_bao_tri bt
                    WHERE bt.thiet_bi_id = thiet_bi.id AND bt.deleted_at IS NULL
                    AND bt.trang_thai IN ('tiep_nhan', 'dang_sua')
                )
                """;
        return db.update("thiet_bi", values, dieuKien, new String[]{Long.toString(id)}) == 1;
    }
}
