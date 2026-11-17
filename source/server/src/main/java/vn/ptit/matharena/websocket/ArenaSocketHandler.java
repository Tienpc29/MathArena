package vn.ptit.matharena.websocket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class ArenaSocketHandler extends TextWebSocketHandler {
    @Override public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        // TODO(TV3): nối ConnectionHub và ArenaService, kiểm tra phiên xác thực.
        session.close(new CloseStatus(1008, "WebSocket chua trien khai"));
    }
    @Override protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        // TODO(TV3): parse JSON, giới hạn tần suất, PING/PONG, chuyển lệnh qua FIFO.
        // Phối hợp TV1 với SAN_SANG/BAT_DAU_TRAN; TV2 với GUI_DAP_AN/BO_CUOC.
    }
    @Override public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        // TODO(TV3): chỉ gỡ đúng session, báo mất kết nối và tính hạn 15 giây.
    }
}
