package com.example.lab_nt118.phan3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_nt118.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class Phan3CardStudentActivity extends AppCompatActivity {

    private RecyclerView rvStudents;
    private FloatingActionButton fabAdd;

    private StudentDbHelper dbHelper;
    private final List<Student> studentList = new ArrayList<>();
    private StudentCardAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan3_card_student);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 3 - Sinh viên với CardView");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        initDatabase();
        setupRecyclerView();
        setupListeners();
    }

    private void initViews() {
        rvStudents = findViewById(R.id.rv_phan3_students);
        fabAdd = findViewById(R.id.fab_phan3_add);
    }

    private void initDatabase() {
        dbHelper = new StudentDbHelper(this);
        if (dbHelper.getStudentsCount() == 0) {
            dbHelper.insertStudent(new Student(
                    "Nguyễn Văn An", "21520001", "KTPM2021", R.drawable.ic_phan3_avatar_default));
            dbHelper.insertStudent(new Student(
                    "Trần Thị Bình", "21520002", "KHMT2021", R.drawable.iron));
            dbHelper.insertStudent(new Student(
                    "Lê Hoàng Cường", "21520003", "HTTT2021", R.drawable.spider));
        }
        studentList.clear();
        studentList.addAll(dbHelper.getAllStudents());
    }

    private void setupRecyclerView() {
        adapter = new StudentCardAdapter(studentList, student -> {
            Intent intent = new Intent(Phan3CardStudentActivity.this, StudentDetailActivity.class);
            intent.putExtra(StudentDetailActivity.EXTRA_NAME, student.getName());
            intent.putExtra(StudentDetailActivity.EXTRA_MSSV, student.getMssv());
            intent.putExtra(StudentDetailActivity.EXTRA_LOP, student.getLop());
            intent.putExtra(StudentDetailActivity.EXTRA_AVATAR_RES_ID, student.getAvatarResId());
            startActivity(intent);
        });
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        rvStudents.setAdapter(adapter);
    }

    private void setupListeners() {
        fabAdd.setOnClickListener(v -> showAddStudentDialog());
    }

    private void showAddStudentDialog() {
        View dialogView = LayoutInflater.from(this)
                .inflate(R.layout.dialog_phan3_add_student, null);

        EditText etName = dialogView.findViewById(R.id.et_phan3_dialog_name);
        EditText etMssv = dialogView.findViewById(R.id.et_phan3_dialog_mssv);
        EditText etLop = dialogView.findViewById(R.id.et_phan3_dialog_lop);

        ImageView ivDefault = dialogView.findViewById(R.id.iv_phan3_pick_default);
        ImageView ivIron = dialogView.findViewById(R.id.iv_phan3_pick_iron);
        ImageView ivSpider = dialogView.findViewById(R.id.iv_phan3_pick_spider);
        ImageView ivThor = dialogView.findViewById(R.id.iv_phan3_pick_thor);
        ImageView ivHulk = dialogView.findViewById(R.id.iv_phan3_pick_hulk);

        final ImageView[] avatarViews = {ivDefault, ivIron, ivSpider, ivThor, ivHulk};
        final int[] avatarResIds = {
                R.drawable.ic_phan3_avatar_default,
                R.drawable.iron,
                R.drawable.spider,
                R.drawable.thor,
                R.drawable.hulk
        };
        final int[] selectedAvatarResId = {avatarResIds[0]};

        updateAvatarSelectionUI(avatarViews, 0);

        for (int i = 0; i < avatarViews.length; i++) {
            final int index = i;
            avatarViews[i].setOnClickListener(v -> {
                selectedAvatarResId[0] = avatarResIds[index];
                updateAvatarSelectionUI(avatarViews, index);
            });
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Thêm sinh viên mới")
                .setView(dialogView)
                .setPositiveButton("Lưu", null)
                .setNegativeButton("Hủy", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSave = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSave.setOnClickListener(v -> {
                String name = etName.getText().toString().trim();
                String mssv = etMssv.getText().toString().trim();
                String lop = etLop.getText().toString().trim();

                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(mssv) || TextUtils.isEmpty(lop)) {
                    Toast.makeText(this, "Vui lòng nhập đầy đủ Tên, MSSV và Lớp", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (dbHelper.isMssvExists(mssv)) {
                    Toast.makeText(this, "MSSV đã tồn tại!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Student newStudent = new Student(name, mssv, lop, selectedAvatarResId[0]);
                long insertedId = dbHelper.insertStudent(newStudent);
                if (insertedId != -1) {
                    newStudent.setId((int) insertedId);
                    studentList.add(newStudent);
                    int insertPosition = studentList.size() - 1;
                    adapter.notifyItemInserted(insertPosition);
                    rvStudents.scrollToPosition(insertPosition);
                    Toast.makeText(this, "Đã thêm sinh viên: " + name, Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                } else {
                    Toast.makeText(this, "Thêm sinh viên thất bại", Toast.LENGTH_SHORT).show();
                }
            });
        });

        dialog.show();
    }

    private void updateAvatarSelectionUI(ImageView[] avatarViews, int selectedIndex) {
        for (int i = 0; i < avatarViews.length; i++) {
            if (i == selectedIndex) {
                avatarViews[i].setBackgroundColor(Color.parseColor("#6A1B9A"));
            } else {
                avatarViews[i].setBackgroundColor(Color.TRANSPARENT);
            }
        }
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
