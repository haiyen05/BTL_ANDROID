package com.example.supermarket.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private int id;
    private int customerId;
    private List<CartItem> items;
    private String customerName;
    private String customerPhone;
    private String deliveryAddress;
    private String paymentMethod;
    private double subTotal;
    private double discountAmount;
    private String appliedPromoCode;
    private double totalAmount;
    private String status;
    private Date orderDate;
    private String note;

    public Order(int id, List<CartItem> items, String customerName, String customerPhone,
                 String deliveryAddress, String paymentMethod, double subTotal,
                 double discountAmount, String appliedPromoCode, double totalAmount, String note) {
        this(id, 0, items, customerName, customerPhone, deliveryAddress, paymentMethod, subTotal,
                discountAmount, appliedPromoCode, totalAmount, "Chờ xác nhận", new Date(), note);
    }

    public Order(int id, int customerId, List<CartItem> items, String customerName, String customerPhone,
                 String deliveryAddress, String paymentMethod, double subTotal,
                 double discountAmount, String appliedPromoCode, double totalAmount, String status, Date orderDate, String note) {
        this.id = id;
        this.customerId = customerId;
        this.items = new ArrayList<CartItem>();
        for (CartItem item : items) {
            this.items.add(new CartItem(item.getProduct(), item.getQuantity()));
        }
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.subTotal = subTotal;
        this.discountAmount = discountAmount;
        this.appliedPromoCode = appliedPromoCode == null ? "" : appliedPromoCode;
        this.totalAmount = totalAmount;
        this.status = status == null ? "Chờ xác nhận" : status;
        this.orderDate = orderDate == null ? new Date() : orderDate;
        this.note = note == null ? "" : note;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public List<CartItem> getItems() { return items; }
    public String getCustomerName() { return customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getSubTotal() { return subTotal; }
    public double getDiscountAmount() { return discountAmount; }
    public String getAppliedPromoCode() { return appliedPromoCode; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public Date getOrderDate() { return orderDate; }
    public String getNote() { return note; }
    public int getItemCount() { return items.size(); }

    public void setId(int id) { this.id = id; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setStatus(String status) { this.status = status; }
}
