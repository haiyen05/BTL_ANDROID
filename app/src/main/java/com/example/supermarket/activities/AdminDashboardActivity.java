package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.supermarket.R;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.SessionManager;

public class AdminDashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);
        if (!SessionManager.getInstance().isAdminLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_admin_dashboard);

        Button btnProducts = findViewById(R.id.btn_admin_products);
        Button btnOrders = findViewById(R.id.btn_admin_orders);
        Button btnCustomers = findViewById(R.id.btn_admin_customers);
        Button btnLogout = findViewById(R.id.btn_admin_logout);

        btnProducts.setOnClickListener(v -> startActivity(new Intent(this, AdminProductActivity.class)));
        btnOrders.setOnClickListener(v -> startActivity(new Intent(this, AdminOrderActivity.class)));
        btnCustomers.setOnClickListener(v -> startActivity(new Intent(this, AdminCustomerActivity.class)));
        btnLogout.setOnClickListener(v -> {
            SessionManager.getInstance().logout(this);
            CartManager.getInstance().logoutCleanup();
            startActivity(new Intent(this, LoginActivity.class));
            finishAffinity();
        });
    }
}
