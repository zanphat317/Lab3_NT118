package com.example.lab_nt118.bai2;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_nt118.R;

import java.util.ArrayList;
import java.util.List;

public class Bai2ContactActivity extends AppCompatActivity {

    private DatabaseHandler db;
    private EditText etContactName;
    private EditText etContactPhone;
    private Button btnAddContact;
    private ListView lvContacts;

    private final List<Contact> contactList = new ArrayList<>();
    private ArrayAdapter<Contact> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2_contact);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 1.2 - Quản lý Contact");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        initDatabase();
        setupListView();
        loadContacts();
        setupListeners();
    }

    private void initViews() {
        etContactName = findViewById(R.id.et_contact_name);
        etContactPhone = findViewById(R.id.et_contact_phone);
        btnAddContact = findViewById(R.id.btn_add_contact);
        lvContacts = findViewById(R.id.lv_contacts);
    }

    private void initDatabase() {
        db = new DatabaseHandler(this);

        // Chỉ thêm 4 contact mẫu khi bảng đang trống
        if (db.getContactsCount() == 0) {
            Log.d("Insert: ", "Inserting ..");
            db.addContact(new Contact("Ravi", "9100000000"));
            db.addContact(new Contact("Srinivas", "9199999999"));
            db.addContact(new Contact("Tommy", "9522222222"));
            db.addContact(new Contact("Karthik", "9533333333"));
        }
    }

    private void setupListView() {
        adapter = new ArrayAdapter<>(
                this,
                R.layout.item_bai2_contact,
                R.id.tv_bai2_contact_item,
                contactList
        );
        lvContacts.setAdapter(adapter);
    }

    private void loadContacts() {
        Log.d("Reading: ", "Reading all contacts..");
        contactList.clear();
        List<Contact> allContacts = db.getAllContacts();
        contactList.addAll(allContacts);

        for (Contact cn : allContacts) {
            String log = "Id: " + cn.getID() + " ,Name: " + cn.getName() + " ,Phone: " + cn.getPhoneNumber();
            Log.e("Name: ", log);
        }

        adapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        btnAddContact.setOnClickListener(v -> {
            String name = etContactName.getText().toString().trim();
            String phone = etContactPhone.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "Vui lòng nhập tên liên hệ", Toast.LENGTH_SHORT).show();
                etContactName.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(phone)) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                etContactPhone.requestFocus();
                return;
            }

            db.addContact(new Contact(name, phone));
            etContactName.setText("");
            etContactPhone.setText("");
            etContactName.requestFocus();

            loadContacts();
            Toast.makeText(this, "Đã thêm liên hệ: " + name, Toast.LENGTH_SHORT).show();
        });

        lvContacts.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact selectedContact = contactList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc muốn xóa liên hệ \"" + selectedContact.getName()
                            + " - " + selectedContact.getPhoneNumber() + "\" không?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        db.deleteContact(selectedContact);
                        loadContacts();
                        Toast.makeText(this, "Đã xóa: " + selectedContact.getName(), Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();

            return true;
        });
    }

    @Override
    protected void onDestroy() {
        if (db != null) {
            db.close();
        }
        super.onDestroy();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
