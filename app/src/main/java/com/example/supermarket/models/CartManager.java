package com.example.supermarket.models;

import android.content.Context;

import com.example.supermarket.data.AppDbHelper;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<CartItem>();
    }

    public static CartManager getInstance() {
        if (instance == null) instance = new CartManager();
        return instance;
    }

    public void addProduct(Product product) {
        if (product.getStock() <= getQuantityInCart(product)) return;
        for (CartItem item : cartItems) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }
        cartItems.add(new CartItem(product, 1));
    }

    public void removeProduct(Product product) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getProduct().getId() == product.getId()) {
                cartItems.remove(i);
                return;
            }
        }
    }

    public void updateQuantity(Product product, int quantity) {
        if (quantity <= 0) {
            removeProduct(product);
            return;
        }
        if (quantity > product.getStock()) quantity = product.getStock();
        for (CartItem item : cartItems) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    public List<CartItem> getCartItems() { return cartItems; }

    public int getCartCount() {
        int total = 0;
        for (CartItem item : cartItems) total += item.getQuantity();
        return total;
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) total += item.getTotalPrice();
        return total;
    }

    public void clearCart() { cartItems.clear(); }

    public Order placeOrder(Context context, String name, String phone, String address, String payment, String note,
                            String promoCode, double discountAmount) {
        double subTotal = getTotalPrice();
        double total = Math.max(0, subTotal - discountAmount);
        Customer customer = SessionManager.getInstance().getCurrentCustomer();
        int customerId = customer == null ? 0 : customer.getId();
        Order order = new Order(0, customerId, cartItems, name, phone, address, payment, subTotal,
                discountAmount, promoCode, total, "Chờ xác nhận", new java.util.Date(), note);
        AppDbHelper.getInstance(context).insertOrder(order);
        clearCart();
        return order;
    }

    public List<Order> getOrders(Context context) {
        SessionManager session = SessionManager.getInstance();
        return AppDbHelper.getInstance(context).getOrders(session.isAdminLoggedIn(), session.getCurrentCustomer() == null ? 0 : session.getCurrentCustomer().getId());
    }

    public boolean isInCart(Product product) {
        for (CartItem item : cartItems) if (item.getProduct().getId() == product.getId()) return true;
        return false;
    }

    public int getQuantityInCart(Product product) {
        for (CartItem item : cartItems) if (item.getProduct().getId() == product.getId()) return item.getQuantity();
        return 0;
    }

    public void logoutCleanup() { clearCart(); }
}
