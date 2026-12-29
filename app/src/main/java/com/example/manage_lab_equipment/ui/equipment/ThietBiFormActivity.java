package com.example.manage_lab_equipment.ui.equipment;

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
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.databinding.ActivityThietBiFormBinding;
import com.example.manage_lab_equipment.service.AuthService;
import com.example.manage_lab_equipment.service.ThietBiService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThietBiFormActivity extends AppCompatActivity {
    private static final String[] TRANG_THAI_BAN_DAU = {"san_sang", "hong", "thanh_ly"};
    private ActivityThietBiFormBinding binding;
    private long id;
    private boolean dangSua;
    private String[] maTrangThai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            if (!coQuyenGhi()) {
                baoLoiVaDong(R.string.khong_co_quyen_ghi_thiet_bi);
                return;
            }
            taiBieuMau();
        } catch (SQLiteException e) {
            baoLoiVaDong(R.string.loi_tai_du_lieu);
        }
    }

    private void taiBieuMau() {
        dangSua = getIntent().hasExtra(ThietBiDetailActivity.EXTRA_THIET_BI_ID);
        id = getIntent().getLongExtra(ThietBiDetailActivity.EXTRA_THIET_BI_ID, -1);
        ThietBiDao dao = new ThietBiDao(DatabaseHelper.getInstance(this));
        ThietBi thietBi = dangSua ? dao.timTheoId(id) : null;
        if (dangSua && thietBi == null) {
            baoLoiVaDong(R.string.khong_tim_thay);
            return;
        }

        binding = ActivityThietBiFormBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        List<LuaChon> danhMuc = dao.danhMuc();
        List<LuaChon> phong = dao.phongLab(true);
        if (thietBi == null) {
            ganLuaChon(binding.danhMuc, danhMuc);
            ganLuaChon(binding.phong, phong);
        } else {
            ganLuaChonHienTai(binding.danhMuc, danhMuc, thietBi.danhMucId(), thietBi.danhMuc());
            ganLuaChonHienTai(binding.phong, phong, thietBi.phongId(), thietBi.phong());
        }

        maTrangThai = dangSua ? TrangThaiThietBi.CAC_GIA_TRI : TRANG_THAI_BAN_DAU;
        if (thietBi != null && !Arrays.asList(maTrangThai).contains(thietBi.trangThai())) {
            maTrangThai = Arrays.copyOf(maTrangThai, maTrangThai.length + 1);
            maTrangThai[maTrangThai.length - 1] = thietBi.trangThai();
        }
        List<String> trangThai = new ArrayList<>();
        for (String ma : maTrangThai) {
            trangThai.add(TrangThaiThietBi.ten(this, ma));
        }
        ganLuaChon(binding.trangThai, trangThai);
        if (thietBi != null) {
            dienThongTinSua(thietBi);
        }
        binding.quayLai.setOnClickListener(v -> finish());
        binding.luu.setOnClickListener(v -> luu());
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            if (binding != null && !isFinishing() && !coQuyenGhi()) {
                baoLoiVaDong(R.string.khong_co_quyen_ghi_thiet_bi);
            }
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_tai_du_lieu, Toast.LENGTH_LONG).show();
        }
    }

    private void baoLoiVaDong(int thongBao) {
        Toast.makeText(this, thongBao, Toast.LENGTH_LONG).show();
        finish();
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

    private void ganLuaChonHienTai(Spinner spinner, List<LuaChon> luaChon, long id, String ten) {
        int viTri = 0;
        while (viTri < luaChon.size() && luaChon.get(viTri).id() != id) {
            viTri++;
        }
        if (viTri == luaChon.size()) {
            luaChon.add(new LuaChon(id, ten));
        }
        ganLuaChon(spinner, luaChon);
        spinner.setSelection(viTri);
    }

    private void dienThongTinSua(ThietBi thietBi) {
        binding.tieuDe.setText(R.string.sua_thiet_bi);
        binding.nhanTrangThai.setText(R.string.trang_thai_hien_tai);
        binding.trangThai.setPromptId(R.string.trang_thai_hien_tai);
        binding.ma.setText(thietBi.ma());
        binding.ten.setText(thietBi.ten());
        binding.donVi.setText(thietBi.donVi());
        binding.soLuong.setText(Integer.toString(thietBi.soLuongTong()));
        binding.hang.setText(thietBi.hang());
        binding.model.setText(thietBi.model());
        binding.ngayMua.setText(thietBi.ngayMua());
        binding.giaMua.setText(thietBi.giaMua() == null ? "" : thietBi.giaMua().toString());
        binding.baoHanh.setText(thietBi.baoHanh());
        binding.trangThai.setSelection(Arrays.asList(maTrangThai).indexOf(thietBi.trangThai()));
    }

    private void luu() {
        if (isFinishing()) {
            return;
        }
        String ma = giaTri(binding.ma);
        String ten = giaTri(binding.ten);
        if (ma.isEmpty()) {
            baoLoiNhap(binding.ma, R.string.bat_buoc);
            return;
        }
        if (ten.isEmpty()) {
            baoLoiNhap(binding.ten, R.string.bat_buoc);
            return;
        }
        int soLuong;
        try {
            soLuong = Integer.parseInt(giaTri(binding.soLuong));
            if (soLuong < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            baoLoiNhap(binding.soLuong, R.string.so_nguyen_khong_am);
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
                baoLoiNhap(binding.giaMua, R.string.so_nguyen_khong_am);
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
        int viTriTrangThai = binding.trangThai.getSelectedItemPosition();
        if (viTriTrangThai < 0 || viTriTrangThai >= maTrangThai.length) {
            Toast.makeText(this, R.string.can_chon_trang_thai, Toast.LENGTH_LONG).show();
            return;
        }

        try {
            ThietBiService service = new ThietBiService(this);
            String trangThai = maTrangThai[viTriTrangThai];
            if (dangSua) {
                ThietBiService.KetQuaSua ketQua = service.sua(id, ma, ten, danhMuc.id(), phong.id(),
                        giaTri(binding.donVi), soLuong, giaTri(binding.hang), giaTri(binding.model),
                        ngayMua.isEmpty() ? null : ngayMua, giaMua, baoHanh.isEmpty() ? null : baoHanh,
                        trangThai);
                if (ketQua == ThietBiService.KetQuaSua.SO_LUONG_QUA_THAP) {
                    baoLoiNhap(binding.soLuong, R.string.so_luong_duoi_muc_dang_muon);
                    return;
                }
                if (ketQua == ThietBiService.KetQuaSua.KHONG_TIM_THAY) {
                    Toast.makeText(this, R.string.khong_tim_thay, Toast.LENGTH_SHORT).show();
                }
            } else {
                service.them(ma, ten, danhMuc.id(), phong.id(), giaTri(binding.donVi),
                        soLuong, giaTri(binding.hang), giaTri(binding.model),
                        ngayMua.isEmpty() ? null : ngayMua, giaMua, baoHanh.isEmpty() ? null : baoHanh,
                        trangThai);
            }
            finish();
        } catch (ThietBiService.LoiLuaChon e) {
            switch (e.lyDo()) {
                case TRUNG_MA -> baoLoiNhap(binding.ma, R.string.ma_da_ton_tai);
                case DANH_MUC_KHONG_CON_DUNG -> Toast.makeText(this,
                        R.string.danh_muc_khong_con_dung, Toast.LENGTH_LONG).show();
                case PHONG_KHONG_CON_DUNG -> Toast.makeText(this,
                        R.string.phong_khong_con_dung, Toast.LENGTH_LONG).show();
            }
        } catch (SecurityException e) {
            Toast.makeText(this, R.string.khong_co_quyen_ghi_thiet_bi, Toast.LENGTH_LONG).show();
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
        }
    }

    private void baoLoiNhap(EditText oNhap, int thongBao) {
        oNhap.requestFocus();
        oNhap.setError(getString(thongBao));
    }

    private boolean ngayHopLe(EditText oNhap, String giaTri, boolean laNgayMua) {
        if (giaTri.isEmpty()) {
            return true;
        }
        if (giaTri.length() != 10) {
            baoLoiNhap(oNhap, R.string.ngay_khong_hop_le);
            return false;
        }
        try {
            LocalDate ngay = LocalDate.parse(giaTri);
            if (ngay.getYear() < 1) {
                baoLoiNhap(oNhap, R.string.ngay_khong_hop_le);
                return false;
            }
            if (laNgayMua && ngay.isAfter(LocalDate.now())) {
                baoLoiNhap(oNhap, R.string.ngay_mua_tuong_lai);
                return false;
            }
            return true;
        } catch (DateTimeParseException e) {
            baoLoiNhap(oNhap, R.string.ngay_khong_hop_le);
            return false;
        }
    }

    private String giaTri(EditText oNhap) {
        return oNhap.getText().toString().trim();
    }
}
