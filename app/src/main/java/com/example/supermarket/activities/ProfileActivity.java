package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.supermarket.R;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.SessionManager;
import com.example.supermarket.repositories.StoreRepository;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);
        setContentView(R.layout.activity_profile);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Thông tin khách hàng");
        }

        final Customer customer = SessionManager.getInstance().getCurrentCustomer();
        if (customer == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        final EditText etName = findViewById(R.id.et_profile_name);
        final EditText etPhone = findViewById(R.id.et_profile_phone);
        final EditText etEmail = findViewById(R.id.et_profile_email);
        final EditText etAddress = findViewById(R.id.et_profile_address);
        final EditText etPassword = findViewById(R.id.et_profile_password);
        Button btnSave = findViewById(R.id.btn_save_profile);
        Button btnLogout = findViewById(R.id.btn_logout);

        etName.setText(customer.getFullName());
        etPhone.setText(customer.getPhone());
        etEmail.setText(customer.getEmail());
        etAddress.setText(customer.getAddress());
        etPassword.setText(customer.getPassword());

        btnSave.setOnClickListener(v -> {
            customer.setFullName(etName.getText().toString().trim());
            customer.setPhone(etPhone.getText().toString().trim());
            customer.setEmail(etEmail.getText().toString().trim());
            customer.setAddress(etAddress.getText().toString().trim());
            customer.setPassword(etPassword.getText().toString().trim());
            StoreRepository.getInstance(this).updateCustomer(customer);
            SessionManager.getInstance().loginCustomer(this, customer);
            Toast.makeText(this, "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            SessionManager.getInstance().logout(this);
            CartManager.getInstance().logoutCleanup();
            startActivity(new Intent(this, LoginActivity.class));
            finishAffinity();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
