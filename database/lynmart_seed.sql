-- LYNMart SQLite seed script
-- Du lieu trong file nay duoc dong bo theo dung danh sach app dang hien thi.

DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS promos;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    full_name TEXT NOT NULL,
    phone TEXT NOT NULL UNIQUE,
    email TEXT,
    address TEXT,
    password TEXT NOT NULL,
    active INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE products (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    price REAL NOT NULL,
    unit TEXT NOT NULL,
    image_res_id INTEGER NOT NULL,
    description TEXT,
    stock INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE promos (
    code TEXT PRIMARY KEY,
    description TEXT,
    discount_percent REAL NOT NULL,
    min_order_amount REAL NOT NULL,
    active INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE orders (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    customer_id INTEGER,
    customer_name TEXT NOT NULL,
    customer_phone TEXT NOT NULL,
    delivery_address TEXT NOT NULL,
    payment_method TEXT NOT NULL,
    sub_total REAL NOT NULL,
    discount_amount REAL NOT NULL,
    applied_promo_code TEXT,
    total_amount REAL NOT NULL,
    status TEXT NOT NULL,
    note TEXT,
    order_date INTEGER NOT NULL
);

CREATE TABLE order_items (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    order_id INTEGER NOT NULL,
    product_id INTEGER,
    product_name TEXT NOT NULL,
    product_price REAL NOT NULL,
    product_unit TEXT NOT NULL,
    product_image_res_id INTEGER NOT NULL,
    quantity INTEGER NOT NULL
);

INSERT INTO customers (full_name, phone, email, address, password, active) VALUES
('Nguyễn Khách Hàng', '0901234567', 'khach@lynmart.vn', 'Hà Nội', '123456', 1),
('Tài khoản bị khóa', '0900000000', 'lock@lynmart.vn', 'Hồ Chí Minh', '123456', 0);

-- image_res_id la gia tri R.drawable sinh ra khi build, app thuc te dang dung cac drawable cung ten nhu ben duoi.
INSERT INTO products (name, category, price, unit, image_res_id, description, stock) VALUES
('Cà chua bi', 'Rau củ quả', 25000, 'kg', 0, 'Cà chua bi tươi ngon, nhập từ Đà Lạt', 25),
('Rau muống', 'Rau củ quả', 12000, 'bó', 0, 'Rau muống sạch, tươi xanh', 18),
('Khoai tây', 'Rau củ quả', 30000, 'kg', 0, 'Khoai tây Đà Lạt, chắc bột', 16),
('Bắp cải', 'Rau củ quả', 20000, 'cái', 0, 'Bắp cải cuộn chặt, tươi ngon', 12),
('Thịt heo ba chỉ', 'Thịt cá', 120000, 'kg', 0, 'Thịt heo ba chỉ tươi, tỷ lệ nạc mỡ đều', 8),
('Thịt gà ta', 'Thịt cá', 95000, 'kg', 0, 'Gà ta thả vườn, thịt chắc ngọt', 11),
('Cá thu', 'Thịt cá', 150000, 'kg', 0, 'Cá thu tươi, nhiều thịt', 7),
('Nước suối Lavie', 'Đồ uống', 8000, 'chai', 0, 'Nước khoáng thiên nhiên Lavie 500ml', 40),
('Sữa TH True Milk', 'Đồ uống', 35000, 'hộp', 0, 'Sữa tươi TH True Milk 1 lít', 22),
('Nước ngọt Pepsi', 'Đồ uống', 12000, 'lon', 0, 'Nước ngọt có ga Pepsi 330ml', 30),
('Bánh Oreo', 'Đồ khô', 22000, 'gói', 0, 'Bánh quy Oreo nhân kem vani', 28),
('Snack Pringles', 'Đồ khô', 55000, 'hộp', 0, 'Snack khoai tây Pringles vị phô mai', 19),
('Nước mắm Phú Quốc', 'Gia vị', 45000, 'chai', 0, 'Nước mắm Phú Quốc 40 độ đạm', 17),
('Dầu ăn Neptune', 'Gia vị', 68000, 'chai', 0, 'Dầu ăn tinh luyện Neptune 1 lít', 14),
('Nồi cơm điện mini', 'Đồ gia dụng', 450000, 'cái', 0, 'Nồi cơm điện nhỏ gọn', 6),
('Chảo chống dính', 'Đồ gia dụng', 180000, 'cái', 0, 'Chảo phủ chống dính', 10),
('Bình đun siêu tốc', 'Đồ gia dụng', 220000, 'cái', 0, 'Bình đun nước siêu tốc', 5),
('Aquafina', 'Nước', 7000, 'chai', 0, 'Nước tinh khiết Aquafina', 35),
('7Up', 'Nước', 12000, 'lon', 0, 'Nước ngọt 7Up', 22),
('Trà xanh C2', 'Nước', 10000, 'chai', 0, 'Trà xanh đóng chai', 18);

INSERT INTO promos (code, description, discount_percent, min_order_amount, active) VALUES
('LYN10', 'Giảm 10% cho đơn từ 100.000đ', 10, 100000, 1),
('LYN20', 'Giảm 20% cho đơn từ 300.000đ', 20, 300000, 1),
('VIP30', 'Giảm 30% cho đơn từ 500.000đ', 30, 500000, 1),
