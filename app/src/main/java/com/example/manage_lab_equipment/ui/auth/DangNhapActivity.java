package com.example.manage_lab_equipment.ui.auth;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.manage_lab_equipment.R;
import com.example.manage_lab_equipment.databinding.ActivityDangNhapBinding;
import com.example.manage_lab_equipment.service.AuthService;
import com.example.manage_lab_equipment.ui.main.MainActivity;

public class DangNhapActivity extends AppCompatActivity {
    private ActivityDangNhapBinding binding;
    private AuthService auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDangNhapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        auth = new AuthService(this);

        binding.dangNhap.setOnClickListener(v -> dangNhap());
        binding.luuMatKhau.setOnClickListener(v -> doiMatKhau());
        binding.huyDoiMatKhau.setOnClickListener(v -> {
            auth.dangXuat();
            hienThiPhien();
        });
        hienThiPhien();
    }

    private void dangNhap() {
        String ten = binding.tenDangNhap.getText().toString().trim();
        String matKhau = binding.matKhau.getText().toString();
        if (ten.isEmpty()) {
            binding.tenDangNhap.setError(getString(R.string.bat_buoc));
            return;
        }
        if (matKhau.isEmpty()) {
            binding.matKhau.setError(getString(R.string.bat_buoc));
            return;
        }
        try {
            if (!auth.dangNhap(ten, matKhau)) {
                binding.matKhau.setError(getString(R.string.sai_dang_nhap));
                return;
            }
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_tai_du_lieu, Toast.LENGTH_LONG).show();
            return;
        }
        binding.matKhau.setText("");
        hienThiPhien();
    }

    private void doiMatKhau() {
        String moi = binding.matKhauMoi.getText().toString();
        if (moi.trim().length() < 8) {
            binding.matKhauMoi.setError(getString(R.string.mat_khau_ngan));
            return;
        }
        if (!moi.equals(binding.xacNhanMatKhau.getText().toString())) {
            binding.xacNhanMatKhau.setError(getString(R.string.mat_khau_khong_khop));
            return;
        }
        try {
            if (!auth.doiMatKhauLanDau(moi)) {
                binding.matKhauMoi.setError(getString(R.string.mat_khau_moi_khac));
                return;
            }
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
            return;
        }
        hienThiPhien();
    }

    private void hienThiPhien() {
        AuthService.TaiKhoan taiKhoan;
        try {
            taiKhoan = auth.phienHienTai();
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_tai_du_lieu, Toast.LENGTH_LONG).show();
            return;
        }
        if (taiKhoan != null && !taiKhoan.doiMatKhau()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        boolean doiMatKhau = taiKhoan != null;
        binding.formDangNhap.setVisibility(doiMatKhau ? View.GONE : View.VISIBLE);
        binding.formDoiMatKhau.setVisibility(doiMatKhau ? View.VISIBLE : View.GONE);
        binding.matKhauMoi.setText("");
        binding.xacNhanMatKhau.setText("");
    }
}
