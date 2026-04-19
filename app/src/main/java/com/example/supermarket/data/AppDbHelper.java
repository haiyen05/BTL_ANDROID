package com.example.supermarket.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.supermarket.R;
import com.example.supermarket.models.CartItem;
import com.example.supermarket.models.Customer;
import com.example.supermarket.models.Order;
import com.example.supermarket.models.Product;
import com.example.supermarket.models.PromoCode;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AppDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "lyn_mart.db";
    private static final int DB_VERSION = 9;
    private static AppDbHelper instance;

    public static synchronized AppDbHelper getInstance(Context context) {
        if (instance == null) {
            instance = new AppDbHelper(context.getApplicationContext());
        }
        return instance;
    }

    private AppDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE customers (id INTEGER PRIMARY KEY AUTOINCREMENT, full_name TEXT NOT NULL, phone TEXT NOT NULL UNIQUE, email TEXT, address TEXT, password TEXT NOT NULL, active INTEGER NOT NULL DEFAULT 1)");
        db.execSQL("CREATE TABLE products (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, category TEXT NOT NULL, price REAL NOT NULL, unit TEXT NOT NULL, image_res_id INTEGER NOT NULL, description TEXT, stock INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE TABLE promos (code TEXT PRIMARY KEY, description TEXT, discount_percent REAL NOT NULL, min_order_amount REAL NOT NULL, active INTEGER NOT NULL DEFAULT 1)");
        db.execSQL("CREATE TABLE orders (id INTEGER PRIMARY KEY AUTOINCREMENT, customer_id INTEGER, customer_name TEXT NOT NULL, customer_phone TEXT NOT NULL, delivery_address TEXT NOT NULL, payment_method TEXT NOT NULL, sub_total REAL NOT NULL, discount_amount REAL NOT NULL, applied_promo_code TEXT, total_amount REAL NOT NULL, status TEXT NOT NULL, note TEXT, order_date INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE order_items (id INTEGER PRIMARY KEY AUTOINCREMENT, order_id INTEGER NOT NULL, product_id INTEGER, product_name TEXT NOT NULL, product_price REAL NOT NULL, product_unit TEXT NOT NULL, product_image_res_id INTEGER NOT NULL, quantity INTEGER NOT NULL)");
        seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS order_items");
        db.execSQL("DROP TABLE IF EXISTS orders");
        db.execSQL("DROP TABLE IF EXISTS promos");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS customers");
        onCreate(db);
    }

    private void seed(SQLiteDatabase db) {
        insertCustomer(db, "Nguyễn Khách Hàng", "0901234567", "khach@gmail.com", "Hà Nội", "123456", 1);
        insertCustomer(db, "Tài khoản bị khóa", "0900000000", "lock@gmail.com", "Hồ Chí Minh", "123456", 0);

        insertProduct(db, "Cà chua bi", "Rau củ quả", 25000, "kg", R.drawable.ca_chua_bi, "Cà chua bi tươi ngon, nhập từ Đà Lạt", 25);
        insertProduct(db, "Rau muống", "Rau củ quả", 12000, "bó", R.drawable.rau_muong, "Rau muống sạch, tươi xanh", 18);
        insertProduct(db, "Khoai tây", "Rau củ quả", 30000, "kg", R.drawable.khoai_tay, "Khoai tây Đà Lạt, chắc bột", 16);
        insertProduct(db, "Bắp cải", "Rau củ quả", 20000, "cái", R.drawable.bap_cai, "Bắp cải cuộn chặt, tươi ngon", 12);

        insertProduct(db, "Thịt heo ba chỉ", "Thịt cá", 120000, "kg", R.drawable.thit_heo_ba_chi, "Thịt heo ba chỉ tươi, tỷ lệ nạc mỡ đều", 8);
        insertProduct(db, "Thịt gà ta", "Thịt cá", 95000, "kg", R.drawable.thit_ga_ta, "Gà ta thả vườn, thịt chắc ngọt", 11);
        insertProduct(db, "Cá thu", "Thịt cá", 150000, "kg", R.drawable.ca_thu, "Cá thu tươi, nhiều thịt", 7);

        insertProduct(db, "Nước suối Lavie", "Đồ uống", 8000, "chai", R.drawable.nuoc_suoi_lavie, "Nước khoáng thiên nhiên Lavie 500ml", 40);
        insertProduct(db, "Sữa TH True Milk", "Đồ uống", 35000, "hộp", R.drawable.sua_th_true_milk, "Sữa tươi TH True Milk 1 lít", 22);
        insertProduct(db, "Nước ngọt Pepsi", "Đồ uống", 12000, "lon", R.drawable.nuoc_ngot_pepsi, "Nước ngọt có ga Pepsi 330ml", 30);
        insertProduct(db, "Aquafina", "Đồ uống", 7000, "chai", R.drawable.aquafina, "Nước tinh khiết Aquafina", 35);
        insertProduct(db, "7Up", "Đồ uống", 12000, "lon", R.drawable.seven_up, "Nước ngọt 7Up", 22);
        insertProduct(db, "Trà xanh C2", "Đồ uống", 10000, "chai", R.drawable.tra_xanh_c2, "Trà xanh đóng chai", 18);

        insertProduct(db, "Bánh Oreo", "Đồ khô", 22000, "gói", R.drawable.banh_oreo, "Bánh quy Oreo nhân kem vani", 28);
        insertProduct(db, "Snack Pringles", "Đồ khô", 55000, "hộp", R.drawable.snack_pringles, "Snack khoai tây Pringles vị phô mai", 19);

        insertProduct(db, "Nước mắm Phú Quốc", "Gia vị", 45000, "chai", R.drawable.nuoc_mam_phu_quoc, "Nước mắm Phú Quốc 40 độ đạm", 17);
        insertProduct(db, "Dầu ăn Neptune", "Gia vị", 68000, "chai", R.drawable.dau_an_neptune, "Dầu ăn tinh luyện Neptune 1 lít", 14);

        insertProduct(db, "Nồi cơm điện mini", "Đồ gia dụng", 450000, "cái", R.drawable.noi_com_dien_mini, "Nồi cơm điện nhỏ gọn", 6);
        insertProduct(db, "Chảo chống dính", "Đồ gia dụng", 180000, "cái", R.drawable.chao_chong_dinh, "Chảo phủ chống dính", 10);
        insertProduct(db, "Bình đun siêu tốc", "Đồ gia dụng", 220000, "cái", R.drawable.binh_dun_sieu_tocc, "Bình đun nước siêu tốc", 5);

        insertPromo(db, "LYN10", "Giảm 10% cho đơn từ 100.000đ", 10, 100000, 1);
        insertPromo(db, "LYN20", "Giảm 20% cho đơn từ 300.000đ", 20, 300000, 1);
        insertPromo(db, "VIP30", "Giảm 30% cho đơn từ 500.000đ", 30, 500000, 1);
    }

    private long insertCustomer(SQLiteDatabase db, String fullName, String phone, String email, String address, String password, int active) {
        ContentValues cv = new ContentValues();
        cv.put("full_name", fullName);
        cv.put("phone", phone);
        cv.put("email", email);
        cv.put("address", address);
        cv.put("password", password);
        cv.put("active", active);
        return db.insert("customers", null, cv);
    }

    private long insertProduct(SQLiteDatabase db, String name, String category, double price, String unit, int imageResId, String description, int stock) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("category", category);
        cv.put("price", price);
        cv.put("unit", unit);
        cv.put("image_res_id", imageResId);
        cv.put("description", description);
        cv.put("stock", stock);
        return db.insert("products", null, cv);
    }

    private long insertPromo(SQLiteDatabase db, String code, String description, double discountPercent, double minOrderAmount, int active) {
        ContentValues cv = new ContentValues();
        cv.put("code", code);
        cv.put("description", description);
        cv.put("discount_percent", discountPercent);
        cv.put("min_order_amount", minOrderAmount);
        cv.put("active", active);
        return db.insert("promos", null, cv);
    }

    public Customer loginCustomer(String phone, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM customers WHERE phone=? AND password=? LIMIT 1", new String[]{phone, password});
        try {
            if (c.moveToFirst()) return mapCustomer(c);
            return null;
        } finally { c.close(); }
    }

    public Customer findCustomerByPhone(String phone) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM customers WHERE phone=? LIMIT 1", new String[]{phone});
        try {
            if (c.moveToFirst()) return mapCustomer(c);
            return null;
        } finally { c.close(); }
    }

    public boolean phoneExists(String phone) { return findCustomerByPhone(phone) != null; }

    public Customer registerCustomer(String fullName, String phone, String email, String address, String password) {
        SQLiteDatabase db = getWritableDatabase();
        long id = insertCustomer(db, fullName, phone, email, address, password, 1);
        return new Customer((int) id, fullName, phone, email, address, password, true);
    }

    public void updateCustomer(Customer customer) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("full_name", customer.getFullName());
        cv.put("phone", customer.getPhone());
        cv.put("email", customer.getEmail());
        cv.put("address", customer.getAddress());
        cv.put("password", customer.getPassword());
        cv.put("active", customer.isActive() ? 1 : 0);
        db.update("customers", cv, "id=?", new String[]{String.valueOf(customer.getId())});
    }

    public List<Customer> getCustomers() {
        List<Customer> list = new ArrayList<Customer>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM customers ORDER BY id DESC", null);
        try {
            while (c.moveToNext()) list.add(mapCustomer(c));
        } finally { c.close(); }
        return list;
    }

    public void setCustomerActive(int customerId, boolean active) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("active", active ? 1 : 0);
        db.update("customers", cv, "id=?", new String[]{String.valueOf(customerId)});
    }

    public List<Product> getProducts() {
        List<Product> list = new ArrayList<Product>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM products ORDER BY id ASC", null);
        try {
            while (c.moveToNext()) list.add(mapProduct(c));
        } finally { c.close(); }
        return list;
    }

    public List<String> getCategories() {
        Set<String> set = new LinkedHashSet<String>();
        set.add("Tất cả");
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT DISTINCT category FROM products ORDER BY category ASC", null);
        try {
            while (c.moveToNext()) set.add(c.getString(c.getColumnIndexOrThrow("category")));
        } finally { c.close(); }
        return new ArrayList<String>(set);
    }

    public long addProduct(Product product) {
        return insertProduct(getWritableDatabase(), product.getName(), product.getCategory(), product.getPrice(), product.getUnit(), product.getImageResId(), product.getDescription(), product.getStock());
    }

    public void updateProduct(Product product) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", product.getName());
        cv.put("category", product.getCategory());
        cv.put("price", product.getPrice());
        cv.put("unit", product.getUnit());
        cv.put("image_res_id", product.getImageResId());
        cv.put("description", product.getDescription());
        cv.put("stock", product.getStock());
        db.update("products", cv, "id=?", new String[]{String.valueOf(product.getId())});
    }

    public void deleteProduct(int productId) {
        getWritableDatabase().delete("products", "id=?", new String[]{String.valueOf(productId)});
    }

    public PromoCode findPromoByCode(String code) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM promos WHERE UPPER(code)=UPPER(?) LIMIT 1", new String[]{code});
        try {
            if (c.moveToFirst()) return mapPromo(c);
            return null;
        } finally { c.close(); }
    }

    public List<PromoCode> getPromoCodes() {
        List<PromoCode> list = new ArrayList<PromoCode>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM promos ORDER BY code ASC", null);
        try {
            while (c.moveToNext()) list.add(mapPromo(c));
        } finally { c.close(); }
        return list;
    }

    public Order insertOrder(Order order) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("customer_id", order.getCustomerId());
        cv.put("customer_name", order.getCustomerName());
        cv.put("customer_phone", order.getCustomerPhone());
        cv.put("delivery_address", order.getDeliveryAddress());
        cv.put("payment_method", order.getPaymentMethod());
        cv.put("sub_total", order.getSubTotal());
        cv.put("discount_amount", order.getDiscountAmount());
        cv.put("applied_promo_code", order.getAppliedPromoCode());
        cv.put("total_amount", order.getTotalAmount());
        cv.put("status", order.getStatus());
        cv.put("note", order.getNote());
        cv.put("order_date", order.getOrderDate().getTime());
        long orderId = db.insert("orders", null, cv);
        order.setId((int) orderId);

        for (CartItem item : order.getItems()) {
            ContentValues itemCv = new ContentValues();
            itemCv.put("order_id", orderId);
            itemCv.put("product_id", item.getProduct().getId());
            itemCv.put("product_name", item.getProduct().getName());
            itemCv.put("product_price", item.getProduct().getPrice());
            itemCv.put("product_unit", item.getProduct().getUnit());
            itemCv.put("product_image_res_id", item.getProduct().getImageResId());
            itemCv.put("quantity", item.getQuantity());
            db.insert("order_items", null, itemCv);

            Product p = getProductById(item.getProduct().getId());
            if (p != null) {
                p.setStock(Math.max(0, p.getStock() - item.getQuantity()));
                updateProduct(p);
            }
        }
        return order;
    }

    public List<Order> getOrders(boolean admin, int customerId) {
        List<Order> list = new ArrayList<Order>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = admin
                ? db.rawQuery("SELECT * FROM orders ORDER BY id DESC", null)
                : db.rawQuery("SELECT * FROM orders WHERE customer_id=? ORDER BY id DESC", new String[]{String.valueOf(customerId)});
        try {
            while (c.moveToNext()) list.add(mapOrder(c));
        } finally { c.close(); }
        return list;
    }

    public void updateOrderStatus(int orderId, String status) {
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        getWritableDatabase().update("orders", cv, "id=?", new String[]{String.valueOf(orderId)});
    }

    public Product getProductById(int id) {
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM products WHERE id=? LIMIT 1", new String[]{String.valueOf(id)});
        try {
            if (c.moveToFirst()) return mapProduct(c);
            return null;
        } finally { c.close(); }
    }

    private List<CartItem> getOrderItems(int orderId) {
        List<CartItem> items = new ArrayList<CartItem>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM order_items WHERE order_id=? ORDER BY id ASC", new String[]{String.valueOf(orderId)});
        try {
            while (c.moveToNext()) {
                Product product = new Product(
                        c.getInt(c.getColumnIndexOrThrow("product_id")),
                        c.getString(c.getColumnIndexOrThrow("product_name")),
                        "",
                        c.getDouble(c.getColumnIndexOrThrow("product_price")),
                        c.getString(c.getColumnIndexOrThrow("product_unit")),
                        c.getInt(c.getColumnIndexOrThrow("product_image_res_id")),
                        ""
                );
                items.add(new CartItem(product, c.getInt(c.getColumnIndexOrThrow("quantity"))));
            }
        } finally { c.close(); }
        return items;
    }

    private Customer mapCustomer(Cursor c) {
        return new Customer(
                c.getInt(c.getColumnIndexOrThrow("id")),
                c.getString(c.getColumnIndexOrThrow("full_name")),
                c.getString(c.getColumnIndexOrThrow("phone")),
                c.getString(c.getColumnIndexOrThrow("email")),
                c.getString(c.getColumnIndexOrThrow("address")),
                c.getString(c.getColumnIndexOrThrow("password")),
                c.getInt(c.getColumnIndexOrThrow("active")) == 1
        );
    }

    private Product mapProduct(Cursor c) {
        return new Product(
                c.getInt(c.getColumnIndexOrThrow("id")),
                c.getString(c.getColumnIndexOrThrow("name")),
                c.getString(c.getColumnIndexOrThrow("category")),
                c.getDouble(c.getColumnIndexOrThrow("price")),
                c.getString(c.getColumnIndexOrThrow("unit")),
                c.getInt(c.getColumnIndexOrThrow("image_res_id")),
                c.getString(c.getColumnIndexOrThrow("description")),
                c.getInt(c.getColumnIndexOrThrow("stock"))
        );
    }

    private PromoCode mapPromo(Cursor c) {
        return new PromoCode(
                c.getString(c.getColumnIndexOrThrow("code")),
                c.getString(c.getColumnIndexOrThrow("description")),
                c.getDouble(c.getColumnIndexOrThrow("discount_percent")),
                c.getDouble(c.getColumnIndexOrThrow("min_order_amount")),
                c.getInt(c.getColumnIndexOrThrow("active")) == 1
        );
    }

    private Order mapOrder(Cursor c) {
        Order order = new Order(
                c.getInt(c.getColumnIndexOrThrow("id")),
                c.getInt(c.getColumnIndexOrThrow("customer_id")),
                getOrderItems(c.getInt(c.getColumnIndexOrThrow("id"))),
                c.getString(c.getColumnIndexOrThrow("customer_name")),
                c.getString(c.getColumnIndexOrThrow("customer_phone")),
                c.getString(c.getColumnIndexOrThrow("delivery_address")),
                c.getString(c.getColumnIndexOrThrow("payment_method")),
                c.getDouble(c.getColumnIndexOrThrow("sub_total")),
                c.getDouble(c.getColumnIndexOrThrow("discount_amount")),
                c.getString(c.getColumnIndexOrThrow("applied_promo_code")),
                c.getDouble(c.getColumnIndexOrThrow("total_amount")),
                c.getString(c.getColumnIndexOrThrow("status")),
                new Date(c.getLong(c.getColumnIndexOrThrow("order_date"))),
                c.getString(c.getColumnIndexOrThrow("note"))
        );
        return order;
    }
}
