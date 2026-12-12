package com.example.manage_lab_equipment.data;

import android.content.Context;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class DatabaseHelper extends SQLiteOpenHelper {
    private static DatabaseHelper instance;
    private final AssetManager assets;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, "qlcsvc_lab.db", null, 1);
        assets = context.getAssets();
        setWriteAheadLoggingEnabled(true);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        runScript(db, "01_schema.sql");
        runScript(db, "02_seed.sql");
    }

    private void runScript(SQLiteDatabase db, String file) {
        // Các tệp SQL hiện tại kết thúc mỗi câu lệnh bằng dấu chấm phẩy cuối dòng.
        // SQLiteOpenHelper đã quản lý transaction và phiên bản CSDL.
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                assets.open(file), StandardCharsets.UTF_8))) {
            StringBuilder statement = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                if (line.startsWith("PRAGMA ") || line.equals("BEGIN;") || line.equals("COMMIT;")) {
                    continue;
                }
                statement.append(line).append('\n');
                if (line.endsWith(";")) {
                    db.execSQL(statement.toString());
                    statement.setLength(0);
                }
            }
            if (statement.length() != 0) {
                throw new IllegalStateException("Câu SQL chưa kết thúc trong " + file);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Không đọc được " + file, e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        throw new IllegalStateException("Chưa có bước nâng cấp từ " + oldVersion + " lên " + newVersion);
    }
}
