package vn.ptit.matharena.service;
import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.LongConsumer;
import jakarta.annotation.PreDestroy;
import org.slf4j.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import vn.ptit.matharena.dto.*;
import vn.ptit.matharena.entity.*;
import vn.ptit.matharena.game.*;
import vn.ptit.matharena.websocket.ConnectionHub;
import vn.ptit.matharena.dto.ApiException;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
@Service
public class ArenaService {
    private static final Logger log = LoggerFactory.getLogger(ArenaService.class);
    private final PersistenceService store;
    private final ConnectionHub hub;
    private final ClockSource clock;
    private record Search(long userId,int rating,long since,String mode,String type){}
    static final class Round {
        MatchQuestion question;long attemptId,openedNs,deadlineNs;Instant deadline;String option;Long elapsedNs;boolean correct;
        boolean answered(){return option!=null;}
    }
    static final class Player {
        long id;Map<String,Object> profile;int score,correctCount,index;long correctTimeNs;Long disconnectedNs;long penaltyUntilNs;Instant penaltyDeadline;Round round;
    }
    static final class Game {
        long id;String mode,type,phase="QUESTION",reason;Long roomId,bracketId,winner;Player[] players;
        List<MatchQuestion> questions;int index;long endNs,revealUntilNs;Instant endAt,revealAt;
        boolean endAfterReveal,playComplete,finished;Map<String,Object> reveal;
    }

    public ArenaService(PersistenceService store, ConnectionHub hub, ClockSource clock) {
        this.store=store; this.hub=hub; this.clock=clock;
    }
    // TODO(TV3): triển khai enqueue.
    private void enqueue(long user,LongConsumer action) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.enqueue (TV3).");
    }

    // TODO(TV3): triển khai dispatch.
    public void dispatch(long user,String type,JsonNode payload,String sessionId,int authVersion) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.dispatch (TV3).");
    }

    // TODO(TV3): triển khai requireSessionVersion.
    public synchronized void requireSessionVersion(long user,int authVersion) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.requireSessionVersion (TV3).");
    }

    // TODO(TV3): triển khai dispatchConnected.
    public void dispatchConnected(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.dispatchConnected (TV3).");
    }

    // TODO(TV3): triển khai dispatchDisconnected.
    public void dispatchDisconnected(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.dispatchDisconnected (TV3).");
    }

    // TODO(TV3): triển khai connectedAt.
    private synchronized void connectedAt(long user,long receivedNs) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.connectedAt (TV3).");
    }

    // TODO(TV3): triển khai disconnectedAt.
    private synchronized void disconnectedAt(long user,long receivedNs) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.disconnectedAt (TV3).");
    }

    // TODO(TV3): triển khai state.
    public synchronized Map<String,Object> state(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.state (TV3).");
    }

    // TODO(TV3): triển khai sendState.
    private void sendState(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.sendState (TV3).");
    }

    // TODO(TV3): triển khai broadcast.
    private void broadcast(Game g) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.broadcast (TV3).");
    }

    // TODO(TV1): triển khai broadcastRoom.
    private void broadcastRoom(Room r) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.broadcastRoom (TV1).");
    }

    // TODO(TV2): triển khai gameFor.
    private Game gameFor(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.gameFor (TV2).");
    }

    // TODO(TV2): triển khai player.
    private Player player(Game g,long id) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.player (TV2).");
    }

    // TODO(TV3): triển khai requireFree.
    private void requireFree(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.requireFree (TV3).");
    }

    // TODO(TV1): triển khai createRoom.
    public synchronized Map<String,Object> createRoom(long user,String mode) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.createRoom (TV1).");
    }

    // TODO(TV1): triển khai joinRoom.
    public synchronized Map<String,Object> joinRoom(long user,String code) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.joinRoom (TV1).");
    }

    // TODO(TV1): triển khai leaveRoom.
    public synchronized void leaveRoom(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.leaveRoom (TV1).");
    }

    // TODO(TV3): triển khai command.
    private synchronized void command(long user,String type,JsonNode payload,long receivedNs) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.command (TV3).");
    }

    // TODO(TV3): triển khai command.
    private synchronized void command(long user,String type,JsonNode payload,long receivedNs,String sessionId) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.command (TV3).");
    }

    // TODO(TV1): triển khai startRoom.
    private void startRoom(long user) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.startRoom (TV1).");
    }

    // TODO(TV2): triển khai start.
    private void start(String mode,String type,Long room,Long bracket,long a,long b) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.start (TV2).");
    }

    // TODO(TV2): triển khai issue.
    private Round issue(Game g,Player p,MatchQuestion q,long opened,long duration,Instant deadline) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.issue (TV2).");
    }

    // TODO(TV2): triển khai openClassic.
    private void openClassic(Game g) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.openClassic (TV2).");
    }

    // TODO(TV2): triển khai openSpeed.
    private void openSpeed(Game g,Player p) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.openSpeed (TV2).");
    }

    // TODO(TV2): triển khai answer.
    private void answer(long user,long match,long question,String option,long receivedNs) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.answer (TV2).");
    }

    // TODO(TV2): triển khai applyScore.
    private void applyScore(Player p,Round r,int points,boolean expired) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.applyScore (TV2).");
    }

    // TODO(TV2): triển khai resolveClassic.
    private void resolveClassic(Game g) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.resolveClassic (TV2).");
    }

    // TODO(TV2): triển khai naturalEnd.
    private void naturalEnd(Game g) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.naturalEnd (TV2).");
    }

    // TODO(TV3): triển khai checkDisconnect.
    private boolean checkDisconnect(Game g,long now) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.checkDisconnect (TV3).");
    }

    // TODO(TV2 + TV3 + TV4): triển khai finish.
    private void finish(Game g,String status,Long winner,String reason) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.finish (TV2 + TV3 + TV4).");
    }

    // TODO(TV2): triển khai gameView.
    private Map<String,Object> gameView(Game g,long viewer) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.gameView (TV2).");
    }

    // TODO(TV3): triển khai searchMatch.
    private void searchMatch(long user,String mode) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.searchMatch (TV3).");
    }

    // TODO(TV3): triển khai matchQueue.
    private void matchQueue() {
        throw new ApiException(501, "Chưa triển khai: ArenaService.matchQueue (TV3).");
    }

    public synchronized Map<String,Object> createTournament(long user,String name,int capacity) {
        Tournament t = store.createTournament(user, name, capacity, clock.instant());
        return store.tournamentViewFor(t.id, user);
    }

    public synchronized Map<String,Object> joinTournament(long user,String code) {
        Tournament t = store.joinTournament(user, code, clock.instant());
        notifyTournament(t.id);
        return store.tournamentViewFor(t.id, user);
    }

    public synchronized void cancelTournament(long user,long id) {
        // Giải bị xóa nên danh sách người nhận được lấy từ kết quả của hàm hủy.
        List<Long> recipients = store.cancelTournament(id, user);
        notifyUsers(recipients, id);
    }

    public synchronized void leaveTournament(long user,long id) {
        // Người rời giải cũng nhận cập nhật, nên lấy danh sách trước khi gỡ đăng ký.
        List<Long> recipients = tournamentRecipients(id);
        store.leaveTournament(id, user);
        notifyUsers(recipients, id);
    }

    public synchronized void startTournament(long user,long id) {
        // Thành viên cần trực tuyến. Kiểm tra "không bận" (đang ở trận hoặc hàng chờ khác) thuộc requireFree của TV3.
        for (TournamentMember m : store.tournamentMembers(id)) {
            if (!onlineOrUnknown(m.userId)) {
                throw new ApiException(409, "Có thành viên đang không trực tuyến, chưa thể bắt đầu giải.");
            }
        }
        store.startTournament(id, user, clock.instant());
        notifyTournament(id);
        // Các trận ở nhánh đã đủ hai người do bộ lập lịch (TV3) gọi store.readyBrackets() rồi start(...) của TV2.
    }

    /** ConnectionHub chưa triển khai (501) thì coi như chưa biết, không chặn thao tác. */
    private boolean onlineOrUnknown(long user) {
        try {
            return hub.online(user);
        } catch (ApiException e) {
            if (e.status == 501) return true;
            throw e;
        }
    }

    private void notifyTournament(long id) {
        notifyUsers(tournamentRecipients(id), id);
    }

    private List<Long> tournamentRecipients(long id) {
        Tournament t = store.tournament(id);
        LinkedHashSet<Long> recipients = new LinkedHashSet<>();
        recipients.add(t.ownerId);
        for (TournamentMember m : store.tournamentMembers(id)) recipients.add(m.userId);
        return new ArrayList<>(recipients);
    }

    /** Báo TOURNAMENT_UPDATED để client tải lại giải. Lỗi gửi không được làm hỏng thao tác đã lưu. */
    private void notifyUsers(Collection<Long> users,long tournamentId) {
        for (long user : users) {
            try {
                hub.send(user, "TOURNAMENT_UPDATED", Views.map("id", tournamentId));
            } catch (ApiException e) {
                if (e.status != 501) log.warn("Không gửi được TOURNAMENT_UPDATED tới {}: {}", user, e.getMessage());
            } catch (RuntimeException e) {
                log.warn("Không gửi được TOURNAMENT_UPDATED tới {}: {}", user, e.getMessage());
            }
        }
    }

    // TODO(TV3): triển khai scheduledTick.
    public void scheduledTick() {
        // TV3 chỉ bật @Scheduled sau khi hàng đợi và tickAt đã được triển khai.
    }

    // TODO(TV3): triển khai tickAt.
    private synchronized void tickAt(long now) {
        throw new ApiException(501, "Chưa triển khai: ArenaService.tickAt (TV3).");
    }

}