# Math Arena bản khởi đầu cho nhóm

Bản khung tách từ dự án cá nhân của trưởng nhóm để 4 thành viên tự triển khai theo phân công. Có nền React/Spring Boot/MySQL và hợp đồng API; chưa đăng nhập hoặc chơi được. Không chứa bản nghiệp vụ hoàn chỉnh, dữ liệu người dùng, mật khẩu thật hay lịch sử Git cũ.

## Chuẩn bị

- JDK 17 trở lên (project target Java 17).
- Node.js 20.19+ hoặc 22.12+ và npm; MySQL 8.0.16 trở lên, khuyến nghị 8.4. Migration V3 dùng cú pháp MySQL, không thay bằng MariaDB.
- Maven đã cài hoặc Maven Wrapper kèm dự án. Lần cài đầu cần Internet để tải dependencies.
- Hướng dẫn dưới đây dành cho Windows PowerShell; backend chạy từ source/server để đọc .env.local.

## Chạy

1. Sao chép source/server/.env.example thành .env.local trong cùng thư mục. Sửa DB_USERNAME, DB_PASSWORD và JWT_SECRET. Giữ database riêng math_arena_team; không trỏ vào database của bản hoàn chỉnh. Tài khoản MySQL phải có quyền tạo database/schema hoặc tạo sẵn database trước.
2. Tại thư mục gốc chạy hai terminal:

```powershell
.\source\run-server.cmd
```

```powershell
.\source\run-client.cmd
```

Frontend http://localhost:5173; backend http://localhost:8080/api/health. Nút Kiểm tra server gọi /api/health qua Vite proxy. Các tab hiện phần việc chưa làm. Backend cần MySQL để chạy Flyway và JPA; frontend có thể mở độc lập.

Flyway tự tạo 12 bảng và bảng lịch sử migration. Bootstrap hiện không tạo Admin/câu hỏi. Chỉ điền ADMIN_USERNAME/ADMIN_PASSWORD chưa tạo được Admin cho đến khi TV1 triển khai Bootstrap.

## Build

```powershell
cd source/client
npm.cmd ci
npm.cmd run build
```

```powershell
cd source/server
.\mvnw.cmd package
```

## Cách làm việc với Git

Trưởng nhóm tạo repository GitHub trống, mở terminal tại thư mục chứa README này:

```powershell
git init
git add .
git commit -m "Chuan bi khung chung Math Arena"
git branch -M main
git remote add origin <URL_REPOSITORY>
git push -u origin main
```

Thay <URL_REPOSITORY> bằng URL repository thật, không gõ nguyên dấu ngoặc. Mời các thành viên, mỗi người clone và tạo nhánh theo docs/PHAN_CONG_CONG_VIEC.md. Ghi rõ phần khung ban đầu là đóng góp của trưởng nhóm.

Ví dụ TV1 sau khi clone, ở thư mục gốc:

```powershell
git switch -c tv1-account-room
# Sau khi code và chạy thử
git add .
git commit -m "Them dang ky va dang nhap"
git push -u origin tv1-account-room
```

Tạo Pull Request từ nhánh cá nhân về main. Trước khi làm tiếp/gửi PR, commit phần đang làm rồi chạy tại nhánh mình:

```powershell
git fetch origin
git merge origin/main
# Nếu có conflict, sửa file rồi git add và git commit
git push
```

Chỉ trưởng nhóm ghép PR sau khi kiểm tra. Không push thẳng main trong lúc làm việc nhóm, không force push. Không đẩy .env.local, uploads, node_modules, target hay dist.

## Đọc tiếp

- docs/PHAN_CONG_CONG_VIEC.md: phần việc và cách phối hợp.
- docs/TODO_INDEX.md: tra hàm và người phụ trách.
- docs/IMPLEMENTATION.md: phần đã có, phần còn thiếu và luật cần giữ.
- docs/PROTOCOL.md, docs/DESIGN.md: hợp đồng và thiết kế cần đạt.
- docs/KIEM_TRA_BAN_KHUNG.md: kết quả kiểm tra bản bàn giao.
