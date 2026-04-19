package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.supermarket.R;

import java.text.NumberFormat;
import java.util.Locale;

public class OrderSuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_success);

        int orderId = getIntent().getIntExtra("ORDER_ID", 0);
        double total = getIntent().getDoubleExtra("ORDER_TOTAL", 0);
        String name = getIntent().getStringExtra("CUSTOMER_NAME");
        String payment = getIntent().getStringExtra("PAYMENT_METHOD");

        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));

        ((TextView) findViewById(R.id.tv_success_order_id)).setText("#" + orderId);
        ((TextView) findViewById(R.id.tv_success_total)).setText(nf.format(total) + "đ");
        ((TextView) findViewById(R.id.tv_success_name)).setText(name);
        ((TextView) findViewById(R.id.tv_success_payment)).setText(payment);

        Button btnContinue = findViewById(R.id.btn_continue_shopping);
        btnContinue.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        Button btnViewOrders = findViewById(R.id.btn_view_orders);
        btnViewOrders.setOnClickListener(v -> {
            Intent intent = new Intent(this, OrderListActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}
