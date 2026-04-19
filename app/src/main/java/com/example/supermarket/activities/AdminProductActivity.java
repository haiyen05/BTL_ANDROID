package com.example.supermarket.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.adapters.AdminProductAdapter;
import com.example.supermarket.models.Product;
import com.example.supermarket.repositories.StoreRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AdminProductActivity extends AppCompatActivity {
    private AdminProductAdapter adapter;
    private List<Product> products;
    private final LinkedHashMap<String, Integer> imageOptionMap = createImageOptions();
    private final List<String> imageOptions = new ArrayList<String>(imageOptionMap.keySet());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("Quản lý sản phẩm");
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        RecyclerView recyclerView = findViewById(R.id.recycler_admin);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        products = StoreRepository.getInstance(this).getProducts();
        adapter = new AdminProductAdapter(this, products, this::showEditDialog, this::deleteProduct);
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fab_add_admin);
        fab.setOnClickListener(v -> showAddDialog());
    }

    private LinkedHashMap<String, Integer> createImageOptions() {
        LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
        map.put("ca_chua_bi", R.drawable.ca_chua_bi);
        map.put("rau_muong", R.drawable.rau_muong);
        map.put("khoai_tay", R.drawable.khoai_tay);
        map.put("bap_cai", R.drawable.bap_cai);
        map.put("thit_heo_ba_chi", R.drawable.thit_heo_ba_chi);
        map.put("thit_ga_ta", R.drawable.thit_ga_ta);
        map.put("ca_thu", R.drawable.ca_thu);
        map.put("nuoc_suoi_lavie", R.drawable.nuoc_suoi_lavie);
        map.put("sua_th_true_milk", R.drawable.sua_th_true_milk);
        map.put("nuoc_ngot_pepsi", R.drawable.nuoc_ngot_pepsi);
        map.put("banh_oreo", R.drawable.banh_oreo);
        map.put("snack_pringles", R.drawable.snack_pringles);
        map.put("nuoc_mam_phu_quoc", R.drawable.nuoc_mam_phu_quoc);
        map.put("dau_an_neptune", R.drawable.dau_an_neptune);
        map.put("noi_com_dien_mini", R.drawable.noi_com_dien_mini);
        map.put("chao_chong_dinh", R.drawable.chao_chong_dinh);
        map.put("binh_dun_sieu_tocc", R.drawable.binh_dun_sieu_tocc);
        map.put("aquafina", R.drawable.aquafina);
        map.put("seven_up", R.drawable.seven_up);
        map.put("tra_xanh_c2", R.drawable.tra_xanh_c2);
        return map;
    }

    private int imageNameToRes(String name) {
        Integer res = imageOptionMap.get(name);
        if (res != null) return res;
        return R.drawable.ca_chua_bi;
    }

    private String resToImageName(int res) {
        for (Map.Entry<String, Integer> entry : imageOptionMap.entrySet()) {
            if (entry.getValue() == res) return entry.getKey();
        }
        return imageOptions.get(0);
    }

    private void bindImageSpinner(View view, int selectedRes) {
        Spinner spinner = view.findViewById(R.id.spinner_product_image);
        ImageView preview = view.findViewById(R.id.iv_product_preview);
        spinner.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, imageOptions));
        int selectedIndex = imageOptions.indexOf(resToImageName(selectedRes));
        spinner.setSelection(selectedIndex >= 0 ? selectedIndex : 0);
        preview.setImageResource(imageNameToRes((String) spinner.getSelectedItem()));
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) { preview.setImageResource(imageNameToRes(imageOptions.get(position))); }
            @Override public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void showAddDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_product_form, null, false);
        EditText etName = view.findViewById(R.id.et_product_name);
        EditText etCategory = view.findViewById(R.id.et_product_category);
        EditText etPrice = view.findViewById(R.id.et_product_price);
        EditText etUnit = view.findViewById(R.id.et_product_unit);
        EditText etStock = view.findViewById(R.id.et_product_stock);
        EditText etDesc = view.findViewById(R.id.et_product_desc);
        Spinner spinner = view.findViewById(R.id.spinner_product_image);
        bindImageSpinner(view, R.drawable.ca_chua_bi);

        new AlertDialog.Builder(this)
                .setTitle("Thêm sản phẩm")
                .setView(view)
                .setPositiveButton("Lưu", (d, w) -> {
                    Product product = new Product(0,
                            etName.getText().toString().trim(),
                            etCategory.getText().toString().trim(),
                            Double.parseDouble(etPrice.getText().toString().trim()),
                            etUnit.getText().toString().trim(),
                            imageNameToRes(spinner.getSelectedItem().toString()),
                            etDesc.getText().toString().trim(),
                            Integer.parseInt(etStock.getText().toString().trim()));
                    StoreRepository.getInstance(this).addProduct(product);
                    products.clear();
                    products.addAll(StoreRepository.getInstance(this).getProducts());
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void showEditDialog(Product product) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_product_form, null, false);
        EditText etName = view.findViewById(R.id.et_product_name);
        EditText etCategory = view.findViewById(R.id.et_product_category);
        EditText etPrice = view.findViewById(R.id.et_product_price);
        EditText etUnit = view.findViewById(R.id.et_product_unit);
        EditText etStock = view.findViewById(R.id.et_product_stock);
        EditText etDesc = view.findViewById(R.id.et_product_desc);
        Spinner spinner = view.findViewById(R.id.spinner_product_image);
        etName.setText(product.getName());
        etCategory.setText(product.getCategory());
        etPrice.setText(String.valueOf((int) product.getPrice()));
        etUnit.setText(product.getUnit());
        etStock.setText(String.valueOf(product.getStock()));
        etDesc.setText(product.getDescription());
        bindImageSpinner(view, product.getImageResId());

        new AlertDialog.Builder(this)
                .setTitle("Sửa sản phẩm")
                .setView(view)
                .setPositiveButton("Cập nhật", (d, w) -> {
                    product.setName(etName.getText().toString().trim());
                    product.setCategory(etCategory.getText().toString().trim());
                    product.setPrice(Double.parseDouble(etPrice.getText().toString().trim()));
                    product.setUnit(etUnit.getText().toString().trim());
                    product.setStock(Integer.parseInt(etStock.getText().toString().trim()));
                    product.setDescription(etDesc.getText().toString().trim());
                    product.setImageResId(imageNameToRes(spinner.getSelectedItem().toString()));
                    StoreRepository.getInstance(this).updateProduct(product);
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void deleteProduct(Product product) {
        StoreRepository.getInstance(this).deleteProduct(product.getId());
        products.clear();
        products.addAll(StoreRepository.getInstance(this).getProducts());
        adapter.notifyDataSetChanged();
        Toast.makeText(this, "Đã xóa sản phẩm", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
