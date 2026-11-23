package vn.ptit.matharena.game;

import java.util.List;

/**
 * Phân định hòa sau 10 câu chính của trận giải đấu (báo cáo, mục 10):
 * (1) tối đa 5 câu phụ; (2) một người đúng, một người sai thì người đúng thắng;
 * (3) cả hai đúng và chênh lệch trên 50 ms thì người nhanh hơn thắng;
 * (4) hết 5 câu phụ chưa phân định thì xét tổng số câu đúng;
 * (5) bằng nhau thì xét tổng thời gian trả lời đúng thấp hơn;
 * (6) vẫn bằng nhau thì đấu lại.
 */
public final class TieBreak {
    public static final long SPEED_MARGIN_NS = 50_000_000L;
    public static final int MAX_EXTRA = 5;

    /** A, B: đã có người thắng. REMATCH: đấu lại. CONTINUE: chưa đủ dữ kiện, cần phát thêm câu phụ. */
    public enum Outcome { A, B, REMATCH, CONTINUE }

    /** Kết quả một câu phụ của một người (không trả lời thì correct = false). */
    public record Answer(boolean correct, long elapsedNs) {}

    /** extra: các câu phụ đã chấm xong, theo thứ tự; correctTotal và correctTimeNs tính trên cả trận. */
    public record Side(List<Answer> extra, int correctTotal, long correctTimeNs) {}

    private TieBreak() {}

    public static Outcome decide(Side a, Side b) {
        int rounds = Math.min(Math.min(a.extra().size(), b.extra().size()), MAX_EXTRA);
        for (int i = 0; i < rounds; i++) {
            Answer x = a.extra().get(i);
            Answer y = b.extra().get(i);
            if (x.correct() && !y.correct()) return Outcome.A;
            if (!x.correct() && y.correct()) return Outcome.B;
            if (x.correct() && y.correct()) {
                long diff = x.elapsedNs() - y.elapsedNs();
                if (diff < -SPEED_MARGIN_NS) return Outcome.A;
                if (diff > SPEED_MARGIN_NS) return Outcome.B;
            }
        }
        if (rounds < MAX_EXTRA) return Outcome.CONTINUE;
        if (a.correctTotal() != b.correctTotal()) {
            return a.correctTotal() > b.correctTotal() ? Outcome.A : Outcome.B;
        }
        if (a.correctTimeNs() != b.correctTimeNs()) {
            return a.correctTimeNs() < b.correctTimeNs() ? Outcome.A : Outcome.B;
        }
        return Outcome.REMATCH;
    }
}