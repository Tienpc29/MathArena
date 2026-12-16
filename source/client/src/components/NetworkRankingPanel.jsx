// TODO(TV3): triển khai giao diện và gọi API theo docs/PROTOCOL.md.
export default function NetworkRankingPanel() {
  return (
    <section className="panel">
      <p className="muted">TV3</p>
      <h2>Kết nối và xếp hạng</h2>
      <p>Chức năng chưa được triển khai.</p>
      <ul>
        <li>Vé WebSocket, heartbeat và reconnect</li>
        <li>Ghép trận theo Elo</li>
        <li>Bảng xếp hạng</li>
      </ul>
    </section>
  );
}
