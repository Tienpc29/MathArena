import { useState } from 'react';
import { api } from './api';
import AccountRoomPanel from './components/AccountRoomPanel';
import GamePanel from './components/GamePanel';
import NetworkRankingPanel from './components/NetworkRankingPanel';
import TournamentAdminPanel from './components/TournamentAdminPanel';

const pages = [
  ['Tài khoản và phòng', AccountRoomPanel],
  ['Thi đấu và lịch sử', GamePanel],
  ['Kết nối và xếp hạng', NetworkRankingPanel],
  ['Giải đấu và quản trị', TournamentAdminPanel],
];

export default function App() {
  const [tab, setTab] = useState(0);
  const [health, setHealth] = useState('Chưa kiểm tra');
  const [checking, setChecking] = useState(false);
  const Panel = pages[tab][1];
  async function checkServer() {
    setChecking(true);
    try {
      const result = await api('/health');
      if (result.status !== 'ok') throw new Error('Server chưa sẵn sàng.');
      setHealth('Đã kết nối backend');
    } catch (error) { setHealth(error.message); }
    finally { setChecking(false); }
  }
  return <main className="shell">
    <header><div><h1>Math Arena</h1><p>Bản khởi đầu dành cho nhóm</p></div>
      <button onClick={checkServer} disabled={checking}>{checking ? 'Đang kiểm tra…' : 'Kiểm tra server'}</button>
    </header>
    <p role="status" className="muted">{health}</p>
    <nav aria-label="Chức năng">{pages.map(([label], i) =>
      <button key={label} aria-pressed={tab === i} onClick={() => setTab(i)}>{label}</button>)}</nav>
    <Panel />
  </main>;
}
