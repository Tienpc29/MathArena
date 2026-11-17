# Kiểm tra bản khung bàn giao

## Đã kiểm tra

- Cài frontend bằng `npm ci`, build production bằng `npm run build`: thành công.
- Biên dịch toàn bộ 35 file Java với các dependency từ JAR dự án gốc: thành công, đặt source/target 17. Môi trường dùng Java 21 và thiếu bộ chữ ký `--release 17`, nên bước này không thay thế việc build trên JDK 17 của nhóm.
- Khởi động Spring Boot bằng mã khung mới và database H2 tạm trong bộ nhớ: thành công. H2 chỉ dùng kiểm tra wiring/API, tắt Flyway và để Hibernate tạo schema tạm; không đưa H2 hoặc cấu hình thử vào gói bàn giao.
- `GET /api/health`: HTTP 200.
- Đăng nhập và đăng ký với request đủ trường: HTTP 501 và thông báo đúng hàm TODO.
- Request đăng nhập thiếu trường: HTTP 400.
- Tạo phòng khi chưa đăng nhập: HTTP 401.
- Gọi `/api/health` qua Vite proxy tại cổng 5173: HTTP 200.
- So sánh với bản gốc: giữ nguyên cả ba migration và 12 entity.
- Gói ZIP bỏ `.env.local`, Git cũ, uploads, dependencies và file build.

## Cần kiểm tra trên máy nhóm

- Chạy bằng MySQL thật để kiểm tra Flyway V1–V3 và quyền database; chưa có MySQL trong môi trường kiểm tra này.
- Chạy `mvnw.cmd package` trên máy có JDK đầy đủ và Internet. Maven package ở môi trường kiểm tra dừng ở bước tải parent POM do Java không phân giải được máy chủ dependency; kiểm tra biên dịch trực tiếp ở trên đã thành công.
- Mở giao diện để kiểm tra trực quan; môi trường này không chạy được Chromium nên chưa xác nhận bằng thao tác trên trình duyệt. Frontend đã build, Vite đã phục vụ và proxy đã được kiểm tra qua HTTP.
- Kiểm tra LAN, luật chơi và các luồng hoàn chỉnh sau khi thành viên triển khai TODO.

Các kết quả trên là kiểm tra bộ khung, không xác nhận các chức năng thi đấu đã hoàn thành.
