# Phân công Math Arena

Mỗi thành viên làm giao diện, nghiệp vụ và dữ liệu của nhóm chức năng mình nhận. Bản hoàn chỉnh cá nhân được giữ riêng để tham khảo; đóng góp mới ghi nhận bằng code thực tế được viết, sửa và kiểm tra.

| Người | Nhánh | Việc cần triển khai | Điểm bắt đầu giao diện |
|---|---|---|---|
| TV1 | tv1-account-room | Đăng ký/đăng nhập; hồ sơ, mật khẩu, ảnh; phòng, sẵn sàng và bắt đầu | AccountRoomPanel.jsx, ProfilePanel.jsx |
| TV2 | tv2-game | Đối kháng, Speed; câu hỏi, đáp án, thời gian, điểm; kết quả, lịch sử | GamePanel.jsx |
| TV3 | tv3-network-ranking | Vé WS, phiên kết nối, heartbeat, FIFO, reconnect; ghép trận, Elo, BXH | NetworkRankingPanel.jsx, useArena.js |
| TV4 | tv4-tournament-admin | Giải 4/8, nhánh và chuyển vòng; quản trị; kiểm tra/khởi tạo câu hỏi | TournamentAdminPanel.jsx, TournamentsPanel.jsx, AdminPanel.jsx |

## File backend

- TV1: AccountService, AvatarService; các hàm phòng/profile trong ArenaService và PersistenceService.
- TV2: Rules.classic; các hàm start/issue/answer/score/resolveClassic/naturalEnd, lịch sử và kết quả. Khung Round, Player, Game đã giữ để thống nhất dữ liệu runtime.
- TV3: ConnectionHub, ArenaSocketHandler; các hàm dispatch/command/enqueue/state/matchQueue/checkDisconnect; Rules.eloDelta/searchRange, PersistenceService.rankings/connection. Bật scheduler sau khi triển khai hàng đợi và tick.
- TV4: MathExpression; các hàm tournament/admin trong ArenaService và PersistenceService; BootstrapService phần câu hỏi.
- Xem TODO_INDEX.md để tra từng hàm. File controller, DTO, entity, schema và bảo vệ JWT là phần nền chung trưởng nhóm đã chuẩn bị, có thể chỉnh có phối hợp.

## Thứ tự làm và bàn giao

1. Trưởng nhóm đẩy khung lên main; cả nhóm cài và chạy. Chốt payload trong PROTOCOL.md.
2. TV1 làm tài khoản; TV2 làm luật điểm và lượt câu hỏi; TV3 làm vé WS/hub/hook; TV4 làm ngân hàng câu hỏi và quản trị. Các phần này có thể làm song song; dùng fixture riêng nếu cần thử, không bỏ xác thực để nối tạm.
3. TV1 + TV3 nối đăng nhập với WS và phòng; TV2 + TV3 nối lệnh trả lời với trận; TV2 + TV4 nối kết quả với nhánh giải.
4. Mỗi phần xong phải build, chạy thử và tạo Pull Request; trưởng nhóm xem và ghép từng PR. Sau mỗi lần ghép, các nhánh lấy origin/main về.
5. Cả nhóm thử hai máy LAN: phòng, hai chế độ, ghép Elo, giải 4/8, gửi trùng, bỏ cuộc và mất kết nối.

File chung cần báo trước: App.jsx, ApiController, ArenaService, PersistenceService và BootstrapService. Không format lại toàn file khi sửa một hàm. Hàm finish do TV2 ghép cuối, có TV3 kiểm tra Elo và TV4 kiểm tra nhánh giải. Bootstrap do TV1/TV4/TV2 phối hợp theo TODO.

Mỗi PR ghi: chức năng làm gì; file/hàm thay đổi; cách đã chạy thử; phần còn thiếu. Không đẩy lại code tham khảo dưới tên người khác để tính đóng góp.
