package com.example.lab_nt118.phan2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

public class Phan2PrebuiltDbActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan2_prebuilt_db);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 2 - SQLite có sẵn");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvTitle = findViewById(R.id.tv_phan2_title);
        tvTitle.setText("Phần 2 - SQLite có sẵn (qlsv.db trong assets)");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
