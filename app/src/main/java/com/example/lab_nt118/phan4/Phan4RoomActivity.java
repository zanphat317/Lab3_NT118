package com.example.lab_nt118.phan4;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_nt118.R;

public class Phan4RoomActivity extends AppCompatActivity {

    private static final String TAG = "RoomDB";

    private EditText etName;
    private EditText etPhone;
    private Button btnAdd;
    private Button btnDeleteAll;
    private TextView tvCount;
    private RecyclerView rvContacts;

    private ContactViewModel contactViewModel;
    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan4_room);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Phần 4 - Room Database");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        setupRecyclerView();
        setupViewModel();
        setupListeners();
    }

    private void initViews() {
        etName = findViewById(R.id.et_phan4_name);
        etPhone = findViewById(R.id.et_phan4_phone);
        btnAdd = findViewById(R.id.btn_phan4_add);
        btnDeleteAll = findViewById(R.id.btn_phan4_delete_all);
        tvCount = findViewById(R.id.tv_phan4_count);
        rvContacts = findViewById(R.id.rv_phan4_contacts);
    }

    private void setupRecyclerView() {
        adapter = new ContactAdapter(
                this::showEditDialog,
                this::showDeleteConfirmDialog
        );
        rvContacts.setLayoutManager(new LinearLayoutManager(this));
        rvContacts.setAdapter(adapter);
    }

    private void setupViewModel() {
        contactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        contactViewModel.getAllContacts().observe(this, contacts -> {
            adapter.submitList(contacts);
            int count = contacts != null ? contacts.size() : 0;
            tvCount.setText("Số lượng contact: " + count);
            Log.d(TAG, "Số lượng contact: " + count);
            if (contacts != null) {
                for (Contact c : contacts) {
                    Log.d(TAG, "Id: " + c.getId() + " | Name: " + c.getName() + " | Phone: " + c.getPhoneNumber());
                }
            }
        });
    }

    private void setupListeners() {
        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "Vui lòng nhập tên liên hệ", Toast.LENGTH_SHORT).show();
                etName.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(phone)) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                etPhone.requestFocus();
                return;
            }

            contactViewModel.insert(new Contact(name, phone));
            etName.setText("");
            etPhone.setText("");
            etName.requestFocus();
            Toast.makeText(this, "Đã thêm: " + name, Toast.LENGTH_SHORT).show();
        });

        btnDeleteAll.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa tất cả")
                .setMessage("Bạn có chắc muốn xóa toàn bộ danh sách contact không?")
                .setPositiveButton("Xóa tất cả", (dialog, which) -> {
                    contactViewModel.deleteAll();
                    Toast.makeText(this, "Đã xóa toàn bộ contact", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show());
    }

    private void showEditDialog(Contact contact) {
        View dialogView = LayoutInflater.from(this)
                .inflate(R.layout.dialog_phan4_edit_contact, null);

        EditText etEditName = dialogView.findViewById(R.id.et_phan4_edit_name);
        EditText etEditPhone = dialogView.findViewById(R.id.et_phan4_edit_phone);

        etEditName.setText(contact.getName());
        etEditPhone.setText(contact.getPhoneNumber());

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Cập nhật liên hệ")
                .setView(dialogView)
                .setPositiveButton("Cập nhật", null)
                .setNegativeButton("Hủy", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnUpdate = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnUpdate.setOnClickListener(v -> {
                String newName = etEditName.getText().toString().trim();
                String newPhone = etEditPhone.getText().toString().trim();

                if (TextUtils.isEmpty(newName) || TextUtils.isEmpty(newPhone)) {
                    Toast.makeText(this, "Tên và số điện thoại không được để trống", Toast.LENGTH_SHORT).show();
                    return;
                }

                Contact updatedContact = new Contact(contact.getId(), newName, newPhone);
                contactViewModel.update(updatedContact);
                Toast.makeText(this, "Đã cập nhật: " + newName, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });
        });

        dialog.show();
    }

    private void showDeleteConfirmDialog(Contact contact) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc muốn xóa \"" + contact.getName()
                        + " - " + contact.getPhoneNumber() + "\" không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    contactViewModel.delete(contact);
                    Toast.makeText(this, "Đã xóa: " + contact.getName(), Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
