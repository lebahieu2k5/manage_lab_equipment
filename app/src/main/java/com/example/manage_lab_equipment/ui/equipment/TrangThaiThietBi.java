package com.example.manage_lab_equipment.ui.equipment;

import android.content.Context;

import com.example.manage_lab_equipment.R;

public final class TrangThaiThietBi {
    public static final String[] CAC_GIA_TRI = {"san_sang", "dang_muon", "dang_bao_tri", "hong", "thanh_ly"};

    private TrangThaiThietBi() {
    }

    public static String ten(Context context, String trangThai) {
        return switch (trangThai) {
            case "san_sang" -> context.getString(R.string.san_sang);
            case "dang_muon" -> context.getString(R.string.dang_muon);
            case "dang_bao_tri" -> context.getString(R.string.dang_bao_tri);
            case "hong" -> context.getString(R.string.hong);
            case "thanh_ly" -> context.getString(R.string.thanh_ly);
            default -> trangThai;
        };
    }
}
