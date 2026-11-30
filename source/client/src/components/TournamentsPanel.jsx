import { useCallback, useEffect, useState } from 'react';
import { api } from '../api';

const STATUS = { CHO: 'Đang chờ', DANG_DAU: 'Đang diễn ra', KET_THUC: 'Đã kết thúc', HUY: 'Đã hủy' };
const BRACKET_STATUS = { CHO: 'Chờ', DANG_DAU: 'Đang đấu', CHO_DAU_LAI: 'Chờ đấu lại', HOAN_THANH: 'Hoàn thành' };

function roundLabel(round, capacity) {
  const total = capacity === 4 ? 2 : 3;
  if (round === total) return 'Chung kết';
  if (round === total - 1) return 'Bán kết';
  return 'Tứ kết';
}

function Detail({ token, id, me, onChanged, onClose }) {
  const [view, setView] = useState(null);
  const [error, setError] = useState('');
  const [busy, setBusy] = useState(false);

  const load = useCallback(async () => {
    try {
      setError('');
      setView(await api(`/tournaments/${id}`, token));
    } catch (e) { setError(e.message); }
  }, [id, token]);
  useEffect(() => { load(); }, [load]);

  async function act(action, confirmText, closeAfter) {
    if (confirmText && !window.confirm(confirmText)) return;
    setBusy(true);
    try {
      setError('');
      await api(`/tournaments/${id}/${action}`, token, { method: 'POST' });
      onChanged();
      if (closeAfter) onClose(); else await load();
    } catch (e) { setError(e.message); }
    finally { setBusy(false); }
  }

  if (!view) return <div>{error ? <p role="alert" className="error">{error}</p> : <p className="muted">Đang tải…</p>}</div>;

  const players = view.players || [];
  const isOwner = view.ownerId === me;
  const isMember = players.some((p) => p.user.id === me);
  const names = Object.fromEntries(players.map((p) => [p.user.id, p.user.displayName]));
  const nameOf = (user) => (user ? user.displayName : '—');
  const rounds = [...new Set((view.brackets || []).map((b) => b.round))].sort((a, b) => a - b);
  const waiting = view.status === 'CHO';

  return <div>
    <div className="toolbar">
      <h3>{view.name}</h3>
      <button type="button" onClick={onClose}>Đóng</button>
      <button type="button" onClick={load}>Tải lại</button>
    </div>
    {error && <p role="alert" className="error">{error}</p>}
    <p>Mã tham gia: <strong>{view.code}</strong> · {STATUS[view.status] || view.status} · {players.length}/{view.capacity} người</p>
    {view.champion && <p><strong>Nhà vô địch: {view.champion.displayName}</strong></p>}

    <div className="toolbar">
      {waiting && isOwner && <>
        <button type="button" disabled={busy || players.length < view.capacity}
          onClick={() => act('start', null, false)}>Bắt đầu giải</button>
        <button type="button" disabled={busy}
          onClick={() => act('cancel', 'Hủy giải? Toàn bộ đăng ký sẽ bị xóa.', true)}>Hủy giải</button>
      </>}
      {waiting && !isOwner && isMember &&
        <button type="button" disabled={busy} onClick={() => act('leave', 'Rời giải này?', true)}>Rời giải</button>}
    </div>

    <h4>Thành viên</h4>
    <ol>{players.map((p) => <li key={p.user.id}>{p.user.displayName} (Elo {p.user.rating})
      {p.user.id === view.ownerId ? ' · chủ giải' : ''}</li>)}</ol>

    {rounds.length > 0 && <>
      <h4>Nhánh đấu</h4>
      {rounds.map((round) => <div key={round}>
        <strong>{roundLabel(round, view.capacity)}</strong>
        <ul>{view.brackets.filter((b) => b.round === round).map((b) => <li key={b.id}>
          {nameOf(b.playerOne)} vs {nameOf(b.playerTwo)}
          {b.winnerId ? ` → thắng: ${names[b.winnerId] || `#${b.winnerId}`}` : ''} ({BRACKET_STATUS[b.status] || b.status})
        </li>)}</ul>
      </div>)}
    </>}
  </div>;
}

export default function TournamentsPanel({ token }) {
  const [list, setList] = useState([]);
  const [me, setMe] = useState(null);
  const [selected, setSelected] = useState(null);
  const [name, setName] = useState('');
  const [capacity, setCapacity] = useState(4);
  const [code, setCode] = useState('');
  const [error, setError] = useState('');
  const [busy, setBusy] = useState(false);

  const load = useCallback(async () => {
    if (!token) return;
    try {
      setError('');
      const [profile, tournaments] = await Promise.all([api('/me', token), api('/tournaments', token)]);
      setMe(profile.user.id);
      setList(tournaments);
    } catch (e) { setError(e.message); }
  }, [token]);
  useEffect(() => { load(); }, [load]);

  if (!token) return <p className="muted">Cần đăng nhập để dùng phần giải đấu.</p>;

  // Tạo giải rồi đăng ký người tạo (API tạo giải không tự đăng ký chủ giải).
  async function create(e) {
    e.preventDefault();
    setBusy(true);
    try {
      setError('');
      const created = await api('/tournaments', token, { method: 'POST', body: { name, capacity } });
      await api('/tournaments/join', token, { method: 'POST', body: { code: created.code } });
      setName('');
      await load();
      setSelected(created.id);
    } catch (err) { setError(err.message); }
    finally { setBusy(false); }
  }

  async function join(e) {
    e.preventDefault();
    setBusy(true);
    try {
      setError('');
      const joined = await api('/tournaments/join', token, { method: 'POST', body: { code: code.trim() } });
      setCode('');
      await load();
      setSelected(joined.id);
    } catch (err) { setError(err.message); }
    finally { setBusy(false); }
  }

  if (selected) return <Detail token={token} id={selected} me={me} onChanged={load}
    onClose={() => { setSelected(null); load(); }} />;

  return <div>
    <h2>Giải đấu</h2>
    {error && <p role="alert" className="error">{error}</p>}
    <form className="toolbar" onSubmit={create}>
      <input required maxLength={120} placeholder="Tên giải" value={name} onChange={(e) => setName(e.target.value)} />
      <select value={capacity} onChange={(e) => setCapacity(Number(e.target.value))}>
        <option value={4}>4 người</option><option value={8}>8 người</option>
      </select>
      <button type="submit" disabled={busy}>Tạo và tham gia giải</button>
    </form>
    <form className="toolbar" onSubmit={join}>
      <input required maxLength={12} placeholder="Nhập mã giải" value={code} onChange={(e) => setCode(e.target.value)} />
      <button type="submit" disabled={busy}>Tham gia</button>
      <button type="button" onClick={load}>Tải lại</button>
    </form>
    {list.length === 0 && <p className="muted">Bạn chưa tham gia giải nào.</p>}
    <ul>{list.map((t) => <li key={t.id}>
      <button type="button" onClick={() => setSelected(t.id)}>{t.name}</button>{' '}
      {STATUS[t.status] || t.status} · {(t.players || []).length}/{t.capacity} người · mã {t.code}{t.ownerId === me ? ' · chủ giải' : ''}
    </li>)}</ul>
  </div>;
}