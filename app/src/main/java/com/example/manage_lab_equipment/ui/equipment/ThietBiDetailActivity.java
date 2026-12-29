package com.example.manage_lab_equipment.ui.equipment;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.manage_lab_equipment.R;
import com.example.manage_lab_equipment.data.DatabaseHelper;
import com.example.manage_lab_equipment.data.dao.ThietBiDao;
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.databinding.ActivityThietBiDetailBinding;
import com.example.manage_lab_equipment.service.AuthService;
import com.example.manage_lab_equipment.service.ThietBiService;

public class ThietBiDetailActivity extends AppCompatActivity {
    public static final String EXTRA_THIET_BI_ID = "thiet_bi_id";

    private long id;
    private ActivityThietBiDetailBinding binding;
    private ThietBiDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id = getIntent().getLongExtra(EXTRA_THIET_BI_ID, -1);
        dao = new ThietBiDao(DatabaseHelper.getInstance(this));
        binding = ActivityThietBiDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.quayLai.setOnClickListener(v -> finish());
        binding.sua.setOnClickListener(v -> {
            Intent intent = new Intent(this, ThietBiFormActivity.class);
            intent.putExtra(EXTRA_THIET_BI_ID, id);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            taiChiTiet();
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_tai_du_lieu, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void taiChiTiet() {
        AuthService.TaiKhoan taiKhoan = new AuthService(this).phienHienTai();
        if (taiKhoan == null || taiKhoan.doiMatKhau()) {
            finish();
            return;
        }

        ThietBi thietBi = dao.timTheoId(id);
        if (thietBi == null) {
            baoKhongTimThay();
            return;
        }
        String giaMua = thietBi.giaMua() == null ? getString(R.string.chua_nhap)
                : getString(R.string.gia_tri_gia_mua, thietBi.giaMua());
        binding.ten.setText(getString(R.string.ten_va_ma, thietBi.ma(), thietBi.ten()));
        binding.thongTin.setText(getString(R.string.chi_tiet_thiet_bi, thietBi.danhMuc(),
                thietBi.phong(), TrangThaiThietBi.ten(this, thietBi.trangThai()),
                thietBi.soLuongTong(), thietBi.soLuongKhaDung(), coGiaTri(thietBi.donVi()),
                coGiaTri(thietBi.hang()), coGiaTri(thietBi.model()), coGiaTri(thietBi.ngayMua()),
                giaMua, coGiaTri(thietBi.baoHanh())));
        binding.sua.setVisibility(taiKhoan.coQuyenGhi() ? View.VISIBLE : View.GONE);
        binding.xoa.setVisibility(taiKhoan.coQuyenGhi() ? View.VISIBLE : View.GONE);
        binding.xoa.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle(R.string.xoa_thiet_bi)
                .setMessage(getString(R.string.xac_nhan_xoa, thietBi.ten()))
                .setNegativeButton(R.string.huy, null)
                .setPositiveButton(R.string.xoa, (dialog, which) -> xoa())
                .show());
    }

    private String coGiaTri(String giaTri) {
        return giaTri == null || giaTri.isEmpty() ? getString(R.string.chua_nhap) : giaTri;
    }

    private void xoa() {
        if (isFinishing()) {
            return;
        }
        try {
            if (new ThietBiService(this).xoa(id)) {
                finish();
            } else if (dao.timTheoId(id) == null) {
                baoKhongTimThay();
            } else {
                Toast.makeText(this, R.string.khong_the_xoa, Toast.LENGTH_LONG).show();
            }
        } catch (SecurityException e) {
            Toast.makeText(this, R.string.khong_co_quyen_ghi_thiet_bi, Toast.LENGTH_LONG).show();
            finish();
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
        }
    }

    private void baoKhongTimThay() {
        Toast.makeText(this, R.string.khong_tim_thay, Toast.LENGTH_SHORT).show();
        finish();
    }
}
