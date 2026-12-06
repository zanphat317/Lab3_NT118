package com.example.lab_nt118.phan4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

public class Phan4RoomActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan4_room);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 4 - Room Database");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvTitle = findViewById(R.id.tv_phan4_title);
        tvTitle.setText("Phần 4 - Room Database (Repository + LiveData)");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
