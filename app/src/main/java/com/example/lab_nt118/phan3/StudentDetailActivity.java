package com.example.lab_nt118.phan3;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

public class StudentDetailActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_MSSV = "extra_mssv";
    public static final String EXTRA_LOP = "extra_lop";
    public static final String EXTRA_AVATAR_RES_ID = "extra_avatar_res_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan3_student_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Chi tiết sinh viên");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageView ivAvatar = findViewById(R.id.iv_phan3_detail_avatar);
        TextView tvName = findViewById(R.id.tv_phan3_detail_name);
        TextView tvMssv = findViewById(R.id.tv_phan3_detail_mssv);
        TextView tvLop = findViewById(R.id.tv_phan3_detail_lop);

        Intent intent = getIntent();
        String name = intent.getStringExtra(EXTRA_NAME);
        String mssv = intent.getStringExtra(EXTRA_MSSV);
        String lop = intent.getStringExtra(EXTRA_LOP);
        int avatarResId = intent.getIntExtra(EXTRA_AVATAR_RES_ID, R.drawable.ic_phan3_avatar_default);

        tvName.setText(name != null ? name : "");
        tvMssv.setText("MSSV: " + (mssv != null ? mssv : ""));
        tvLop.setText("Lớp: " + (lop != null ? lop : ""));

        try {
            ivAvatar.setImageResource(avatarResId);
        } catch (Resources.NotFoundException e) {
            ivAvatar.setImageResource(R.drawable.ic_phan3_avatar_default);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
