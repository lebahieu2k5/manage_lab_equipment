package com.example.manage_lab_equipment.service;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.TaiKhoanDao;
import com.example.manage_lab_equipment.util.ThoiGian;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class AuthService {
    private static final String USER_ID = "user_id";
    private final SharedPreferences phien;
    private final TaiKhoanDao dao;

    public record TaiKhoan(long id, String vaiTro, boolean doiMatKhau) {
        public boolean coQuyenGhi() {
            return !doiMatKhau && ("quantri".equals(vaiTro) || "canbo".equals(vaiTro));
        }
    }

    public AuthService(Context context) {
        phien = context.getSharedPreferences("phien_dang_nhap", Context.MODE_PRIVATE);
        dao = new TaiKhoanDao(DatabaseHelper.getInstance(context));
    }

    public TaiKhoan phienHienTai() {
        long id = phien.getLong(USER_ID, -1);
        if (id < 0) {
            return null;
        }
        TaiKhoanDao.BanGhi banGhi = dao.theoId(id);
        if (banGhi == null) {
            dangXuat();
            return null;
        }
        return new TaiKhoan(banGhi.id(), banGhi.vaiTro(), banGhi.doiMatKhau());
    }

    public boolean dangNhap(String ten, String matKhau) {
        TaiKhoanDao.BanGhi banGhi = dao.theoTen(ten);
        if (banGhi == null || !khopMatKhau(banGhi, matKhau)) {
            return false;
        }
        phien.edit().putLong(USER_ID, banGhi.id()).apply();
        return true;
    }

    public boolean doiMatKhauLanDau(String matKhauMoi) {
        long id = phien.getLong(USER_ID, -1);
        TaiKhoanDao.BanGhi banGhi = dao.theoId(id);
        if (banGhi == null || !banGhi.doiMatKhau() || khopMatKhau(banGhi, matKhauMoi)) {
            return false;
        }
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return dao.doiMatKhau(id, banGhi.hash(), sangHex(bam(matKhauMoi, salt)),
                sangHex(salt), ThoiGian.hienTai());
    }

    public void dangXuat() {
        phien.edit().remove(USER_ID).apply();
    }

    private boolean khopMatKhau(TaiKhoanDao.BanGhi banGhi, String matKhau) {
        return MessageDigest.isEqual(tuHex(banGhi.hash()), bam(matKhau, tuHex(banGhi.salt())));
    }

    private byte[] bam(String matKhau, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(matKhau.toCharArray(), salt, 120_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Không thể xử lý mật khẩu", e);
        } finally {
            spec.clearPassword();
        }
    }

    private byte[] tuHex(String hex) {
        byte[] bytes = new byte[hex.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) Integer.parseInt(hex.substring(i * 2, i * 2 + 2), 16);
        }
        return bytes;
    }

    private String sangHex(byte[] bytes) {
        StringBuilder hex = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) {
            hex.append(Character.forDigit((value & 0xff) >>> 4, 16));
            hex.append(Character.forDigit(value & 0xf, 16));
        }
        return hex.toString();
    }
}
