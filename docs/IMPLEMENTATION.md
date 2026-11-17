# Trạng thái bản khung

## Đã có

Cấu hình Maven/Vite, React shell, fetch wrapper, phông Be Vietnam Pro; controller và request DTO; Spring Security/JWT/BCrypt; entity/repository; ba migration Flyway; ClockSource và Views; route WebSocket có kiểm tra vé và Origin; xử lý lỗi chung; GET /api/health.

Đây là phần nền chuẩn bị bởi trưởng nhóm từ bản cá nhân. Các thành viên vẫn phải hiểu phần tích hợp mình sử dụng.

## Chưa có

Tài khoản và ảnh; phòng; runtime trận, điểm, lịch sử; ghép/Elo; vé/kết nối WS; giải; quản trị và bootstrap. Thân hàm được thay bằng TODO có người phụ trách; thường ném HTTP 501 nếu request đã qua xác thực và validation. Không dùng dữ liệu giả để báo chức năng thành công.

consumeTicket trả null nên handshake bị từ chối 401 cho đến khi TV3 hoàn thành vé. ArenaSocketHandler còn đóng kết nối phòng trường hợp vé vừa được triển khai nhưng handler chưa xong. Scheduler chưa được bật; Bootstrap chưa tự tạo Admin/câu hỏi hoặc sửa dữ liệu. Các component Profile/Admin/Tournaments cũ chỉ giữ điểm nối rỗng; panel nhóm hiển thị danh sách việc.

## Giữ quy tắc khi hoàn thiện

- CLASSIC: 10 câu, 20 giây/câu; đúng 10; thưởng 5 chỉ khi cả hai đúng và chênh trên 50 ms.
- SPEED: 120 giây, tối đa 15 giây/câu; cùng đề cùng thứ tự, tiến độ độc lập; đúng +10, sai -5/chờ 3 giây; không lộ đáp án khi đang chơi.
- Ghép tự động hai chế độ dùng chung Elo, K=24; phòng thường/giải không Elo.
- Deadline và điểm do server quyết định. Đáp án và chốt trận phải chống trùng.
- Reconnect 15 giây riêng từng người; đồng hồ vẫn chạy. Hai người quá hạn thì hủy không Elo.
- Trận chưa chốt sau restart thành GIAN_DOAN, không Elo; cặp giải chờ đấu lại.
- Không sửa migration V1–V3 đã áp dụng. Tạo V4 nếu thay đổi schema.

Xem DESIGN.md và PROTOCOL.md cho thiết kế/hợp đồng mục tiêu.
