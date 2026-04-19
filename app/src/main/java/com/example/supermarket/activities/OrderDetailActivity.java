package com.example.supermarket.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.supermarket.R;
import com.example.supermarket.models.CartItem;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Order;
import com.example.supermarket.models.SessionManager;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrderDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);
        setContentView(R.layout.activity_order_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Chi tiết đơn hàng");
        }

        int orderIndex = getIntent().getIntExtra("ORDER_INDEX", 0);
        List<Order> orders = CartManager.getInstance().getOrders(this);
        if (orderIndex < 0 || orderIndex >= orders.size()) { finish(); return; }

        Order order = orders.get(orderIndex);
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

        ((TextView) findViewById(R.id.tv_detail_order_id)).setText("Đơn hàng #" + order.getId());
        ((TextView) findViewById(R.id.tv_detail_order_date)).setText(sdf.format(order.getOrderDate()));
        ((TextView) findViewById(R.id.tv_detail_order_status)).setText(order.getStatus());
        ((TextView) findViewById(R.id.tv_detail_customer_name)).setText(order.getCustomerName());
        ((TextView) findViewById(R.id.tv_detail_customer_phone)).setText(order.getCustomerPhone());
        ((TextView) findViewById(R.id.tv_detail_address)).setText(order.getDeliveryAddress());
        ((TextView) findViewById(R.id.tv_detail_payment)).setText(order.getPaymentMethod());
        ((TextView) findViewById(R.id.tv_detail_subtotal)).setText("Tạm tính: " + nf.format(order.getSubTotal()) + "đ");
        ((TextView) findViewById(R.id.tv_detail_discount)).setText("Giảm giá: -" + nf.format(order.getDiscountAmount()) + "đ");
        ((TextView) findViewById(R.id.tv_detail_promo)).setText("Mã khuyến mãi: " + (order.getAppliedPromoCode().isEmpty() ? "Không áp dụng" : order.getAppliedPromoCode()));
        ((TextView) findViewById(R.id.tv_detail_order_total)).setText("Tổng cộng: " + nf.format(order.getTotalAmount()) + "đ");

        LinearLayout itemsContainer = findViewById(R.id.layout_order_items);
        itemsContainer.removeAllViews();
        for (CartItem item : order.getItems()) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, 0, 0, 16);

            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(120, 120));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageResource(item.getProduct().getImageResId());
            row.addView(imageView);

            LinearLayout textWrap = new LinearLayout(this);
            textWrap.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams textLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            textLp.leftMargin = 18;
            textWrap.setLayoutParams(textLp);

            TextView tvName = new TextView(this);
            tvName.setText(item.getProduct().getName());
            tvName.setTextSize(14);
            tvName.setTypeface(null, android.graphics.Typeface.BOLD);
            TextView tvQty = new TextView(this);
            tvQty.setText("Số lượng: " + item.getQuantity());
            TextView tvPrice = new TextView(this);
            tvPrice.setText("Đơn giá: " + nf.format(item.getProduct().getPrice()) + "đ");
            TextView tvLine = new TextView(this);
            tvLine.setText("Thành tiền: " + nf.format(item.getTotalPrice()) + "đ");

            textWrap.addView(tvName);
            textWrap.addView(tvQty);
            textWrap.addView(tvPrice);
            textWrap.addView(tvLine);
            row.addView(textWrap);
            itemsContainer.addView(row);
        }

        String note = order.getNote();
        ((TextView) findViewById(R.id.tv_detail_note)).setText(note.isEmpty() ? "Không có ghi chú" : note);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
