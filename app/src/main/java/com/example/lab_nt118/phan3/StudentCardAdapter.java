package com.example.lab_nt118.phan3;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_nt118.R;

import java.util.List;

public class StudentCardAdapter extends RecyclerView.Adapter<StudentCardAdapter.StudentViewHolder> {

    public interface OnStudentClickListener {
        void onStudentClick(Student student);
    }

    private final List<Student> studentList;
    private final OnStudentClickListener listener;

    public StudentCardAdapter(List<Student> studentList, OnStudentClickListener listener) {
        this.studentList = studentList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_phan3_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvMssv.setText("MSSV: " + student.getMssv());
        holder.tvLop.setText("Lớp: " + student.getLop());

        int avatarResId = student.getAvatarResId();
        if (avatarResId != 0) {
            try {
                holder.ivAvatar.setImageResource(avatarResId);
            } catch (Resources.NotFoundException e) {
                holder.ivAvatar.setImageResource(R.drawable.ic_phan3_avatar_default);
            }
        } else {
            holder.ivAvatar.setImageResource(R.drawable.ic_phan3_avatar_default);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStudentClick(student);
            }
        });
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivAvatar;
        private final TextView tvName;
        private final TextView tvMssv;
        private final TextView tvLop;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.iv_phan3_avatar);
            tvName = itemView.findViewById(R.id.tv_phan3_name);
            tvMssv = itemView.findViewById(R.id.tv_phan3_mssv);
            tvLop = itemView.findViewById(R.id.tv_phan3_lop);
        }
    }
}
