Phần 1 – Phân tích Hibernate Config
Vì sao thiếu hibernate.dialect sẽ gây lỗi?
Hibernate cần biết loại cơ sở dữ liệu đang sử dụng để:

Sinh câu lệnh SQL phù hợp
Ánh xạ kiểu dữ liệu từ Java sang Database
Sử dụng đúng cú pháp riêng của từng hệ quản trị (MySQL, PostgreSQL,...)
Nếu không khai báo hibernate.dialect, Hibernate không thể xác định cách tạo và thực thi câu lệnh SQL → dẫn đến lỗi khi khởi động.

Thuộc tính giúp tự động tạo bảng
Thuộc tính quan trọng:

hibernate.hbm2ddl.auto