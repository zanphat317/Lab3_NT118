package com.example.lab_nt118.phan3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

public class Phan3CardStudentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan3_card_student);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 3 - Sinh viên với CardView");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvTitle = findViewById(R.id.tv_phan3_title);
        tvTitle.setText("Phần 3 - Sinh viên với CardView + RecyclerView");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
