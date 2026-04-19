App hien tai doc san pham tu SQLite trong AppDbHelper.

Da sua dong bo de tranh lech du lieu:
1. AppDbHelper la nguon du lieu chinh.
2. ProductDataSource da duoc sua cho giong het danh sach trong AppDbHelper.
3. DB_VERSION tang len 6 de cai lai app se tao lai DB moi, xoa du lieu cu nhu 'dua leo', 'nuoc ep cam' neu tung ton tai.
4. File database/lynmart_seed.sql la script SQL giong voi du lieu app dang hien thi.

Luu y:
- Cot image_res_id trong Android la ma tai nguyen sinh ra luc build, khong phai ma co dinh de nhap tay.
- Vi vay file SQL duoc dat image_res_id = 0 de the hien cau truc va du lieu text.
- Anh that tren app dang duoc gan boi drawable co san trong project, trung voi ten san pham hien tai.
