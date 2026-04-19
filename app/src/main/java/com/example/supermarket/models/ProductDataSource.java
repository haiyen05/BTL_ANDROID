package com.example.supermarket.models;

import com.example.supermarket.R;
import java.util.ArrayList;
import java.util.List;

/**
 * Nguon du lieu du phong.
 * Duoc dong bo giong het du lieu seed trong AppDbHelper de tranh lech SQL va giao dien.
 * App hien tai uu tien doc du lieu tu SQLite thong qua StoreRepository/AppDbHelper.
 */
public class ProductDataSource {

    public static List<Product> getAllProducts() {
        List<Product> list = new ArrayList<Product>();

        list.add(new Product(1, "Cà chua bi", "Rau củ quả", 25000, "kg", R.drawable.ca_chua_bi, "Cà chua bi tươi ngon, nhập từ Đà Lạt", 25));
        list.add(new Product(2, "Rau muống", "Rau củ quả", 12000, "bó", R.drawable.rau_muong, "Rau muống sạch, tươi xanh", 18));
        list.add(new Product(3, "Khoai tây", "Rau củ quả", 30000, "kg", R.drawable.khoai_tay, "Khoai tây Đà Lạt, chắc bột", 16));
        list.add(new Product(4, "Bắp cải", "Rau củ quả", 20000, "cái", R.drawable.bap_cai, "Bắp cải cuộn chặt, tươi ngon", 12));

        list.add(new Product(5, "Thịt heo ba chỉ", "Thịt cá", 120000, "kg", R.drawable.thit_heo_ba_chi, "Thịt heo ba chỉ tươi, tỷ lệ nạc mỡ đều", 8));
        list.add(new Product(6, "Thịt gà ta", "Thịt cá", 95000, "kg", R.drawable.thit_ga_ta, "Gà ta thả vườn, thịt chắc ngọt", 11));
        list.add(new Product(7, "Cá thu", "Thịt cá", 150000, "kg", R.drawable.ca_thu, "Cá thu tươi, nhiều thịt", 7));

        list.add(new Product(8, "Nước suối Lavie", "Đồ uống", 8000, "chai", R.drawable.nuoc_suoi_lavie, "Nước khoáng thiên nhiên Lavie 500ml", 40));
        list.add(new Product(9, "Sữa TH True Milk", "Đồ uống", 35000, "hộp", R.drawable.sua_th_true_milk, "Sữa tươi TH True Milk 1 lít", 22));
        list.add(new Product(10, "Nước ngọt Pepsi", "Đồ uống", 12000, "lon", R.drawable.nuoc_ngot_pepsi, "Nước ngọt có ga Pepsi 330ml", 30));
        list.add(new Product(11, "Aquafina", "Đồ uống", 7000, "chai", R.drawable.aquafina, "Nước tinh khiết Aquafina", 35));
        list.add(new Product(12, "7Up", "Đồ uống", 12000, "lon", R.drawable.seven_up, "Nước ngọt 7Up", 22));
        list.add(new Product(13, "Trà xanh C2", "Đồ uống", 10000, "chai", R.drawable.tra_xanh_c2, "Trà xanh đóng chai", 18));

        list.add(new Product(14, "Bánh Oreo", "Đồ khô", 22000, "gói", R.drawable.banh_oreo, "Bánh quy Oreo nhân kem vani", 28));
        list.add(new Product(15, "Snack Pringles", "Đồ khô", 55000, "hộp", R.drawable.snack_pringles, "Snack khoai tây Pringles vị phô mai", 19));

        list.add(new Product(16, "Nước mắm Phú Quốc", "Gia vị", 45000, "chai", R.drawable.nuoc_mam_phu_quoc, "Nước mắm Phú Quốc 40 độ đạm", 17));
        list.add(new Product(17, "Dầu ăn Neptune", "Gia vị", 68000, "chai", R.drawable.dau_an_neptune, "Dầu ăn tinh luyện Neptune 1 lít", 14));

        list.add(new Product(18, "Nồi cơm điện mini", "Đồ gia dụng", 450000, "cái", R.drawable.noi_com_dien_mini, "Nồi cơm điện nhỏ gọn", 6));
        list.add(new Product(19, "Chảo chống dính", "Đồ gia dụng", 180000, "cái", R.drawable.chao_chong_dinh, "Chảo phủ chống dính", 10));
        list.add(new Product(20, "Bình đun siêu tốc", "Đồ gia dụng", 220000, "cái", R.drawable.binh_dun_sieu_tocc, "Bình đun nước siêu tốc", 5));


        return list;
    }

    public static List<String> getCategories() {
        List<String> cats = new ArrayList<String>();
        cats.add("Tất cả");
        cats.add("Rau củ quả");
        cats.add("Thịt cá");
        cats.add("Đồ uống");
        cats.add("Đồ khô");
        cats.add("Gia vị");
        cats.add("Đồ gia dụng");
        return cats;
    }
}
