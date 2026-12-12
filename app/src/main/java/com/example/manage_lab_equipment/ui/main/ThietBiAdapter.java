package com.example.manage_lab_equipment.ui.main;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.manage_lab_equipment.R;
import com.example.manage_lab_equipment.data.model.ThietBi;
import com.example.manage_lab_equipment.databinding.ItemThietBiBinding;
import com.example.manage_lab_equipment.ui.equipment.TrangThaiThietBi;

import java.util.function.Consumer;

final class ThietBiAdapter extends ListAdapter<ThietBi, ThietBiAdapter.Holder> {
    private final Consumer<ThietBi> khiChon;

    ThietBiAdapter(Consumer<ThietBi> khiChon) {
        super(new DiffUtil.ItemCallback<>() {
            @Override
            public boolean areItemsTheSame(ThietBi oldItem, ThietBi newItem) {
                return oldItem.id() == newItem.id();
            }

            @Override
            public boolean areContentsTheSame(ThietBi oldItem, ThietBi newItem) {
                return oldItem.equals(newItem);
            }
        });
        this.khiChon = khiChon;
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new Holder(ItemThietBiBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(Holder holder, int position) {
        ThietBi thietBi = getItem(position);
        Context context = holder.itemView.getContext();
        holder.binding.ten.setText(context.getString(R.string.ten_va_ma, thietBi.ma(), thietBi.ten()));
        holder.binding.thongTin.setText(context.getString(R.string.tom_tat_thiet_bi,
                thietBi.phong(), TrangThaiThietBi.ten(context, thietBi.trangThai()),
                thietBi.soLuongKhaDung(), thietBi.soLuongTong()));
        holder.itemView.setOnClickListener(v -> khiChon.accept(thietBi));
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final ItemThietBiBinding binding;

        Holder(ItemThietBiBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
