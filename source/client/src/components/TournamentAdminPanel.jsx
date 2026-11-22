import { useState } from 'react';
import AdminPanel from './AdminPanel';
import TournamentsPanel from './TournamentsPanel';

const sections = [
  ['Giải đấu', TournamentsPanel],
  ['Quản trị', AdminPanel],
];

// token: JWT của người dùng đang đăng nhập (TV1 sẽ truyền từ App.jsx sau khi có đăng nhập).
export default function TournamentAdminPanel({ token }) {
  const [section, setSection] = useState(0);
  const Section = sections[section][1];
  return <section className="panel">
    <nav aria-label="Giải đấu và quản trị">{sections.map(([label], i) =>
      <button key={label} type="button" aria-pressed={section === i} onClick={() => setSection(i)}>{label}</button>)}</nav>
    <Section token={token} />
  </section>;
}