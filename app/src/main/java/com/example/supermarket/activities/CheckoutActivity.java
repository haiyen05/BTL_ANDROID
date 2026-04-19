package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.adapters.PromoAdapter;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.Order;
import com.example.supermarket.models.PromoCode;
import com.example.supermarket.models.SessionManager;
import com.example.supermarket.repositories.StoreRepository;

import java.text.NumberFormat;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {
    private EditText etName, etPhone, etAddress, etNote, etPromo;
    private TextView tvOrderTotal, tvSubtotal, tvDiscount, tvPaymentMethod;
    private double appliedDiscount = 0;
    private String appliedPromoCode = "";
    private double subtotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);
        setContentView(R.layout.activity_checkout);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Xác nhận đơn hàng");
        }

        etName = findViewById(R.id.et_customer_name);
        etPhone = findViewById(R.id.et_customer_phone);
        etAddress = findViewById(R.id.et_delivery_address);
        etNote = findViewById(R.id.et_order_note);
        etPromo = findViewById(R.id.et_promo_code);
        tvSubtotal = findViewById(R.id.tv_checkout_subtotal);
        tvDiscount = findViewById(R.id.tv_checkout_discount);
        tvOrderTotal = findViewById(R.id.tv_checkout_total);
        tvPaymentMethod = findViewById(R.id.tv_payment_method);
        Button btnPlaceOrder = findViewById(R.id.btn_place_order);
        Button btnApplyPromo = findViewById(R.id.btn_apply_promo);

        Customer customer = SessionManager.getInstance().getCurrentCustomer();
        if (customer != null) {
            etName.setText(customer.getFullName());
            etPhone.setText(customer.getPhone());
            etAddress.setText(customer.getAddress());
        }

        subtotal = CartManager.getInstance().getTotalPrice();
        RecyclerView rvPromos = findViewById(R.id.rv_promos);
        rvPromos.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvPromos.setAdapter(new PromoAdapter(this, StoreRepository.getInstance(this).getPromoCodes(), subtotal, promoCode -> etPromo.setText(promoCode.getCode())));

        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        ((TextView) findViewById(R.id.tv_checkout_items_count)).setText(CartManager.getInstance().getCartCount() + " sản phẩm");
        tvSubtotal.setText(nf.format(subtotal) + "đ");
        tvDiscount.setText("0đ");
        tvOrderTotal.setText(nf.format(subtotal) + "đ");
        tvPaymentMethod.setText("Thanh toán khi nhận hàng (COD)");

        btnApplyPromo.setOnClickListener(v -> applyPromo());
        btnPlaceOrder.setOnClickListener(v -> placeOrder());
    }

    private void applyPromo() {
        String code = etPromo.getText().toString().trim();
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        if (code.isEmpty()) {
            Toast.makeText(this, "Nhập mã khuyến mãi", Toast.LENGTH_SHORT).show();
            return;
        }
        PromoCode promo = StoreRepository.getInstance(this).findPromoByCode(code);
        if (promo == null || !promo.isActive() || subtotal < promo.getMinOrderAmount()) {
            appliedDiscount = 0;
            appliedPromoCode = "";
            tvDiscount.setText("0đ");
            tvOrderTotal.setText(nf.format(subtotal) + "đ");
            Toast.makeText(this, "Mã không áp dụng được", Toast.LENGTH_SHORT).show();
            return;
        }
        appliedPromoCode = promo.getCode();
        appliedDiscount = subtotal * promo.getDiscountPercent() / 100.0;
        tvDiscount.setText("-" + nf.format(appliedDiscount) + "đ");
        tvOrderTotal.setText(nf.format(subtotal - appliedDiscount) + "đ");
        Toast.makeText(this, "Đã áp dụng mã " + promo.getCode(), Toast.LENGTH_SHORT).show();
    }

    private void placeOrder() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String note = etNote.getText().toString().trim();

        if (name.isEmpty()) { etName.setError("Vui lòng nhập tên"); etName.requestFocus(); return; }
        if (phone.isEmpty()) { etPhone.setError("Vui lòng nhập số điện thoại"); etPhone.requestFocus(); return; }
        if (address.isEmpty()) { etAddress.setError("Vui lòng nhập địa chỉ giao hàng"); etAddress.requestFocus(); return; }

        Order order = CartManager.getInstance().placeOrder(this, name, phone, address, "Thanh toán khi nhận hàng", note, appliedPromoCode, appliedDiscount);

        Intent intent = new Intent(this, OrderSuccessActivity.class);
        intent.putExtra("ORDER_ID", order.getId());
        intent.putExtra("ORDER_TOTAL", order.getTotalAmount());
        intent.putExtra("CUSTOMER_NAME", name);
        intent.putExtra("PAYMENT_METHOD", order.getPaymentMethod());
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
