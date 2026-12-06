package com.example.lab_nt118;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.bai1.Bai1UserListActivity;
import com.example.lab_nt118.bai2.Bai2ContactActivity;
import com.example.lab_nt118.bai3.Bai3StudentCrudActivity;
import com.example.lab_nt118.broadcast.BroadcastMenuActivity;
import com.example.lab_nt118.phan2.Phan2PrebuiltDbActivity;
import com.example.lab_nt118.phan3.Phan3CardStudentActivity;
import com.example.lab_nt118.phan4.Phan4RoomActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnBai1User;
    private Button btnBai2Contact;
    private Button btnBai3StudentCrud;
    private Button btnPhan2PrebuiltDb;
    private Button btnPhan3CardStudent;
    private Button btnPhan4Room;
    private Button btnBroadcastLab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupListeners();
    }

    private void initViews() {
        btnBai1User = findViewById(R.id.btn_bai1_user);
        btnBai2Contact = findViewById(R.id.btn_bai2_contact);
        btnBai3StudentCrud = findViewById(R.id.btn_bai3_student_crud);
        btnPhan2PrebuiltDb = findViewById(R.id.btn_phan2_prebuilt_db);
        btnPhan3CardStudent = findViewById(R.id.btn_phan3_card_student);
        btnPhan4Room = findViewById(R.id.btn_phan4_room);
        btnBroadcastLab = findViewById(R.id.btn_broadcast_lab);
    }

    private void setupListeners() {
        btnBai1User.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai1UserListActivity.class)));

        btnBai2Contact.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai2ContactActivity.class)));

        btnBai3StudentCrud.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai3StudentCrudActivity.class)));

        btnPhan2PrebuiltDb.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Phan2PrebuiltDbActivity.class)));

        btnPhan3CardStudent.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Phan3CardStudentActivity.class)));

        btnPhan4Room.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Phan4RoomActivity.class)));

        btnBroadcastLab.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BroadcastMenuActivity.class)));
    }
}
