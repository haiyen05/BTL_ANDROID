package com.example.supermarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.adapters.ProductAdapter;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.Product;
import com.example.supermarket.models.SessionManager;
import com.example.supermarket.repositories.StoreRepository;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvProducts;
    private ProductAdapter productAdapter;
    private List<Product> allProducts = new ArrayList<>();
    private List<Product> filteredProducts = new ArrayList<>();
    private EditText etSearch;
    private TextView tvWelcome;
    private Spinner spinnerCategory;
    private List<String> categories = new ArrayList<>();

    private String currentCategory = "Tất cả";
    private String currentSearch = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.getInstance().restore(this);

        if (!SessionManager.getInstance().isCustomerLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        initViews();
        updateWelcome();
        setupProducts();
        setupCategories();
        setupSearch();
        setupBottomNav();

        filterProducts();
    }

    @Override
    protected void onResume() {
        super.onResume();
        SessionManager.getInstance().restore(this);
        updateWelcome();
        reloadProducts();
        reloadCategories();
        filterProducts();
    }

    private void initViews() {
        rvProducts = findViewById(R.id.rv_products);
        spinnerCategory = findViewById(R.id.spinner_category);
        etSearch = findViewById(R.id.et_search);
        tvWelcome = findViewById(R.id.tv_welcome);
    }

    private void updateWelcome() {
        Customer customer = SessionManager.getInstance().getCurrentCustomer();
        if (customer != null) {
            tvWelcome.setText("Xin chào, " + customer.getFullName());
        } else {
            tvWelcome.setText("Xin chào");
        }
    }

    private void setupProducts() {
        allProducts = new ArrayList<>(StoreRepository.getInstance(this).getProducts());
        filteredProducts = new ArrayList<>();

        productAdapter = new ProductAdapter(
                this,
                filteredProducts,
                () -> {
                    reloadProducts();
                    reloadCategories();
                    filterProducts();
                },
                product -> {
                    Intent intent = new Intent(MainActivity.this, ProductDetailActivity.class);
                    intent.putExtra("PRODUCT_ID", product.getId());
                    startActivity(intent);
                }
        );

        rvProducts.setLayoutManager(new GridLayoutManager(this, 2));
        rvProducts.setAdapter(productAdapter);
    }

    private void reloadProducts() {
        allProducts.clear();
        allProducts.addAll(StoreRepository.getInstance(this).getProducts());
    }

    private void setupCategories() {
        reloadCategories();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position >= 0 && position < categories.size()) {
                    currentCategory = categories.get(position);
                } else {
                    currentCategory = "Tất cả";
                }
                filterProducts();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                currentCategory = "Tất cả";
                filterProducts();
            }
        });
    }

    private void reloadCategories() {
        List<String> dbCategories = StoreRepository.getInstance(this).getCategories();
        categories.clear();

        if (dbCategories == null || dbCategories.isEmpty()) {
            categories.add("Tất cả");
        } else {
            categories.addAll(dbCategories);
            if (!categories.contains("Tất cả")) {
                categories.add(0, "Tất cả");
            }
        }

        if (spinnerCategory.getAdapter() instanceof ArrayAdapter) {
            ((ArrayAdapter<?>) spinnerCategory.getAdapter()).notifyDataSetChanged();
            int selectedIndex = categories.indexOf(currentCategory);
            spinnerCategory.setSelection(selectedIndex >= 0 ? selectedIndex : 0, false);
        }
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearch = s == null ? "" : s.toString().trim();
                filterProducts();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void filterProducts() {
        if (allProducts == null || productAdapter == null) return;

        filteredProducts.clear();

        String normalizedKeyword = normalizeText(currentSearch);
        String normalizedCurrentCategory = normalizeText(currentCategory);
        boolean hasKeyword = !normalizedKeyword.isEmpty();

        for (Product product : allProducts) {
            String productName = normalizeText(product.getName());
            String productCategory = normalizeText(product.getCategory());

            boolean matchCategory = normalizedCurrentCategory.equals("tat ca")
                    || productCategory.equals(normalizedCurrentCategory);

            boolean matchSearch = !hasKeyword || productName.contains(normalizedKeyword);

            if (matchCategory && matchSearch) {
                filteredProducts.add(product);
            }
        }

        productAdapter.notifyDataSetChanged();
    }

    private String normalizeText(String input) {
        if (input == null) return "";

        String text = input.trim().toLowerCase(Locale.ROOT);
        text = Normalizer.normalize(text, Normalizer.Form.NFD);
        text = text.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        text = text.replace("đ", "d");

        return text;
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_cart) {
                startActivity(new Intent(MainActivity.this, CartActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(MainActivity.this, OrderListActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                return true;
            }

            return false;
        });
    }
}
