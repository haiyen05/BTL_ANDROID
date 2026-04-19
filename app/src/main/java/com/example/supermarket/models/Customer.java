package com.example.supermarket.models;

public class Customer {
    private int id;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private String password;
    private boolean active;

    public Customer(int id, String fullName, String phone, String email, String address, String password) {
        this(id, fullName, phone, email, address, password, true);
    }

    public Customer(int id, String fullName, String phone, String email, String address, String password, boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.password = password;
        this.active = active;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getPassword() { return password; }
    public boolean isActive() { return active; }

    public void setId(int id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setPassword(String password) { this.password = password; }
    public void setActive(boolean active) { this.active = active; }
}
