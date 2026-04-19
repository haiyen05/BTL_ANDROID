package com.example.supermarket.repositories;

import android.content.Context;

import com.example.supermarket.data.AppDbHelper;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.Product;
import com.example.supermarket.models.PromoCode;

import java.util.List;

public class StoreRepository {
    private static StoreRepository instance;
    private AppDbHelper db;

    private StoreRepository(Context context) {
        db = AppDbHelper.getInstance(context);
    }

    public static synchronized StoreRepository getInstance(Context context) {
        if (instance == null) {
            instance = new StoreRepository(context.getApplicationContext());
        }
        return instance;
    }

    public List<Product> getProducts() { return db.getProducts(); }
    public List<Customer> getCustomers() { return db.getCustomers(); }
    public List<PromoCode> getPromoCodes() { return db.getPromoCodes(); }
    public List<String> getCategories() { return db.getCategories(); }

    public Customer loginCustomer(String phone, String password) { return db.loginCustomer(phone, password); }
    public Customer findCustomerByPhone(String phone) { return db.findCustomerByPhone(phone); }
    public boolean phoneExists(String phone) { return db.phoneExists(phone); }
    public Customer registerCustomer(String fullName, String phone, String email, String address, String password) { return db.registerCustomer(fullName, phone, email, address, password); }
    public void updateCustomer(Customer customer) { db.updateCustomer(customer); }
    public void setCustomerActive(int customerId, boolean active) { db.setCustomerActive(customerId, active); }
    public long addProduct(Product product) { return db.addProduct(product); }
    public void updateProduct(Product product) { db.updateProduct(product); }
    public void deleteProduct(int productId) { db.deleteProduct(productId); }
    public PromoCode findPromoByCode(String code) { return db.findPromoByCode(code); }
}
