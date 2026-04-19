package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.supermarket.R;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.SessionManager;
import com.example.supermarket.repositories.StoreRepository;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);
        if (SessionManager.getInstance().isAdminLoggedIn()) {
            startActivity(new Intent(this, AdminDashboardActivity.class));
            finish();
            return;
        }
        if (SessionManager.getInstance().isCustomerLoggedIn()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        final EditText etPhone = findViewById(R.id.et_login_phone);
        final EditText etPassword = findViewById(R.id.et_login_password);
        Button btnLogin = findViewById(R.id.btn_login);
        TextView tvRegister = findViewById(R.id.tv_go_register);

        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));

        btnLogin.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            if ("admin".equalsIgnoreCase(phone) && "123456".equals(password)) {
                SessionManager.getInstance().loginAdmin(this);
                CartManager.getInstance().logoutCleanup();
                startActivity(new Intent(this, AdminDashboardActivity.class));
                finish();
                return;
            }

            StoreRepository repo = StoreRepository.getInstance(this);
            Customer foundByPhone = repo.findCustomerByPhone(phone);
            if (foundByPhone != null && !foundByPhone.isActive()) {
                Toast.makeText(this, "Tài khoản đã bị khóa", Toast.LENGTH_LONG).show();
                return;
            }

            Customer customer = repo.loginCustomer(phone, password);
            if (customer == null) {
                Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }

            SessionManager.getInstance().loginCustomer(this, customer);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
