package com.example.lab_nt118.bai3;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_nt118.R;

import java.util.ArrayList;
import java.util.List;

public class Bai3StudentCrudActivity extends AppCompatActivity {

    private EditText etMssv;
    private EditText etHoTen;
    private EditText etLop;
    private Button btnInsert;
    private Button btnDelete;
    private Button btnUpdate;
    private Button btnQuery;
    private RecyclerView rvStudents;

    private StudentDbHelper dbHelper;
    private final List<SinhVien> sinhVienList = new ArrayList<>();
    private SinhVienAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3_student_crud);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 1.2.3 - Quản lý sinh viên");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        initDatabaseAndRecyclerView();
        loadAllStudents();
        setupListeners();
    }

    private void initViews() {
        etMssv = findViewById(R.id.et_bai3_mssv);
        etHoTen = findViewById(R.id.et_bai3_hoten);
        etLop = findViewById(R.id.et_bai3_lop);
        btnInsert = findViewById(R.id.btn_bai3_insert);
        btnDelete = findViewById(R.id.btn_bai3_delete);
        btnUpdate = findViewById(R.id.btn_bai3_update);
        btnQuery = findViewById(R.id.btn_bai3_query);
        rvStudents = findViewById(R.id.rv_bai3_students);
    }

    private void initDatabaseAndRecyclerView() {
        dbHelper = new StudentDbHelper(this);
        adapter = new SinhVienAdapter(sinhVienList, this::onStudentItemClick);
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        rvStudents.setAdapter(adapter);
    }

    private void loadAllStudents() {
        sinhVienList.clear();
        sinhVienList.addAll(dbHelper.getAll());
        adapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        btnInsert.setOnClickListener(v -> handleInsert());
        btnDelete.setOnClickListener(v -> handleDelete());
        btnUpdate.setOnClickListener(v -> handleUpdate());
        btnQuery.setOnClickListener(v -> {
            loadAllStudents();
            Toast.makeText(this, "Đã tải " + sinhVienList.size() + " sinh viên", Toast.LENGTH_SHORT).show();
        });
    }

    private void handleInsert() {
        String mssv = etMssv.getText().toString().trim();
        String hoTen = etHoTen.getText().toString().trim();
        String lop = etLop.getText().toString().trim();

        if (TextUtils.isEmpty(mssv) || TextUtils.isEmpty(hoTen) || TextUtils.isEmpty(lop)) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ MSSV, Họ tên và Lớp", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.getByMssv(mssv) != null) {
            Toast.makeText(this, "MSSV đã tồn tại!", Toast.LENGTH_SHORT).show();
            return;
        }

        long result = dbHelper.insert(new SinhVien(mssv, hoTen, lop));
        if (result != -1) {
            Toast.makeText(this, "Thêm sinh viên thành công", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadAllStudents();
        } else {
            Toast.makeText(this, "Thêm sinh viên thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleUpdate() {
        String mssv = etMssv.getText().toString().trim();
        String hoTen = etHoTen.getText().toString().trim();
        String lop = etLop.getText().toString().trim();

        if (TextUtils.isEmpty(mssv) || TextUtils.isEmpty(hoTen) || TextUtils.isEmpty(lop)) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ MSSV, Họ tên và Lớp để cập nhật", Toast.LENGTH_SHORT).show();
            return;
        }

        int rows = dbHelper.update(new SinhVien(mssv, hoTen, lop));
        if (rows > 0) {
            Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
            loadAllStudents();
        } else {
            Toast.makeText(this, "Không tìm thấy sinh viên có MSSV: " + mssv, Toast.LENGTH_SHORT).show();
        }
    }

    private void handleDelete() {
        String mssv = etMssv.getText().toString().trim();
        if (TextUtils.isEmpty(mssv)) {
            Toast.makeText(this, "Vui lòng nhập MSSV cần xóa", Toast.LENGTH_SHORT).show();
            return;
        }

        int rows = dbHelper.delete(mssv);
        if (rows > 0) {
            Toast.makeText(this, "Xóa sinh viên thành công", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadAllStudents();
        } else {
            Toast.makeText(this, "Không tìm thấy sinh viên có MSSV: " + mssv, Toast.LENGTH_SHORT).show();
        }
    }

    private void onStudentItemClick(SinhVien sv) {
        etMssv.setText(sv.getMssv());
        etHoTen.setText(sv.getHoTen());
        etLop.setText(sv.getLop());

        new AlertDialog.Builder(this)
                .setTitle("Thông tin sinh viên")
                .setMessage("MSSV: " + sv.getMssv()
                        + "\nHọ tên: " + sv.getHoTen()
                        + "\nLớp: " + sv.getLop())
                .setPositiveButton("Đóng", null)
                .show();
    }

    private void clearInputs() {
        etMssv.setText("");
        etHoTen.setText("");
        etLop.setText("");
        etMssv.requestFocus();
    }

    @Override
    protected void onDestroy() {
        if (dbHelper != null) {
            dbHelper.close();
        }
        super.onDestroy();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
