Project: WebCrawler
Sinh viên: Võ Đăng Tài

* Mô tả:
Chương trình thu thập tiêu đề trang web (web title) và lưu vào cơ sở dữ liệu MySQL.

* Cấu trúc thư mục:
- src/: mã nguồn (.java)
- bin/: file biên dịch (.class)
- lib/: thư viện ngoài (Jsoup, MySQL Connector)
- Database/: script SQL tạo bảng
- Executable/: chứa file chạy và .bat

* Cách chạy:
1. Mở XAMPP → bật MySQL
2. Import file Database/crawler.sql
3. Mở thư mục Executable
4. Chạy file run.bat hoặc lệnh:
   java -cp "lib/*;bin" Main
