package vn.ptit.matharena.service;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.ptit.matharena.dto.*;
import vn.ptit.matharena.entity.*;
import vn.ptit.matharena.game.Rules;
import vn.ptit.matharena.game.MathExpression;
import vn.ptit.matharena.dto.ApiException;
import vn.ptit.matharena.game.TieBreak;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
@Service
@Transactional
public class PersistenceService {
    @PersistenceContext private EntityManager em;
    public record CreatedMatch(Match match, List<MatchQuestion> questions) {}

    private static final Set<String> DIFFICULTIES = Set.of("DE", "TRUNG_BINH", "KHO");
    private static final Set<String> QUESTION_STATUSES = Set.of("DANG_DUNG", "TAM_AN");
    private static final Set<String> USER_STATUSES = Set.of("HOAT_DONG", "KHOA");
    private static final Set<String> ROLES = Set.of("USER", "ADMIN");
    private static final Set<Integer> PAGE_SIZES = Set.of(0, 10, 25, 50, 100);
    private static final int MAX_SEARCH_LENGTH = 120;
    private static final String CODE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final java.security.SecureRandom RANDOM = new java.security.SecureRandom();
    private static final java.util.regex.Pattern PURE_EXPRESSION =
            java.util.regex.Pattern.compile("[0-9+\\-*/×÷−().=?\\s]+");

    // TODO(TV1): triển khai user.
    public User user(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.user (TV1).");
    }

    // TODO(TV1): triển khai requireActive.
    public void requireActive(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.requireActive (TV1).");
    }

    // TODO(TV1): triển khai requirePlayer.
    public void requirePlayer(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.requirePlayer (TV1).");
    }

    // TODO(TV1): triển khai roomFor.
    public Room roomFor(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomFor (TV1).");
    }

    // TODO(TV1): triển khai room.
    public Room room(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.room (TV1).");
    }

    // TODO(TV1): triển khai createRoom.
    public Room createRoom(long owner,String mode,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createRoom (TV1).");
    }

    // TODO(TV1): triển khai joinRoom.
    public Room joinRoom(long player,String code,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.joinRoom (TV1).");
    }

    // TODO(TV1): triển khai roomMembers.
    public List<RoomMember> roomMembers(long room) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomMembers (TV1).");
    }

    // TODO(TV1): triển khai ready.
    public Room ready(long player,boolean ready) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.ready (TV1).");
    }

    // TODO(TV1): triển khai leaveRoom.
    public void leaveRoom(long player) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.leaveRoom (TV1).");
    }

    // TODO(TV1): triển khai roomView.
    public Map<String,Object> roomView(Room r) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomView (TV1).");
    }

    // TODO(TV2): triển khai createMatch.
    public CreatedMatch createMatch(String mode,String type,Long roomId,Long bracketId,long a,long b,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createMatch (TV2).");
    }

    // TODO(TV2): triển khai appendQuestion.
    public MatchQuestion appendQuestion(long matchId,int order) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.appendQuestion (TV2).");
    }

    // TODO(TV2): triển khai issue.
    public Attempt issue(long question,long user,Instant now,Instant deadline) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.issue (TV2).");
    }

    // TODO(TV2): triển khai accept.
    public boolean accept(long id,String option,long elapsed,Instant at) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.accept (TV2).");
    }

    // TODO(TV2): triển khai score.
    public void score(long attemptId,boolean correct,int points,boolean expired) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.score (TV2).");
    }

    // TODO(TV3): triển khai connection.
    public void connection(long match,long player,Instant at) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.connection (TV3).");
    }

    // TODO(TV2 + TV3 + TV4): triển khai finish.
    public boolean finish(long matchId,String status,Long winner,String reason,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.finish (TV2 + TV3 + TV4).");
    }

    // TODO(TV2 + TV4): triển khai recoverInterrupted.
    public void recoverInterrupted() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.recoverInterrupted (TV2 + TV4).");
    }

    // TODO(TV1): triển khai profile.
    public Map<String,Object> profile(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.profile (TV1).");
    }

    // TODO(TV3): triển khai rankings.
    public List<Map<String,Object>> rankings() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.rankings (TV3).");
    }

    // TODO(TV2): triển khai history.
    public List<Map<String,Object>> history(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.history (TV2).");
    }

    // TODO(TV2): triển khai matchDetail.
    public Map<String,Object> matchDetail(long id,long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.matchDetail (TV2).");
    }

    // ---------------------------------------------------------------------
    // TV4: giải đấu
    // ---------------------------------------------------------------------

    public Tournament createTournament(long owner,String name,int capacity,Instant now) {
        activePlayer(owner);
        String clean = name == null ? "" : name.trim();
        if (clean.isEmpty()) throw ApiException.bad("Tên giải không được để trống.");
        if (clean.length() > 120) throw ApiException.bad("Tên giải tối đa 120 ký tự.");
        if (capacity != 4 && capacity != 8) throw ApiException.bad("Giải đấu chỉ có 4 hoặc 8 người.");
        Tournament t = new Tournament();
        t.code = newTournamentCode();
        t.name = clean;
        t.ownerId = owner;
        t.capacity = capacity;
        t.status = "CHO";
        t.createdAt = now;
        em.persist(t);
        return t;
    }

    public Tournament tournament(long id) {
        Tournament t = em.find(Tournament.class, id);
        if (t == null) throw ApiException.missing();
        return t;
    }

    public Tournament joinTournament(long userId,String code,Instant now) {
        activePlayer(userId);
        String normalized = code == null ? "" : code.trim().toUpperCase();
        if (normalized.isEmpty()) throw ApiException.bad("Vui lòng nhập mã giải đấu.");
        List<Tournament> found = em.createQuery("select t from Tournament t where t.code = :code", Tournament.class)
                .setParameter("code", normalized)
                .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                .getResultList();
        if (found.isEmpty()) throw new ApiException(404, "Không tìm thấy giải đấu với mã này.");
        Tournament t = found.get(0);
        if (!"CHO".equals(t.status)) throw new ApiException(409, "Giải đã bắt đầu hoặc đã kết thúc.");
        if (findMember(t.id, userId) != null) throw new ApiException(409, "Bạn đã đăng ký giải này.");
        long members = em.createQuery("select count(m) from TournamentMember m where m.tournamentId = :id", Long.class)
                .setParameter("id", t.id).getSingleResult();
        if (members >= t.capacity) throw new ApiException(409, "Giải đã đủ người.");
        Number maxOrder = em.createQuery(
                "select coalesce(max(m.registrationOrder), 0) from TournamentMember m where m.tournamentId = :id", Number.class)
                .setParameter("id", t.id).getSingleResult();
        TournamentMember m = new TournamentMember();
        m.tournamentId = t.id;
        m.userId = userId;
        m.registrationOrder = maxOrder.intValue() + 1;
        m.status = "DANG_KY";
        m.joinedAt = now;
        em.persist(m);
        return t;
    }

    public List<TournamentMember> tournamentMembers(long id) {
        return em.createQuery("select m from TournamentMember m where m.tournamentId = :id order by m.registrationOrder",
                TournamentMember.class).setParameter("id", id).getResultList();
    }

    /** Hủy giải đang chờ: xóa đăng ký rồi xóa giải. Trả về người cần nhận thông báo (chủ giải và thành viên). */
    public List<Long> cancelTournament(long id,long owner) {
        Tournament t = lockTournament(id);
        activePlayer(owner);
        if (t.ownerId != owner) throw new ApiException(403, "Chỉ chủ giải mới được hủy giải.");
        requireWaiting(t);
        List<TournamentMember> members = tournamentMembers(id);
        LinkedHashSet<Long> recipients = new LinkedHashSet<>();
        recipients.add(t.ownerId);
        for (TournamentMember m : members) recipients.add(m.userId);
        for (TournamentMember m : members) em.remove(m);
        em.flush();
        em.remove(t);
        return new ArrayList<>(recipients);
    }

    public void leaveTournament(long id,long user) {
        Tournament t = lockTournament(id);
        activePlayer(user);
        if (t.ownerId == user) throw ApiException.bad("Chủ giải phải dùng chức năng hủy giải.");
        requireWaiting(t);
        TournamentMember m = findMember(id, user);
        if (m == null) throw ApiException.bad("Bạn chưa đăng ký giải này.");
        em.remove(m);
    }

    public void startTournament(long id,long owner,Instant now) {
        Tournament t = lockTournament(id);
        activePlayer(owner);
        if (t.ownerId != owner) throw new ApiException(403, "Chỉ chủ giải mới được bắt đầu giải.");
        requireWaiting(t);
        List<TournamentMember> members = tournamentMembers(id);
        if (members.size() != t.capacity) {
            throw new ApiException(409, "Giải chưa đủ " + t.capacity + " người (hiện có " + members.size() + ").");
        }
        for (TournamentMember m : members) {
            User u = em.find(User.class, m.userId);
            if (u == null || !"HOAT_DONG".equals(u.status)) {
                throw new ApiException(409, "Có thành viên không còn hoạt động, không thể bắt đầu giải.");
            }
        }
        // Vòng 1 ghép cặp theo thứ tự đăng ký; các vòng sau tạo sẵn nhánh trống.
        int rounds = t.capacity == 4 ? 2 : 3;
        for (int round = 1; round <= rounds; round++) {
            int pairs = t.capacity >> round;
            for (int position = 1; position <= pairs; position++) {
                Bracket b = new Bracket();
                b.tournamentId = id;
                b.round = round;
                b.position = position;
                b.status = "CHO";
                if (round == 1) {
                    b.playerOne = members.get((position - 1) * 2).userId;
                    b.playerTwo = members.get((position - 1) * 2 + 1).userId;
                }
                em.persist(b);
            }
        }
        for (TournamentMember m : members) m.status = "DANG_DAU";
        t.status = "DANG_DAU";
        t.startedAt = now;
    }

    /** Các cặp đã đủ hai người, đang chờ bắt đầu (hoặc chờ đấu lại) của những giải đang diễn ra. */
    public List<Bracket> readyBrackets() {
        return em.createQuery("select b from Bracket b where b.status in ('CHO','CHO_DAU_LAI') "
                + "and b.playerOne is not null and b.playerTwo is not null "
                + "and b.tournamentId in (select t.id from Tournament t where t.status = 'DANG_DAU') "
                + "order by b.tournamentId, b.round, b.position", Bracket.class).getResultList();
    }

    public Map<String,Object> tournamentView(long id) {
        Tournament t = tournament(id);
        List<Map<String,Object>> members = new ArrayList<>();
        for (TournamentMember m : tournamentMembers(id)) {
            User u = em.find(User.class, m.userId);
            members.add(Views.map("userId", m.userId, "displayName", u == null ? null : u.displayName,
                    "avatar", u == null ? null : u.avatar, "rating", u == null ? 0 : u.rating,
                    "order", m.registrationOrder, "status", m.status));
        }
        List<Map<String,Object>> brackets = new ArrayList<>();
        for (Bracket b : em.createQuery("select b from Bracket b where b.tournamentId = :id order by b.round, b.position",
                Bracket.class).setParameter("id", id).getResultList()) {
            brackets.add(Views.map("id", b.id, "round", b.round, "position", b.position,
                    "playerOne", b.playerOne, "playerTwo", b.playerTwo, "winnerId", b.winnerId, "status", b.status));
        }
        Map<String,Object> champion = null;
        if (t.championId != null) {
            User u = em.find(User.class, t.championId);
            champion = Views.map("userId", t.championId, "displayName", u == null ? null : u.displayName);
        }
        return Views.map("id", t.id, "code", t.code, "name", t.name, "capacity", t.capacity, "status", t.status,
                "ownerId", t.ownerId, "memberCount", members.size(), "members", members, "brackets", brackets,
                "champion", champion, "createdAt", t.createdAt, "startedAt", t.startedAt, "endedAt", t.endedAt);
    }

    public Map<String,Object> tournamentViewFor(long id,long viewer) {
        Tournament t = tournament(id);
        boolean member = findMember(id, viewer) != null;
        if (!member && t.ownerId != viewer) throw ApiException.missing();
        Map<String,Object> view = tournamentView(id);
        view.put("isOwner", t.ownerId == viewer);
        view.put("isMember", member);
        return view;
    }

    public List<Map<String,Object>> tournaments(long viewer) {
        List<Tournament> list = em.createQuery("select t from Tournament t where t.status <> 'HUY' and "
                + "(t.ownerId = :viewer or t.id in (select m.tournamentId from TournamentMember m where m.userId = :viewer)) "
                + "order by t.id desc", Tournament.class).setParameter("viewer", viewer).getResultList();
        List<Map<String,Object>> result = new ArrayList<>();
        for (Tournament t : list) {
            long members = em.createQuery("select count(m) from TournamentMember m where m.tournamentId = :id", Long.class)
                    .setParameter("id", t.id).getSingleResult();
            result.add(Views.map("id", t.id, "code", t.code, "name", t.name, "capacity", t.capacity, "status", t.status,
                    "ownerId", t.ownerId, "memberCount", members, "isOwner", t.ownerId == viewer,
                    "isMember", findMember(t.id, viewer) != null, "championId", t.championId,
                    "createdAt", t.createdAt));
        }
        return result;
    }
    // ---------------------------------------------------------------------
    // TV4: chuyển vòng, phân định hòa, phục hồi nhánh. TV2 gọi các hàm này trong finish/recoverInterrupted.
    // ---------------------------------------------------------------------

    /** status: WINNER (có winnerId), REMATCH (đấu lại), CONTINUE (cần thêm câu phụ). */
    public record TieDecision(String status, Long winnerId) {}

    public TieDecision resolveTie(long matchId) {
        List<Participant> players = em.createQuery(
                "select p from Participant p where p.matchId = :m order by p.position", Participant.class)
                .setParameter("m", matchId).getResultList();
        if (players.size() != 2) throw ApiException.bad("Trận phải có đúng hai người chơi.");
        List<MatchQuestion> extras = em.createQuery(
                "select q from MatchQuestion q where q.matchId = :m and q.kind = 'PHU' order by q.orderNumber",
                MatchQuestion.class).setParameter("m", matchId).getResultList();

        Map<String,Attempt> attempts = new HashMap<>();
        if (!extras.isEmpty()) {
            List<Long> ids = extras.stream().map(q -> q.id).toList();
            for (Attempt a : em.createQuery("select a from Attempt a where a.matchQuestionId in :ids", Attempt.class)
                    .setParameter("ids", ids).getResultList()) {
                attempts.put(a.matchQuestionId + ":" + a.userId, a);
            }
        }
        // Chỉ tính các câu phụ mà cả hai người đã được chấm xong, theo thứ tự liên tiếp.
        List<TieBreak.Answer> first = new ArrayList<>();
        List<TieBreak.Answer> second = new ArrayList<>();
        for (MatchQuestion q : extras) {
            Attempt x = attempts.get(q.id + ":" + players.get(0).userId);
            Attempt y = attempts.get(q.id + ":" + players.get(1).userId);
            if (x == null || y == null || !x.scored || !y.scored) break;
            first.add(answerOf(x));
            second.add(answerOf(y));
        }
        Participant p1 = players.get(0);
        Participant p2 = players.get(1);
        TieBreak.Outcome outcome = TieBreak.decide(
                new TieBreak.Side(first, p1.correctCount, p1.correctTimeNs),
                new TieBreak.Side(second, p2.correctCount, p2.correctTimeNs));
        return switch (outcome) {
            case A -> new TieDecision("WINNER", p1.userId);
            case B -> new TieDecision("WINNER", p2.userId);
            case REMATCH -> new TieDecision("REMATCH", null);
            case CONTINUE -> new TieDecision("CONTINUE", null);
        };
    }

    private static TieBreak.Answer answerOf(Attempt a) {
        boolean correct = Boolean.TRUE.equals(a.correct);
        long elapsed = a.elapsedNs != null ? a.elapsedNs : Long.MAX_VALUE / 4;
        return new TieBreak.Answer(correct, elapsed);
    }

    /** Ghi người thắng của cặp, loại người thua, đưa người thắng lên vòng sau; chung kết thì chốt nhà vô địch. Trả về mã giải để thông báo. */
    public long advanceBracket(long bracketId,long winnerId,Instant now) {
        Bracket probe = em.find(Bracket.class, bracketId);
        if (probe == null) throw ApiException.missing();
        Tournament t = lockTournament(probe.tournamentId);
        Bracket b = em.find(Bracket.class, bracketId, LockModeType.PESSIMISTIC_WRITE);
        if ("HOAN_THANH".equals(b.status)) {
            if (Long.valueOf(winnerId).equals(b.winnerId)) return t.id;
            throw new ApiException(409, "Cặp đấu đã có người thắng khác.");
        }
        if (!"DANG_DAU".equals(t.status)) throw new ApiException(409, "Giải không còn diễn ra.");
        Long winner = winnerId;
        if (!winner.equals(b.playerOne) && !winner.equals(b.playerTwo)) {
            throw ApiException.bad("Người thắng không thuộc cặp đấu này.");
        }
        Long loser = winner.equals(b.playerOne) ? b.playerTwo : b.playerOne;
        b.winnerId = winner;
        b.status = "HOAN_THANH";
        TournamentMember loserMember = loser == null ? null : findMember(t.id, loser);
        if (loserMember != null) loserMember.status = "BI_LOAI";

        int rounds = t.capacity == 4 ? 2 : 3;
        if (b.round >= rounds) {
            t.championId = winner;
            t.status = "KET_THUC";
            t.endedAt = now;
            TournamentMember champion = findMember(t.id, winner);
            if (champion != null) champion.status = "VO_DICH";
        } else {
            List<Bracket> next = em.createQuery("select n from Bracket n where n.tournamentId = :t "
                    + "and n.round = :r and n.position = :p", Bracket.class)
                    .setParameter("t", t.id).setParameter("r", b.round + 1)
                    .setParameter("p", (b.position + 1) / 2).setLockMode(LockModeType.PESSIMISTIC_WRITE)
                    .getResultList();
            if (next.isEmpty()) throw new ApiException(500, "Không tìm thấy cặp đấu vòng sau.");
            if (b.position % 2 == 1) next.get(0).playerOne = winner; else next.get(0).playerTwo = winner;
        }
        return t.id;
    }

    /** Hòa không phân định được: đưa cặp sang chờ đấu lại (dùng câu hỏi mới, lan_thu tăng lên). */
    public void bracketRematch(long bracketId) {
        Bracket b = em.find(Bracket.class, bracketId, LockModeType.PESSIMISTIC_WRITE);
        if (b == null) throw ApiException.missing();
        if (!"HOAN_THANH".equals(b.status)) b.status = "CHO_DAU_LAI";
    }

    /** Số lan_thu cho trận tiếp theo của cặp (cột lan_thu có ràng buộc duy nhất theo cặp). */
    public int nextAttemptNumber(long bracketId) {
        Number max = em.createQuery("select coalesce(max(m.attemptNumber), 0) from Match m where m.bracketId = :b",
                Number.class).setParameter("b", bracketId).getSingleResult();
        return max.intValue() + 1;
    }

    /** Sau khi khởi động lại: cặp đang đấu bị gián đoạn thì chờ đấu lại; cặp chưa bắt đầu giữ CHO. */
    public int recoverTournamentBrackets() {
        return em.createQuery("update Bracket b set b.status = 'CHO_DAU_LAI' where b.status = 'DANG_DAU'")
                .executeUpdate();
    }
    private User activePlayer(long id) {
        User u = em.find(User.class, id);
        if (u == null) throw ApiException.missing();
        if (!"HOAT_DONG".equals(u.status)) throw new ApiException(403, "Tài khoản đang bị khóa.");
        if (!"USER".equals(u.role)) throw new ApiException(403, "Tài khoản quản trị không tham gia giải đấu.");
        return u;
    }

    private Tournament lockTournament(long id) {
        Tournament t = em.find(Tournament.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (t == null) throw ApiException.missing();
        return t;
    }

    private TournamentMember findMember(long tournamentId, long userId) {
        List<TournamentMember> list = em.createQuery(
                "select m from TournamentMember m where m.tournamentId = :t and m.userId = :u", TournamentMember.class)
                .setParameter("t", tournamentId).setParameter("u", userId).getResultList();
        return list.isEmpty() ? null : list.get(0);
    }

    private void requireWaiting(Tournament t) {
        long brackets = em.createQuery("select count(b) from Bracket b where b.tournamentId = :id", Long.class)
                .setParameter("id", t.id).getSingleResult();
        if (!"CHO".equals(t.status) || brackets > 0) {
            throw new ApiException(409, "Giải đã bắt đầu hoặc đã kết thúc, không thể thực hiện thao tác này.");
        }
    }

    private String newTournamentCode() {
        for (int attempt = 0; attempt < 30; attempt++) {
            StringBuilder code = new StringBuilder();
            for (int i = 0; i < 6; i++) code.append(CODE_ALPHABET.charAt(RANDOM.nextInt(CODE_ALPHABET.length())));
            long used = em.createQuery("select count(t) from Tournament t where t.code = :c", Long.class)
                    .setParameter("c", code.toString()).getSingleResult();
            if (used == 0) return code.toString();
        }
        throw new ApiException(500, "Không tạo được mã giải đấu, vui lòng thử lại.");
    }

    // ---------------------------------------------------------------------
    // TV4: quản trị
    // ---------------------------------------------------------------------

    public Map<String,Object> adminUsers(int page,int size,Long id,String role,String status,String search) {
        checkPaging(page, size, id, search);
        StringBuilder where = new StringBuilder(" where 1=1");
        Map<String,Object> params = new HashMap<>();
        if (id != null) {
            where.append(" and u.id = :id");
            params.put("id", id);
        }
        if (role != null && !role.isBlank()) {
            if (!ROLES.contains(role)) throw ApiException.bad("Vai trò không hợp lệ.");
            where.append(" and u.role = :role");
            params.put("role", role);
        }
        if (status != null && !status.isBlank()) {
            if (!USER_STATUSES.contains(status)) throw ApiException.bad("Trạng thái tài khoản không hợp lệ.");
            where.append(" and u.status = :status");
            params.put("status", status);
        }
        if (search != null && !search.isBlank()) {
            where.append(" and (lower(u.username) like :search escape '!'")
                 .append(" or lower(u.displayName) like :search escape '!')");
            params.put("search", likePattern(search));
        }

        TypedQuery<Long> countQuery = em.createQuery("select count(u) from User u" + where, Long.class);
        for (Map.Entry<String,Object> p : params.entrySet()) countQuery.setParameter(p.getKey(), p.getValue());
        long total = countQuery.getSingleResult();
        int totalPages = totalPagesOf(total, size);
        int number = clampPage(page, totalPages);

        TypedQuery<User> listQuery = em.createQuery("select u from User u" + where + " order by u.id desc", User.class);
        for (Map.Entry<String,Object> p : params.entrySet()) listQuery.setParameter(p.getKey(), p.getValue());
        if (size > 0) {
            listQuery.setFirstResult(number * size);
            listQuery.setMaxResults(size);
        }
        List<Map<String,Object>> items = new ArrayList<>();
        for (User u : listQuery.getResultList()) items.add(Views.self(u));
        return pageMap(items, number, size, total, totalPages);
    }

    public void userStatus(long id,String status,long admin) {
        if (status == null || !USER_STATUSES.contains(status)) {
            throw ApiException.bad("Trạng thái tài khoản không hợp lệ.");
        }
        if (id == admin) throw ApiException.bad("Không thể đổi trạng thái của chính mình.");
        User u = em.find(User.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (u == null) throw ApiException.missing();
        if ("ADMIN".equals(u.role)) throw ApiException.bad("Không thể khóa hoặc mở khóa tài khoản quản trị.");
        if (status.equals(u.status)) return;
        u.status = status;
        // Khóa tài khoản thì vô hiệu hóa JWT và vé WebSocket đang có.
        if ("KHOA".equals(status)) u.authVersion++;
        u.updatedAt = Instant.now();
    }

    public Map<String,Object> adminQuestions(int page,int size,Long id,String difficulty,String status,String search) {
        checkPaging(page, size, id, search);
        StringBuilder where = new StringBuilder(" where 1=1");
        Map<String,Object> params = new HashMap<>();
        if (id != null) {
            where.append(" and q.id = :id");
            params.put("id", id);
        }
        if (difficulty != null && !difficulty.isBlank()) {
            if (!DIFFICULTIES.contains(difficulty)) throw ApiException.bad("Độ khó không hợp lệ.");
            where.append(" and q.difficulty = :difficulty");
            params.put("difficulty", difficulty);
        }
        if (status != null && !status.isBlank()) {
            if (!QUESTION_STATUSES.contains(status)) throw ApiException.bad("Trạng thái câu hỏi không hợp lệ.");
            where.append(" and q.status = :status");
            params.put("status", status);
        }
        if (search != null && !search.isBlank()) {
            where.append(" and lower(q.content) like :search escape '!'");
            params.put("search", likePattern(search));
        }

        TypedQuery<Long> countQuery = em.createQuery("select count(q) from Question q" + where, Long.class);
        for (Map.Entry<String,Object> p : params.entrySet()) countQuery.setParameter(p.getKey(), p.getValue());
        long total = countQuery.getSingleResult();
        int totalPages = totalPagesOf(total, size);
        int number = clampPage(page, totalPages);

        TypedQuery<Question> listQuery = em.createQuery(
                "select q from Question q" + where + " order by q.id desc", Question.class);
        for (Map.Entry<String,Object> p : params.entrySet()) listQuery.setParameter(p.getKey(), p.getValue());
        if (size > 0) {
            listQuery.setFirstResult(number * size);
            listQuery.setMaxResults(size);
        }
        List<Map<String,Object>> items = new ArrayList<>();
        for (Question q : listQuery.getResultList()) items.add(Views.adminQuestion(q));
        return pageMap(items, number, size, total, totalPages);
    }

    public Question saveQuestion(Long id,Question input) {
        if (input == null) throw ApiException.bad("Thiếu dữ liệu câu hỏi.");
        String content = input.content == null ? "" : input.content.trim();
        if (content.isEmpty()) throw ApiException.bad("Nội dung câu hỏi không được để trống.");
        String explanation = input.explanation == null ? "" : input.explanation.trim();
        if (explanation.isEmpty()) throw ApiException.bad("Lời giải không được để trống.");

        int[] options = {input.optionA, input.optionB, input.optionC, input.optionD};
        if (Arrays.stream(options).distinct().count() != 4) {
            throw ApiException.bad("Bốn lựa chọn phải là bốn số nguyên khác nhau.");
        }
        if (input.correctOption == null || input.correctOption.length() != 1
                || "ABCD".indexOf(input.correctOption) < 0) {
            throw ApiException.bad("Đáp án đúng phải là A, B, C hoặc D.");
        }
        int correctIndex = "ABCD".indexOf(input.correctOption);
        if (input.difficulty == null || !DIFFICULTIES.contains(input.difficulty)) {
            throw ApiException.bad("Độ khó không hợp lệ.");
        }
        String status = input.status == null || input.status.isBlank() ? null : input.status;
        if (status != null && !QUESTION_STATUSES.contains(status)) {
            throw ApiException.bad("Trạng thái câu hỏi không hợp lệ.");
        }

        // Nội dung là biểu thức thuần (ví dụ "12 + 5 × 3 = ?") thì đáp án đúng phải khớp giá trị biểu thức.
        String expression = expressionOf(content);
        if (expression != null) {
            int value = MathExpression.evaluate(expression);
            if (options[correctIndex] != value) {
                throw ApiException.bad("Đáp án đúng không khớp: biểu thức có giá trị " + value + ".");
            }
        }

        Instant now = Instant.now();
        Question q;
        if (id == null) {
            q = new Question();
            q.createdAt = now;
            q.status = "DANG_DUNG";
        } else {
            q = em.find(Question.class, id);
            if (q == null) throw ApiException.missing();
        }
        q.content = content;
        q.optionA = input.optionA;
        q.optionB = input.optionB;
        q.optionC = input.optionC;
        q.optionD = input.optionD;
        q.correctOption = input.correctOption;
        q.difficulty = input.difficulty;
        q.explanation = explanation;
        if (status != null) q.status = status;
        q.updatedAt = now;
        if (id == null) em.persist(q);
        return q;
    }

    public void hideQuestion(long id) {
        Question q = em.find(Question.class, id);
        if (q == null) throw ApiException.missing();
        if (!"TAM_AN".equals(q.status)) {
            q.status = "TAM_AN";
            q.updatedAt = Instant.now();
        }
    }

    /** Nạp ngân hàng câu hỏi ban đầu; chỉ chạy khi bảng cau_hoi đang rỗng. */
    public int seedQuestions(List<Question> questions) {
        Long existing = em.createQuery("select count(q) from Question q", Long.class).getSingleResult();
        if (existing > 0) return 0;
        for (Question q : questions) saveQuestion(null, q);
        return questions.size();
    }

    public Map<String,Object> adminStats() {
        Map<String,Object> users = Views.map(
                "players", count("select count(u) from User u where u.role = 'USER'"),
                "admins", count("select count(u) from User u where u.role = 'ADMIN'"),
                "active", count("select count(u) from User u where u.status = 'HOAT_DONG'"),
                "locked", count("select count(u) from User u where u.status = 'KHOA'"));
        Map<String,Object> questions = Views.map(
                "total", count("select count(q) from Question q"),
                "active", count("select count(q) from Question q where q.status = 'DANG_DUNG'"),
                "hidden", count("select count(q) from Question q where q.status = 'TAM_AN'"),
                "easy", count("select count(q) from Question q where q.difficulty = 'DE'"),
                "medium", count("select count(q) from Question q where q.difficulty = 'TRUNG_BINH'"),
                "hard", count("select count(q) from Question q where q.difficulty = 'KHO'"));
        return Views.map("users", users, "questions", questions,
                "matches", countByStatus("tran_dau"),
                "tournaments", countByStatus("giai_dau"));
    }

    private static void checkPaging(int page, int size, Long id, String search) {
        if (page < 0) throw ApiException.bad("Trang phải bắt đầu từ 0.");
        if (!PAGE_SIZES.contains(size)) throw ApiException.bad("Kích thước trang chỉ có thể là 0, 10, 25, 50 hoặc 100.");
        if (id != null && id <= 0) throw ApiException.bad("ID phải là số dương.");
        if (search != null && search.length() > MAX_SEARCH_LENGTH) {
            throw ApiException.bad("Từ khóa tìm kiếm tối đa " + MAX_SEARCH_LENGTH + " ký tự.");
        }
    }

    /** % và _ được tìm như ký tự thật, không phải wildcard. */
    private static String likePattern(String search) {
        String escaped = search.trim().toLowerCase()
                .replace("!", "!!").replace("%", "!%").replace("_", "!_");
        return "%" + escaped + "%";
    }

    private static int totalPagesOf(long total, int size) {
        if (size == 0) return total == 0 ? 0 : 1;
        return (int) ((total + size - 1) / size);
    }

    private static int clampPage(int page, int totalPages) {
        return totalPages == 0 ? 0 : Math.min(page, totalPages - 1);
    }

    private static Map<String,Object> pageMap(List<Map<String,Object>> items, int number, int size, long total, int totalPages) {
        return Views.map("items", items, "number", number, "size", size, "totalElements", total,
                "totalPages", totalPages, "first", number == 0, "last", number + 1 >= totalPages);
    }

    private static String expressionOf(String content) {
        if (!PURE_EXPRESSION.matcher(content).matches()) return null;
        String expression = content.replaceAll("[=?\\s]+$", "");
        return expression.isEmpty() ? null : expression;
    }

    private long count(String jpql) {
        return em.createQuery(jpql, Long.class).getSingleResult();
    }

    /** Đếm số dòng theo cột trang_thai; tên bảng là hằng số trong code, không lấy từ người dùng. */
    private Map<String,Long> countByStatus(String table) {
        List<?> rows = em.createNativeQuery(
                "select trang_thai, count(*) from " + table + " group by trang_thai").getResultList();
                Map<String,Long> result = new LinkedHashMap<>();
        for (Object row : rows) {
            Object[] cells = (Object[]) row;
            result.put(String.valueOf(cells[0]), ((Number) cells[1]).longValue());
        }
        return result;
    }

}