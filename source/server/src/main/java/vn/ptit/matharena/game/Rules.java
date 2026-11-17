package vn.ptit.matharena.game;
import java.util.Map;
import vn.ptit.matharena.dto.ApiException;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
public final class Rules {
    public static final long SECOND = 1_000_000_000L;
    public static final long SPEED_TIE_NS = 50_000_000L;
    public static final long CLASSIC_NS = 20*SECOND;
    public static final long SPEED_NS = 120*SECOND;
    public static final long QUESTION_NS = 15*SECOND;
    public static final long PENALTY_NS = 3*SECOND;
    public static final long RECONNECT_NS = 15*SECOND;
    public static final long REVEAL_NS = 2_500_000_000L;

    private Rules() {}
    // TODO(TV2): triển khai classic.
    public static int[] classic(boolean a, boolean b, long elapsedA, long elapsedB) {
        throw new ApiException(501, "Chưa triển khai: Rules.classic (TV2).");
    }

    // TODO(TV3): triển khai eloDelta.
    public static int eloDelta(int a, int b, double resultA) {
        throw new ApiException(501, "Chưa triển khai: Rules.eloDelta (TV3).");
    }

    // TODO(TV3): triển khai searchRange.
    public static int searchRange(long waitingNs) {
        throw new ApiException(501, "Chưa triển khai: Rules.searchRange (TV3).");
    }

    public static Map<String,Object> snapshot() {
        return Map.of("classicQuestions",10,"classicSeconds",20,"speedSeconds",120,
            "speedQuestionSeconds",15,"penaltySeconds",3,"correctPoints",10,"fastBonus",5,
            "fastThresholdMs",50,"reconnectSeconds",15,"eloK",24);
    }
}
