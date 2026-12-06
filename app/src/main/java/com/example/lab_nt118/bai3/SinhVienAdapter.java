package com.example.lab_nt118.bai3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_nt118.R;

import java.util.List;

public class SinhVienAdapter extends RecyclerView.Adapter<SinhVienAdapter.SinhVienViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(SinhVien sinhVien);
    }

    private final List<SinhVien> sinhVienList;
    private final OnItemClickListener listener;

    public SinhVienAdapter(List<SinhVien> sinhVienList, OnItemClickListener listener) {
        this.sinhVienList = sinhVienList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SinhVienViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bai3_student, parent, false);
        return new SinhVienViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SinhVienViewHolder holder, int position) {
        SinhVien sv = sinhVienList.get(position);
        holder.tvStudentInfo.setText(sv.getMssv() + " - " + sv.getHoTen());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(sv);
            }
        });
    }

    @Override
    public int getItemCount() {
        return sinhVienList.size();
    }

    public static class SinhVienViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvStudentInfo;

        public SinhVienViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStudentInfo = itemView.findViewById(R.id.tv_bai3_student_info);
        }
    }
}
