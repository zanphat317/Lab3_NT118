package com.example.lab_nt118.phan2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

public class Phan2PrebuiltDbActivity extends AppCompatActivity {

    private static final String TAG = "Phan2PrebuiltDb";
    private static final String DATABASE_NAME = "qlsv.db";
    private static final String TABLE_NAME = "qlsv";

    private EditText etMssv;
    private EditText etLop;
    private EditText etHoTen;
    private Button btnAdd;
    private Button btnDelete;
    private ListView lv;

    private ArrayList<String> mylist;
    private ArrayAdapter<String> myadapter;
    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan2_prebuilt_db);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 2 - SQLite có sẵn");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        processCopy();

        database = openOrCreateDatabase(DATABASE_NAME, MODE_PRIVATE, null);

        mylist = new ArrayList<>();
        myadapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, mylist);
        lv.setAdapter(myadapter);

        loadData();
        setupListeners();
    }

    private void initViews() {
        etMssv = findViewById(R.id.et_phan2_mssv);
        etLop = findViewById(R.id.et_phan2_lop);
        etHoTen = findViewById(R.id.et_phan2_hoten);
        btnAdd = findViewById(R.id.btn_phan2_add);
        btnDelete = findViewById(R.id.btn_phan2_delete);
        lv = findViewById(R.id.lv);
    }

    private void processCopy() {
        File dbFile = getDatabasePath(DATABASE_NAME);
        if (!dbFile.exists()) {
            try {
                CopyDataBaseFromAsset(dbFile);
                Toast.makeText(this, "Copying success from Assets folder", Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                Log.e(TAG, "Copy database failed", e);
                Toast.makeText(this, "Lỗi copy DB: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }

    private void CopyDataBaseFromAsset(File dbFile) throws IOException {
        File parentDir = dbFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (InputStream myInput = getAssets().open(DATABASE_NAME);
             OutputStream myOutput = new FileOutputStream(dbFile)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = myInput.read(buffer)) > 0) {
                myOutput.write(buffer, 0, length);
            }
            myOutput.flush();
        }
    }

    private void loadData() {
        mylist.clear();
        Cursor c = null;
        try {
            c = database.query(TABLE_NAME, null, null, null, null, null, null);
            if (c != null && c.moveToFirst()) {
                do {
                    String data = c.getString(0) + "-" + c.getString(1) + "-" + c.getString(2);
                    mylist.add(data);
                } while (c.moveToNext());
            }
        } finally {
            if (c != null && !c.isClosed()) {
                c.close();
            }
        }
        myadapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        lv.setOnItemClickListener((parent, view, position, id) -> {
            String row = mylist.get(position);
            String[] parts = row.split("-", 3);
            if (parts.length == 3) {
                etMssv.setText(parts[0]);
                etLop.setText(parts[1]);
                etHoTen.setText(parts[2]);
            }
        });

        btnAdd.setOnClickListener(v -> handleAdd());
        btnDelete.setOnClickListener(v -> handleDelete());
    }

    private void handleAdd() {
        String mssv = etMssv.getText().toString().trim();
        String lop = etLop.getText().toString().trim();
        String hoten = etHoTen.getText().toString().trim();

        if (TextUtils.isEmpty(mssv) || TextUtils.isEmpty(lop) || TextUtils.isEmpty(hoten)) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ MSSV, Lớp và Họ tên", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isMssvExists(mssv)) {
            Toast.makeText(this, "MSSV đã tồn tại!", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put("MSSV", mssv);
        values.put("Lop", lop);
        values.put("Hoten", hoten);

        long result = database.insert(TABLE_NAME, null, values);
        if (result != -1) {
            Toast.makeText(this, "Đã thêm sinh viên: " + mssv, Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        } else {
            Toast.makeText(this, "Thêm sinh viên thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleDelete() {
        String mssv = etMssv.getText().toString().trim();
        if (TextUtils.isEmpty(mssv)) {
            Toast.makeText(this, "Vui lòng nhập hoặc chọn MSSV cần xóa", Toast.LENGTH_SHORT).show();
            return;
        }

        int rows = database.delete(TABLE_NAME, "MSSV = ?", new String[]{mssv});
        if (rows > 0) {
            Toast.makeText(this, "Đã xóa sinh viên có MSSV: " + mssv, Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        } else {
            Toast.makeText(this, "Không tìm thấy MSSV: " + mssv, Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isMssvExists(String mssv) {
        Cursor c = null;
        try {
            c = database.query(
                    TABLE_NAME,
                    new String[]{"MSSV"},
                    "MSSV = ?",
                    new String[]{mssv},
                    null,
                    null,
                    null
            );
            return c != null && c.moveToFirst();
        } finally {
            if (c != null && !c.isClosed()) {
                c.close();
            }
        }
    }

    private void clearInputs() {
        etMssv.setText("");
        etLop.setText("");
        etHoTen.setText("");
        etMssv.requestFocus();
    }

    @Override
    protected void onDestroy() {
        if (database != null && database.isOpen()) {
            database.close();
        }
        super.onDestroy();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
