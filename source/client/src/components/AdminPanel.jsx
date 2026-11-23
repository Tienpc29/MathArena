import { useCallback, useEffect, useState } from 'react';
import { api } from '../api';

const DIFFICULTY = { DE: 'Dễ', TRUNG_BINH: 'Trung bình', KHO: 'Khó' };
const QUESTION_STATUS = { DANG_DUNG: 'Đang dùng', TAM_AN: 'Tạm ẩn' };
const USER_STATUS = { HOAT_DONG: 'Hoạt động', KHOA: 'Đã khóa' };
const PAGE_SIZES = [10, 25, 50, 100];
const EMPTY_FORM = {
  id: null, content: '', optionA: '', optionB: '', optionC: '', optionD: '',
  correctOption: 'A', difficulty: 'DE', explanation: '', status: 'DANG_DUNG',
};

function query(params) {
  const q = new URLSearchParams();
  Object.entries(params).forEach(([key, value]) => {
    if (value !== '' && value !== null && value !== undefined) q.set(key, value);
  });
  return q.toString();
}

function Pager({ data, page, onPage }) {
  if (!data) return null;
  return <div className="toolbar">
    <button type="button" disabled={page <= 0} onClick={() => onPage(page - 1)}>Trang trước</button>
    <span>Trang {page + 1} / {Math.max(data.totalPages, 1)} ({data.totalElements} mục)</span>
    <button type="button" disabled={page + 1 >= data.totalPages} onClick={() => onPage(page + 1)}>Trang sau</button>
  </div>;
}

function Stats({ stats }) {
  if (!stats) return null;
  const { users, questions, matches, tournaments } = stats;
  const list = (obj) => Object.entries(obj || {}).map(([k, v]) => `${k}: ${v}`).join(', ') || 'chưa có';
  return <section>
    <h3>Thống kê</h3>
    <ul>
      <li>Người chơi: {users.players}; quản trị: {users.admins}; hoạt động: {users.active}; bị khóa: {users.locked}</li>
      <li>Câu hỏi: {questions.total} (đang dùng {questions.active}, tạm ẩn {questions.hidden}); dễ {questions.easy}, trung bình {questions.medium}, khó {questions.hard}</li>
      <li>Trận đấu theo trạng thái: {list(matches)}</li>
      <li>Giải đấu theo trạng thái: {list(tournaments)}</li>
    </ul>
  </section>;
}

function Questions({ token, onChanged }) {
  const [filters, setFilters] = useState({ id: '', search: '', difficulty: '', status: '' });
  const [applied, setApplied] = useState(filters);
  const [page, setPage] = useState(0);
  const [size, setSize] = useState(10);
  const [data, setData] = useState(null);
  const [form, setForm] = useState(EMPTY_FORM);
  const [error, setError] = useState('');
  const [busy, setBusy] = useState(false);

  const load = useCallback(async () => {
    try {
      setError('');
      const result = await api(`/admin/questions?${query({ page, size, ...applied })}`, token);
      setData(result);
      if (result.number !== page) setPage(result.number);
    } catch (e) { setError(e.message); }
  }, [token, page, size, applied]);
  useEffect(() => { load(); }, [load]);

  function applyFilters(e) {
    e.preventDefault();
    setPage(0);
    setApplied(filters);
  }

  function edit(q) {
    setForm({
      id: q.id, content: q.content, optionA: String(q.optionA), optionB: String(q.optionB),
      optionC: String(q.optionC), optionD: String(q.optionD), correctOption: q.correctOption,
      difficulty: q.difficulty, explanation: q.explanation, status: q.status,
    });
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  async function save(e) {
    e.preventDefault();
    const keys = ['optionA', 'optionB', 'optionC', 'optionD'];
    const values = keys.map((k) => (form[k].trim() === '' ? NaN : Number(form[k])));
    if (values.some((v) => !Number.isInteger(v))) { setError('Bốn lựa chọn phải là số nguyên.'); return; }
    if (new Set(values).size !== 4) { setError('Bốn lựa chọn phải khác nhau.'); return; }
    const body = {
      content: form.content, optionA: values[0], optionB: values[1], optionC: values[2], optionD: values[3],
      correctOption: form.correctOption, difficulty: form.difficulty, explanation: form.explanation,
      status: form.status,
    };
    setBusy(true);
    try {
      setError('');
      await api(form.id ? `/admin/questions/${form.id}` : '/admin/questions', token,
        { method: form.id ? 'PUT' : 'POST', body });
      setForm(EMPTY_FORM);
      await load();
      onChanged();
    } catch (err) { setError(err.message); }
    finally { setBusy(false); }
  }

  async function hide(q) {
    if (!window.confirm(`Ẩn câu hỏi #${q.id}? Lịch sử các trận đã chơi vẫn được giữ.`)) return;
    try {
      setError('');
      await api(`/admin/questions/${q.id}`, token, { method: 'DELETE' });
      await load();
      onChanged();
    } catch (err) { setError(err.message); }
  }

  const field = (key) => ({ value: form[key], onChange: (e) => setForm({ ...form, [key]: e.target.value }) });

  return <section>
    <h3>Ngân hàng câu hỏi</h3>
    {error && <p role="alert" className="error">{error}</p>}
    <form className="grid" onSubmit={save}>
      <label className="wide">Nội dung (ví dụ: 12 + 5 × 3 = ?)
        <input required maxLength={2000} {...field('content')} /></label>
      {['A', 'B', 'C', 'D'].map((c) => <label key={c}>Lựa chọn {c}
        <input required type="number" step="1" {...field(`option${c}`)} /></label>)}
      <label>Đáp án đúng
        <select {...field('correctOption')}>{['A', 'B', 'C', 'D'].map((c) => <option key={c}>{c}</option>)}</select></label>
      <label>Độ khó
        <select {...field('difficulty')}>{Object.entries(DIFFICULTY).map(([v, t]) => <option key={v} value={v}>{t}</option>)}</select></label>
      <label>Trạng thái
        <select {...field('status')}>{Object.entries(QUESTION_STATUS).map(([v, t]) => <option key={v} value={v}>{t}</option>)}</select></label>
      <label className="wide">Lời giải
        <input required maxLength={4000} {...field('explanation')} /></label>
      <div className="wide toolbar">
        <button type="submit" disabled={busy}>{form.id ? `Lưu câu hỏi #${form.id}` : 'Thêm câu hỏi'}</button>
        {form.id && <button type="button" onClick={() => setForm(EMPTY_FORM)}>Hủy sửa</button>}
      </div>
    </form>

    <form className="toolbar" onSubmit={applyFilters}>
      <input placeholder="ID" type="number" min="1" value={filters.id} onChange={(e) => setFilters({ ...filters, id: e.target.value })} />
      <input placeholder="Tìm theo nội dung" value={filters.search} onChange={(e) => setFilters({ ...filters, search: e.target.value })} />
      <select value={filters.difficulty} onChange={(e) => setFilters({ ...filters, difficulty: e.target.value })}>
        <option value="">Mọi độ khó</option>
        {Object.entries(DIFFICULTY).map(([v, t]) => <option key={v} value={v}>{t}</option>)}
      </select>
      <select value={filters.status} onChange={(e) => setFilters({ ...filters, status: e.target.value })}>
        <option value="">Mọi trạng thái</option>
        {Object.entries(QUESTION_STATUS).map(([v, t]) => <option key={v} value={v}>{t}</option>)}
      </select>
      <select value={size} onChange={(e) => { setPage(0); setSize(Number(e.target.value)); }}>
        {PAGE_SIZES.map((s) => <option key={s} value={s}>{s} mỗi trang</option>)}
        <option value={0}>Tất cả</option>
      </select>
      <button type="submit">Lọc</button>
    </form>

    <div className="table-wrap"><table>
      <thead><tr><th>ID</th><th>Nội dung</th><th>A</th><th>B</th><th>C</th><th>D</th><th>Đúng</th><th>Độ khó</th><th>Trạng thái</th><th></th></tr></thead>
      <tbody>{data?.items.map((q) => <tr key={q.id}>
        <td>{q.id}</td><td>{q.content}</td><td>{q.optionA}</td><td>{q.optionB}</td><td>{q.optionC}</td><td>{q.optionD}</td>
        <td>{q.correctOption}</td><td>{DIFFICULTY[q.difficulty] || q.difficulty}</td><td>{QUESTION_STATUS[q.status] || q.status}</td>
        <td className="actions">
          <button type="button" onClick={() => edit(q)}>Sửa</button>
          {q.status !== 'TAM_AN' && <button type="button" onClick={() => hide(q)}>Ẩn</button>}
        </td>
      </tr>)}</tbody>
    </table></div>
    {data && data.items.length === 0 && <p className="muted">Không có câu hỏi phù hợp.</p>}
    <Pager data={data} page={page} onPage={setPage} />
  </section>;
}

function Users({ token, onChanged }) {
  const [filters, setFilters] = useState({ id: '', search: '', role: '', status: '' });
  const [applied, setApplied] = useState(filters);
  const [page, setPage] = useState(0);
  const [size, setSize] = useState(10);
  const [data, setData] = useState(null);
  const [error, setError] = useState('');

  const load = useCallback(async () => {
    try {
      setError('');
      const result = await api(`/admin/users?${query({ page, size, ...applied })}`, token);
      setData(result);
      if (result.number !== page) setPage(result.number);
    } catch (e) { setError(e.message); }
  }, [token, page, size, applied]);
  useEffect(() => { load(); }, [load]);

  function applyFilters(e) {
    e.preventDefault();
    setPage(0);
    setApplied(filters);
  }

  async function toggle(u) {
    const status = u.status === 'KHOA' ? 'HOAT_DONG' : 'KHOA';
    if (status === 'KHOA' && !window.confirm(`Khóa tài khoản ${u.username}? Người này sẽ bị đăng xuất.`)) return;
    try {
      setError('');
      await api(`/admin/users/${u.id}/status`, token, { method: 'PUT', body: { status } });
      await load();
      onChanged();
    } catch (err) { setError(err.message); }
  }

  return <section>
    <h3>Người dùng</h3>
    {error && <p role="alert" className="error">{error}</p>}
    <form className="toolbar" onSubmit={applyFilters}>
      <input placeholder="ID" type="number" min="1" value={filters.id} onChange={(e) => setFilters({ ...filters, id: e.target.value })} />
      <input placeholder="Tên đăng nhập hoặc tên hiển thị" value={filters.search} onChange={(e) => setFilters({ ...filters, search: e.target.value })} />
      <select value={filters.role} onChange={(e) => setFilters({ ...filters, role: e.target.value })}>
        <option value="">Mọi vai trò</option><option value="USER">USER</option><option value="ADMIN">ADMIN</option>
      </select>
      <select value={filters.status} onChange={(e) => setFilters({ ...filters, status: e.target.value })}>
        <option value="">Mọi trạng thái</option>
        {Object.entries(USER_STATUS).map(([v, t]) => <option key={v} value={v}>{t}</option>)}
      </select>
      <select value={size} onChange={(e) => { setPage(0); setSize(Number(e.target.value)); }}>
        {PAGE_SIZES.map((s) => <option key={s} value={s}>{s} mỗi trang</option>)}
        <option value={0}>Tất cả</option>
      </select>
      <button type="submit">Lọc</button>
    </form>
    <div className="table-wrap"><table>
      <thead><tr><th>ID</th><th>Tên đăng nhập</th><th>Tên hiển thị</th><th>Email</th><th>Vai trò</th><th>Elo</th><th>Trạng thái</th><th></th></tr></thead>
      <tbody>{data?.items.map((u) => <tr key={u.id}>
        <td>{u.id}</td><td>{u.username}</td><td>{u.displayName}</td><td>{u.email}</td><td>{u.role}</td><td>{u.rating}</td>
        <td>{USER_STATUS[u.status] || u.status}</td>
        <td className="actions">{u.role !== 'ADMIN' &&
          <button type="button" onClick={() => toggle(u)}>{u.status === 'KHOA' ? 'Mở khóa' : 'Khóa'}</button>}</td>
      </tr>)}</tbody>
    </table></div>
    {data && data.items.length === 0 && <p className="muted">Không có người dùng phù hợp.</p>}
    <Pager data={data} page={page} onPage={setPage} />
  </section>;
}

export default function AdminPanel({ token }) {
  const [stats, setStats] = useState(null);
  const [error, setError] = useState('');

  const loadStats = useCallback(async () => {
    if (!token) return;
    try {
      setError('');
      setStats(await api('/admin/stats', token));
    } catch (e) { setError(e.message); }
  }, [token]);
  useEffect(() => { loadStats(); }, [loadStats]);

  if (!token) return <p className="muted">Cần đăng nhập bằng tài khoản quản trị để dùng phần này.</p>;
  return <div>
    <h2>Quản trị</h2>
    {error && <p role="alert" className="error">{error}</p>}
    <Stats stats={stats} />
    <Questions token={token} onChanged={loadStats} />
    <Users token={token} onChanged={loadStats} />
  </div>;
}