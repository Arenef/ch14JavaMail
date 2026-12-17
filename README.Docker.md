# Deploy bằng Docker

Image được build bằng Maven và Java 25, sau đó chạy WAR trên Tomcat 11 tại đường dẫn `/`. Giữ nguyên cấu hình biên dịch Java 24 trong `pom.xml`.

## Chạy với Docker Compose

1. Sao chép `.env.example` thành `.env`:

   ```powershell
   Copy-Item .env.example .env
   ```

2. Điền thông tin PostgreSQL vào `DB_URL`, `DB_USER`, `DB_PASSWORD`. Điền Gmail App Password vào `PASS_WORD` cho tài khoản gửi mail đang cấu hình trong `src/main/java/util/MailUtilGmail.java`.

   Database cần có sẵn bảng của ứng dụng vì cấu hình JPA hiện tại không tự tạo bảng. Host database phải truy cập được từ container; `localhost` bên trong container là chính container đó.

3. Build và chạy:

   ```sh
   docker compose up -d --build
   ```

4. Truy cập http://localhost:8080. Khi deploy lên máy chủ, dùng địa chỉ máy chủ và mở cổng tương ứng. Có thể đổi cổng bằng `APP_PORT` trong `.env`.

Xem log và dừng ứng dụng:

```sh
docker compose logs -f app
docker compose down
```

## Chạy bằng Docker CLI

```sh
docker build -t javamail .
docker run -d --name javamail --restart unless-stopped -p 8080:8080 --env-file .env javamail
```

Không commit `.env`. Các biến môi trường database sẽ ghi đè cấu hình mặc định trong `persistence.xml`.
