package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.adapters.CartAdapter;
import com.example.supermarket.models.CartManager;

import java.text.NumberFormat;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCart;
    private CartAdapter cartAdapter;
    private TextView tvTotal, tvEmptyCart, tvItemCount;
    private Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Giỏ hàng");
        }

        rvCart = findViewById(R.id.rv_cart);
        tvTotal = findViewById(R.id.tv_cart_total);
        tvEmptyCart = findViewById(R.id.tv_empty_cart);
        tvItemCount = findViewById(R.id.tv_cart_item_count);
        btnCheckout = findViewById(R.id.btn_checkout);

        setupCart();

        btnCheckout.setOnClickListener(v -> {
            if (!CartManager.getInstance().getCartItems().isEmpty()) {
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupCart();
    }

    private void setupCart() {
        CartManager cart = CartManager.getInstance();
        cartAdapter = new CartAdapter(this, cart.getCartItems(), this::updateSummary);
        rvCart.setLayoutManager(new LinearLayoutManager(this));
        rvCart.setAdapter(cartAdapter);
        updateSummary();
    }

    private void updateSummary() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        CartManager cart = CartManager.getInstance();

        if (cart.getCartItems().isEmpty()) {
            tvEmptyCart.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);
            btnCheckout.setEnabled(false);
            tvTotal.setText("0đ");
            tvItemCount.setText("Giỏ hàng trống");
        } else {
            tvEmptyCart.setVisibility(View.GONE);
            rvCart.setVisibility(View.VISIBLE);
            btnCheckout.setEnabled(true);
            tvTotal.setText(nf.format(cart.getTotalPrice()) + "đ");
            tvItemCount.setText(cart.getCartCount() + " sản phẩm");
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
