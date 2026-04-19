package com.example.supermarket.models;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.supermarket.data.AppDbHelper;

public class SessionManager {
    private static final String PREF = "lyn_session";
    private static final String KEY_CUSTOMER_ID = "customer_id";
    private static final String KEY_ADMIN = "admin";
    private static SessionManager instance;
    private Customer currentCustomer;
    private boolean adminLoggedIn;

    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) instance = new SessionManager();
        return instance;
    }

    public void restore(Context context) {
        SharedPreferences sp = context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE);
        adminLoggedIn = sp.getBoolean(KEY_ADMIN, false);
        int customerId = sp.getInt(KEY_CUSTOMER_ID, -1);
        if (customerId != -1) {
            for (Customer c : AppDbHelper.getInstance(context).getCustomers()) {
                if (c.getId() == customerId) {
                    currentCustomer = c;
                    break;
                }
            }
        }
    }

    public void loginCustomer(Context context, Customer customer) {
        currentCustomer = customer;
        adminLoggedIn = false;
        context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                .putInt(KEY_CUSTOMER_ID, customer.getId())
                .putBoolean(KEY_ADMIN, false)
                .apply();
    }

    public void loginAdmin(Context context) {
        currentCustomer = null;
        adminLoggedIn = true;
        context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                .remove(KEY_CUSTOMER_ID)
                .putBoolean(KEY_ADMIN, true)
                .apply();
    }

    public void logout(Context context) {
        currentCustomer = null;
        adminLoggedIn = false;
        context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().clear().apply();
    }

    public Customer getCurrentCustomer() { return currentCustomer; }
    public boolean isCustomerLoggedIn() { return currentCustomer != null; }
    public boolean isAdminLoggedIn() { return adminLoggedIn; }
}
