// TODO(TV4): giao diện giải đấu (tạo giải, nhập mã, nhánh đấu) sau khi hoàn tất backend giải đấu.
export default function TournamentsPanel({ token }) {
  if (!token) return <p className="muted">Cần đăng nhập để dùng phần giải đấu.</p>;
  return <p className="muted">Phần giải đấu đang được triển khai.</p>;
}