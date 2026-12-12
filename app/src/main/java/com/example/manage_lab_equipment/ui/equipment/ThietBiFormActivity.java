package com.example.manage_lab_equipment.ui.equipment;

import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.manage_lab_equipment.R;
import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.ThietBiDao;
import com.example.manage_lab_equipment.data.model.LuaChon;
import com.example.manage_lab_equipment.databinding.ActivityThietBiFormBinding;
import com.example.manage_lab_equipment.service.AuthService;
import com.example.manage_lab_equipment.service.ThietBiService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ThietBiFormActivity extends AppCompatActivity {
    private static final String[] TRANG_THAI_BAN_DAU = {"san_sang", "hong", "thanh_ly"};
    private ActivityThietBiFormBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!coQuyenGhi()) {
            finish();
            return;
        }

        binding = ActivityThietBiFormBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ThietBiDao dao = new ThietBiDao(DatabaseHelper.getInstance(this));
        ganLuaChon(binding.danhMuc, dao.danhMuc());
        ganLuaChon(binding.phong, dao.phongLab(true));

        List<String> trangThai = new ArrayList<>();
        for (String ma : TRANG_THAI_BAN_DAU) {
            trangThai.add(TrangThaiThietBi.ten(this, ma));
        }
        ganLuaChon(binding.trangThai, trangThai);
        binding.quayLai.setOnClickListener(v -> finish());
        binding.luu.setOnClickListener(v -> luu());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (binding != null && !coQuyenGhi()) {
            finish();
        }
    }

    private boolean coQuyenGhi() {
        AuthService.TaiKhoan taiKhoan = new AuthService(this).phienHienTai();
        return taiKhoan != null && taiKhoan.coQuyenGhi();
    }

    private <T> void ganLuaChon(Spinner spinner, List<T> luaChon) {
        ArrayAdapter<T> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, luaChon);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void luu() {
        String ma = giaTri(binding.ma);
        String ten = giaTri(binding.ten);
        if (ma.isEmpty()) {
            binding.ma.setError(getString(R.string.bat_buoc));
            return;
        }
        if (ten.isEmpty()) {
            binding.ten.setError(getString(R.string.bat_buoc));
            return;
        }
        int soLuong;
        try {
            soLuong = Integer.parseInt(giaTri(binding.soLuong));
            if (soLuong < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            binding.soLuong.setError(getString(R.string.so_nguyen_khong_am));
            return;
        }

        Long giaMua = null;
        String gia = giaTri(binding.giaMua);
        if (!gia.isEmpty()) {
            try {
                giaMua = Long.parseLong(gia);
                if (giaMua < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                binding.giaMua.setError(getString(R.string.so_nguyen_khong_am));
                return;
            }
        }

        String ngayMua = giaTri(binding.ngayMua);
        String baoHanh = giaTri(binding.baoHanh);
        if (!ngayHopLe(binding.ngayMua, ngayMua, true) || !ngayHopLe(binding.baoHanh, baoHanh, false)) {
            return;
        }

        LuaChon danhMuc = (LuaChon) binding.danhMuc.getSelectedItem();
        LuaChon phong = (LuaChon) binding.phong.getSelectedItem();
        if (danhMuc == null || phong == null) {
            Toast.makeText(this, R.string.can_danh_muc_va_phong, Toast.LENGTH_LONG).show();
            return;
        }

        try {
            new ThietBiService(this).them(ma, ten, danhMuc.id(), phong.id(), giaTri(binding.donVi),
                    soLuong, giaTri(binding.hang), giaTri(binding.model),
                    ngayMua.isEmpty() ? null : ngayMua, giaMua, baoHanh.isEmpty() ? null : baoHanh,
                    TRANG_THAI_BAN_DAU[binding.trangThai.getSelectedItemPosition()]);
            finish();
        } catch (SQLiteConstraintException e) {
            if (e.getMessage() != null && e.getMessage().contains("thiet_bi.ma_thiet_bi")) {
                binding.ma.setError(getString(R.string.ma_da_ton_tai));
            } else {
                Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
            }
        } catch (SecurityException | SQLiteException e) {
            Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
        }
    }

    private boolean ngayHopLe(EditText oNhap, String giaTri, boolean laNgayMua) {
        if (giaTri.isEmpty()) {
            return true;
        }
        try {
            LocalDate ngay = LocalDate.parse(giaTri);
            if (laNgayMua && ngay.isAfter(LocalDate.now())) {
                oNhap.setError(getString(R.string.ngay_mua_tuong_lai));
                return false;
            }
            return true;
        } catch (DateTimeParseException e) {
            oNhap.setError(getString(R.string.ngay_khong_hop_le));
            return false;
        }
    }

    private String giaTri(EditText oNhap) {
        return oNhap.getText().toString().trim();
    }
}
