package com.example.supermarket.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.supermarket.R;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.SessionManager;
import com.example.supermarket.repositories.StoreRepository;

public class RegisterActivity extends AppCompatActivity {

    // Tạo label "Tên field *" với dấu * màu đỏ
    private SpannableString makeRequiredLabel(String label) {
        String full = label + " *";
        SpannableString ss = new SpannableString(full);
        ss.setSpan(
            new ForegroundColorSpan(Color.parseColor("#E53935")),
            full.length() - 1, full.length(),
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        return ss;
    }

    // Tạo chú thích "* : Không được bỏ trống" với * màu đỏ
    private SpannableString makeRequiredNote() {
        String full = "*: Không được bỏ trống";
        SpannableString ss = new SpannableString(full);
        ss.setSpan(
            new ForegroundColorSpan(Color.parseColor("#E53935")),
            0, 1,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        return ss;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Đăng ký tài khoản");
        }

        // Gắn label có dấu * đỏ
        ((TextView) findViewById(R.id.lbl_name)).setText(makeRequiredLabel("Họ tên"));
        ((TextView) findViewById(R.id.lbl_phone)).setText(makeRequiredLabel("Số điện thoại"));
        ((TextView) findViewById(R.id.lbl_email)).setText("Email");
        ((TextView) findViewById(R.id.lbl_address)).setText(makeRequiredLabel("Địa chỉ"));
        ((TextView) findViewById(R.id.lbl_password)).setText(makeRequiredLabel("Mật khẩu"));
        ((TextView) findViewById(R.id.lbl_required_note)).setText(makeRequiredNote());

        final EditText etName     = findViewById(R.id.et_register_name);
        final EditText etPhone    = findViewById(R.id.et_register_phone);
        final EditText etEmail    = findViewById(R.id.et_register_email);
        final EditText etAddress  = findViewById(R.id.et_register_address);
        final EditText etPassword = findViewById(R.id.et_register_password);
        Button btnRegister        = findViewById(R.id.btn_register);

        btnRegister.setOnClickListener(v -> {
            String name     = etName.getText().toString().trim();
            String phone    = etPhone.getText().toString().trim();
            String email    = etEmail.getText().toString().trim();
            String address  = etAddress.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            StoreRepository repo = StoreRepository.getInstance(this);

            // Reset lỗi cũ
            etName.setError(null);
            etPhone.setError(null);
            etEmail.setError(null);
            etAddress.setError(null);
            etPassword.setError(null);

            if (name.isEmpty()) {
                etName.setError("Vui lòng nhập họ tên");
                etName.requestFocus();
                return;
            }
            if (name.length() < 6) {
                etName.setError("Họ tên phải có ít nhất 6 ký tự");
                etName.requestFocus();
                return;
            }
            if (phone.isEmpty()) {
                etPhone.setError("Vui lòng nhập số điện thoại");
                etPhone.requestFocus();
                return;
            }
            if (!phone.matches("^0\\d{9}$")) {
                etPhone.setError("Số điện thoại phải có 10 số và bắt đầu bằng số 0");
                etPhone.requestFocus();
                return;
            }
            if (!email.isEmpty() && !email.matches("^[\\w._%+\\-]+@gmail\\.com$")) {
                etEmail.setError("Email phải có đuôi @gmail.com");
                etEmail.requestFocus();
                return;
            }
            if (address.isEmpty()) {
                etAddress.setError("Vui lòng nhập địa chỉ");
                etAddress.requestFocus();
                return;
            }
            if (password.isEmpty()) {
                etPassword.setError("Vui lòng nhập mật khẩu");
                etPassword.requestFocus();
                return;
            }
            if (password.length() < 6) {
                etPassword.setError("Mật khẩu phải có ít nhất 6 ký tự");
                etPassword.requestFocus();
                return;
            }
            if (repo.phoneExists(phone)) {
                etPhone.setError("Số điện thoại đã tồn tại");
                etPhone.requestFocus();
                return;
            }

            Customer customer = repo.registerCustomer(name, phone, email, address, password);
            SessionManager.getInstance().loginCustomer(this, customer);
            startActivity(new Intent(this, MainActivity.class));
            finishAffinity();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
