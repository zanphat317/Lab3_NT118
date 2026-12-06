package com.example.lab_nt118.bai1;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

import java.util.ArrayList;
import java.util.List;

public class Bai1UserListActivity extends AppCompatActivity {

    private DbAdapter dbAdapter;
    private Cursor cursor;
    private List<String> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1_user_list);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 1.1 - Danh sách User");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        dbAdapter = new DbAdapter(this);
        dbAdapter.open();
        dbAdapter.deleteAllUsers();
        for (int i = 0; i < 10; i++) {
            dbAdapter.createUser("Nguyễn Văn An " + i);
        }

        users = getData();
        showData();
    }

    private List<String> getData() {
        List<String> userList = new ArrayList<>();
        cursor = dbAdapter.getAllUsers();
        if (cursor != null && cursor.moveToFirst()) {
            int nameIndex = cursor.getColumnIndexOrThrow(DbAdapter.KEY_NAME);
            do {
                userList.add(cursor.getString(nameIndex));
            } while (cursor.moveToNext());
        }
        return userList;
    }

    private void showData() {
        ListView lvUser = findViewById(R.id.lv_user);
        ArrayAdapter<String> userAdapter = new ArrayAdapter<>(
                this,
                R.layout.item_bai1_user,
                R.id.tv_user,
                users
        );
        lvUser.setAdapter(userAdapter);
    }

    @Override
    protected void onDestroy() {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (dbAdapter != null) {
            dbAdapter.close();
        }
        super.onDestroy();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
