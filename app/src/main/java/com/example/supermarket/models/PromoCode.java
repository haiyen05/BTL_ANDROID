package com.example.supermarket.models;

public class PromoCode {
    private String code;
    private String description;
    private double discountPercent;
    private double minOrderAmount;
    private boolean active;

    public PromoCode(String code, String description, double discountPercent, double minOrderAmount, boolean active) {
        this.code = code;
        this.description = description;
        this.discountPercent = discountPercent;
        this.minOrderAmount = minOrderAmount;
        this.active = active;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }
    public double getDiscountPercent() { return discountPercent; }
    public double getMinOrderAmount() { return minOrderAmount; }
    public boolean isActive() { return active; }

    public void setCode(String code) { this.code = code; }
    public void setDescription(String description) { this.description = description; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public void setMinOrderAmount(double minOrderAmount) { this.minOrderAmount = minOrderAmount; }
    public void setActive(boolean active) { this.active = active; }
}
