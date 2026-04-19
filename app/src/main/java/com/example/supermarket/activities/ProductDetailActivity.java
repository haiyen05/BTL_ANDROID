package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.supermarket.R;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Product;
import com.example.supermarket.repositories.StoreRepository;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    private Product product;
    private int quantity = 1;
    private TextView tvQty, tvTotalPrice, tvStock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        int productId = getIntent().getIntExtra("PRODUCT_ID", -1);
        List<Product> products = StoreRepository.getInstance(this).getProducts();
        for (Product p : products) {
            if (p.getId() == productId) {
                product = p;
                break;
            }
        }

        if (product == null) { finish(); return; }
        setupViews();
    }

    private void setupViews() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));

        setTitle(product.getName());
        ((ImageView) findViewById(R.id.iv_detail_image)).setImageResource(product.getImageResId());
        ((TextView) findViewById(R.id.tv_detail_name)).setText(product.getName());
        ((TextView) findViewById(R.id.tv_detail_category)).setText(product.getCategory());
        ((TextView) findViewById(R.id.tv_detail_price)).setText(nf.format(product.getPrice()) + "đ/" + product.getUnit());
        ((TextView) findViewById(R.id.tv_detail_description)).setText(product.getDescription());

        tvQty = findViewById(R.id.tv_detail_qty);
        tvTotalPrice = findViewById(R.id.tv_detail_total);
        tvStock = findViewById(R.id.tv_detail_stock);

        quantity = 1;
        updatePriceDisplay();

        findViewById(R.id.btn_detail_increase).setOnClickListener(v -> {
            if (quantity < product.getStock()) {
                quantity++;
                updatePriceDisplay();
            }
        });

        findViewById(R.id.btn_detail_decrease).setOnClickListener(v -> {
            if (quantity > 1) { quantity--; updatePriceDisplay(); }
        });

        Button btnAddToCart = findViewById(R.id.btn_detail_add_cart);
        btnAddToCart.setOnClickListener(v -> {
            CartManager cart = CartManager.getInstance();
            cart.updateQuantity(product, 0);
            for (int i = 0; i < quantity; i++) cart.addProduct(product);
            Toast.makeText(this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
        });

        Button btnBuyNow = findViewById(R.id.btn_detail_buy_now);
        btnBuyNow.setOnClickListener(v -> {
            CartManager cart = CartManager.getInstance();
            cart.updateQuantity(product, 0);
            for (int i = 0; i < quantity; i++) cart.addProduct(product);
            startActivity(new Intent(this, CartActivity.class));
        });
    }

    private void updatePriceDisplay() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        tvQty.setText(String.valueOf(quantity));
        tvTotalPrice.setText("Tổng: " + nf.format(product.getPrice() * quantity) + "đ");
        tvStock.setText("Tồn kho: " + product.getStock());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
