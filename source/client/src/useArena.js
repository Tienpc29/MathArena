// TODO(TV3): vé một lần 30 giây, heartbeat 10 giây, version, reconnect, tiếp quản tab.
// Giữ chữ ký hook để các màn hình có thể tích hợp độc lập.
export function useArena(token, notify = () => {}) {
  return {
    state: null,
    connection: 'not-implemented',
    offset: 0,
    tournamentVersion: 0,
    send() { notify('Kết nối thi đấu chưa triển khai.'); return false; },
    async refreshState() { throw new Error('TODO(TV3): refreshState'); },
    reconnect() { notify('Kết nối lại chưa triển khai.'); },
  };
}
