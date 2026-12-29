package com.example.manage_lab_equipment.ui.main;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.manage_lab_equipment.R;
import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.ThietBiDao;
import com.example.manage_lab_equipment.data.model.LuaChon;
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.databinding.ActivityMainBinding;
import com.example.manage_lab_equipment.service.AuthService;
import com.example.manage_lab_equipment.ui.auth.DangNhapActivity;
import com.example.manage_lab_equipment.ui.equipment.ThietBiDetailActivity;
import com.example.manage_lab_equipment.ui.equipment.ThietBiFormActivity;
import com.example.manage_lab_equipment.ui.equipment.TrangThaiThietBi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private AuthService auth;
    private ThietBiDao dao;
    private ThietBiAdapter adapter;
    private List<ThietBi> danhSach = Collections.emptyList();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            khoiTaoDanhSach();
        } catch (SQLiteException e) {
            baoLoiTaiDuLieu();
            finish();
        }
    }

    private void khoiTaoDanhSach() {
        auth = new AuthService(this);
        AuthService.TaiKhoan taiKhoan = auth.phienHienTai();
        if (taiKhoan == null || taiKhoan.doiMatKhau()) {
            veDangNhap();
            return;
        }

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        dao = new ThietBiDao(DatabaseHelper.getInstance(this));
        adapter = new ThietBiAdapter(thietBi -> {
            Intent intent = new Intent(MainActivity.this, ThietBiDetailActivity.class);
            intent.putExtra(ThietBiDetailActivity.EXTRA_THIET_BI_ID, thietBi.id());
            startActivity(intent);
        });
        binding.danhSach.setLayoutManager(new LinearLayoutManager(this));
        binding.danhSach.setAdapter(adapter);
        binding.them.setOnClickListener(v -> startActivity(new Intent(this, ThietBiFormActivity.class)));
        binding.dangXuat.setOnClickListener(v -> {
            auth.dangXuat();
            veDangNhap();
        });

        List<String> trangThai = new ArrayList<>();
        trangThai.add(getString(R.string.tat_ca_trang_thai));
        for (String giaTri : TrangThaiThietBi.CAC_GIA_TRI) {
            trangThai.add(TrangThaiThietBi.ten(this, giaTri));
        }
        taoBoLoc(binding.locDanhMuc, coMucTatCa(R.string.tat_ca_danh_muc, dao.danhMuc()));
        taoBoLoc(binding.locPhong, coMucTatCa(R.string.tat_ca_phong, dao.phongLab(false)));
        taoBoLoc(binding.locTrangThai, trangThai);
        binding.timKiem.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { locDanhSach(); }
            @Override public void afterTextChanged(Editable s) { }
        });
        binding.xoaLoc.setOnClickListener(v -> {
            binding.timKiem.setText("");
            binding.locDanhMuc.setSelection(0);
            binding.locPhong.setSelection(0);
            binding.locTrangThai.setSelection(0);
            locDanhSach();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (binding == null || isFinishing()) {
            return;
        }
        try {
            AuthService.TaiKhoan taiKhoan = auth.phienHienTai();
            if (taiKhoan == null || taiKhoan.doiMatKhau()) {
                veDangNhap();
                return;
            }
            binding.them.setVisibility(taiKhoan.coQuyenGhi() ? View.VISIBLE : View.GONE);
            danhSach = dao.danhSach();
            locDanhSach();
        } catch (SQLiteException e) {
            binding.them.setVisibility(View.GONE);
            baoLoiTaiDuLieu();
        }
    }

    private void baoLoiTaiDuLieu() {
        Toast.makeText(this, R.string.loi_tai_du_lieu, Toast.LENGTH_LONG).show();
    }

    private List<LuaChon> coMucTatCa(int nhan, List<LuaChon> luaChon) {
        List<LuaChon> muc = new ArrayList<>();
        muc.add(new LuaChon(-1, getString(nhan)));
        muc.addAll(luaChon);
        return muc;
    }

    private <T> void taoBoLoc(Spinner spinner, List<T> luaChon) {
        ArrayAdapter<T> adapterLoc = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, luaChon);
        adapterLoc.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapterLoc);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                locDanhSach();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void locDanhSach() {
        String tuKhoa = binding.timKiem.getText().toString().trim().toLowerCase(Locale.ROOT);
        int viTriTrangThai = binding.locTrangThai.getSelectedItemPosition();
        List<ThietBi> ketQua = new ArrayList<>();
        for (ThietBi thietBi : danhSach) {
            boolean khopTuKhoa = thietBi.ma().toLowerCase(Locale.ROOT).contains(tuKhoa)
                    || thietBi.ten().toLowerCase(Locale.ROOT).contains(tuKhoa);
            boolean khopTrangThai = viTriTrangThai <= 0
                    || TrangThaiThietBi.CAC_GIA_TRI[viTriTrangThai - 1].equals(thietBi.trangThai());
            if (khopTuKhoa && khopTrangThai
                    && khopBoLoc(binding.locDanhMuc, thietBi.danhMucId())
                    && khopBoLoc(binding.locPhong, thietBi.phongId())) {
                ketQua.add(thietBi);
            }
        }
        adapter.submitList(ketQua);
        binding.soLuong.setText(getString(R.string.so_thiet_bi, ketQua.size()));
        binding.danhSachRong.setVisibility(ketQua.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private boolean khopBoLoc(Spinner spinner, long id) {
        LuaChon luaChon = (LuaChon) spinner.getSelectedItem();
        return luaChon == null || luaChon.id() == -1 || luaChon.id() == id;
    }

    private void veDangNhap() {
        Intent intent = new Intent(this, DangNhapActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
