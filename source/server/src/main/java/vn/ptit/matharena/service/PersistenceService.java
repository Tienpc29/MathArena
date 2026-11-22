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

    // TODO(TV4): triển khai createTournament.
    public Tournament createTournament(long owner,String name,int capacity,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createTournament (TV4).");
    }

    // TODO(TV4): triển khai tournament.
    public Tournament tournament(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournament (TV4).");
    }

    // TODO(TV4): triển khai joinTournament.
    public Tournament joinTournament(long userId,String code,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.joinTournament (TV4).");
    }

    // TODO(TV4): triển khai tournamentMembers.
    public List<TournamentMember> tournamentMembers(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentMembers (TV4).");
    }

    // TODO(TV4): triển khai cancelTournament.
    public List<Long> cancelTournament(long id,long owner) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.cancelTournament (TV4).");
    }

    // TODO(TV4): triển khai leaveTournament.
    public void leaveTournament(long id,long user) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.leaveTournament (TV4).");
    }

    // TODO(TV4): triển khai startTournament.
    public void startTournament(long id,long owner,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.startTournament (TV4).");
    }

    // TODO(TV4): triển khai readyBrackets.
    public List<Bracket> readyBrackets() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.readyBrackets (TV4).");
    }

    // TODO(TV4): triển khai tournamentView.
    public Map<String,Object> tournamentView(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentView (TV4).");
    }

    // TODO(TV4): triển khai tournamentViewFor.
    public Map<String,Object> tournamentViewFor(long id,long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentViewFor (TV4).");
    }

    // TODO(TV4): triển khai tournaments.
    public List<Map<String,Object>> tournaments(long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournaments (TV4).");
    }

    public Map<String,Object> adminUsers(int page,int size,Long id,String role,String status,String search) {
        if (page < 0) throw ApiException.bad("Trang phải bắt đầu từ 0.");
        if (!PAGE_SIZES.contains(size)) throw ApiException.bad("Kích thước trang chỉ có thể là 0, 10, 25, 50 hoặc 100.");
        if ((long) page * size > Integer.MAX_VALUE) throw ApiException.bad("Số trang quá lớn.");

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
            String escaped = search.trim().toLowerCase()
                    .replace("!", "!!").replace("%", "!%").replace("_", "!_");
            where.append(" and (lower(u.username) like :search escape '!'")
                 .append(" or lower(u.displayName) like :search escape '!')");
            params.put("search", "%" + escaped + "%");
        }

        TypedQuery<Long> countQuery = em.createQuery("select count(u) from User u" + where, Long.class);
        TypedQuery<User> listQuery = em.createQuery(
                "select u from User u" + where + " order by u.id asc", User.class);
        for (Map.Entry<String,Object> p : params.entrySet()) {
            countQuery.setParameter(p.getKey(), p.getValue());
            listQuery.setParameter(p.getKey(), p.getValue());
        }
        if (size > 0) {
            listQuery.setFirstResult(page * size);
            listQuery.setMaxResults(size);
        }

        List<Map<String,Object>> items = new ArrayList<>();
        for (User u : listQuery.getResultList()) items.add(Views.self(u));
        long total = countQuery.getSingleResult();
        int totalPages = size == 0 ? 1 : (int) ((total + size - 1) / size);
        return Views.map("items", items, "page", page, "size", size,
                "totalElements", total, "totalPages", totalPages);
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
        if (page < 0) throw ApiException.bad("Trang phải bắt đầu từ 0.");
        if (!PAGE_SIZES.contains(size)) throw ApiException.bad("Kích thước trang chỉ có thể là 0, 10, 25, 50 hoặc 100.");
        if ((long) page * size > Integer.MAX_VALUE) throw ApiException.bad("Số trang quá lớn.");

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
            String escaped = search.trim().toLowerCase()
                    .replace("!", "!!").replace("%", "!%").replace("_", "!_");
            where.append(" and lower(q.content) like :search escape '!'");
            params.put("search", "%" + escaped + "%");
        }

        TypedQuery<Long> countQuery = em.createQuery("select count(q) from Question q" + where, Long.class);
        TypedQuery<Question> listQuery = em.createQuery(
                "select q from Question q" + where + " order by q.id desc", Question.class);
        for (Map.Entry<String,Object> p : params.entrySet()) {
            countQuery.setParameter(p.getKey(), p.getValue());
            listQuery.setParameter(p.getKey(), p.getValue());
        }
        if (size > 0) {
            listQuery.setFirstResult(page * size);
            listQuery.setMaxResults(size);
        }

        List<Map<String,Object>> items = new ArrayList<>();
        for (Question q : listQuery.getResultList()) items.add(Views.adminQuestion(q));
        long total = countQuery.getSingleResult();
        int totalPages = size == 0 ? 1 : (int) ((total + size - 1) / size);
        return Views.map("items", items, "page", page, "size", size,
                "totalElements", total, "totalPages", totalPages);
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

    private static String expressionOf(String content) {
        if (!PURE_EXPRESSION.matcher(content).matches()) return null;
        String expression = content.replaceAll("[=?\\s]+$", "");
        return expression.isEmpty() ? null : expression;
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