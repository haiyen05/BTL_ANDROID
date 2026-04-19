package com.example.supermarket.models;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private String unit;
    private int imageResId;
    private String description;
    private int stock;

    public Product(int id, String name, String category, double price, String unit, int imageResId, String description) {
        this(id, name, category, price, unit, imageResId, description, 20);
    }

    public Product(int id, String name, String category, double price, String unit, int imageResId, String description, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.unit = unit;
        this.imageResId = imageResId;
        this.description = description;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getUnit() { return unit; }
    public int getImageResId() { return imageResId; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
    public void setDescription(String description) { this.description = description; }
    public void setStock(int stock) { this.stock = stock; }
}
