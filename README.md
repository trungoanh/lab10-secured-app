# Lab 10 – Login, Role và bảo vệ URL

Ứng dụng Jakarta Servlet/JSP + JPA Hibernate, đóng gói WAR chạy trên Tomcat 10.x.

## Chạy

```text
mvn clean package
```

Deploy `target/lab10-secured-app.war` vào Tomcat 10.x, sau đó mở `/lab10-secured-app/login.jsp`.

## Tài khoản mẫu

| Role | Email | Mật khẩu |
|---|---|---|
| ADMIN | admin@lab10.vn | admin123 |
| STAFF | staff@lab10.vn | staff123 |
| USER | user@lab10.vn | user123 |

ADMIN truy cập quản lý tài khoản và toàn bộ module. STAFF truy cập 3 module nghiệp vụ. USER chỉ truy cập hồ sơ cá nhân. AuthenticationFilter chặn người chưa đăng nhập; AuthorizationFilter kiểm tra role kể cả khi truy cập URL trực tiếp.

## Module

Sinh viên, Sách và Sản phẩm có JPA entity, danh sách, thêm và xóa dữ liệu. Hồ sơ cá nhân hỗ trợ đổi tên và mật khẩu. `persistence.xml` dùng H2 in-memory với `hibernate.hbm2ddl.auto=create` và `AppListener` tạo dữ liệu mẫu.

## Ghi chú bảo mật

Mật khẩu plain text chỉ dùng cho mục đích học tập theo đề Lab; triển khai thực tế cần hash bằng BCrypt/Argon2, dùng CSDL bền vững và thêm CSRF protection.
