package vn.ptit.matharena.game;

import java.util.*;
import vn.ptit.matharena.dto.ApiException;
import vn.ptit.matharena.entity.Question;

/** Sinh ngân hàng câu hỏi mẫu (biểu thức số nguyên). Đáp án luôn do MathExpression tính. */
public final class QuestionGenerator {
    private static final int PER_DIFFICULTY = 200;
    private static final int MAX_ABS_RESULT = 100_000;
    private static final int MAX_ATTEMPTS = 20_000;
    private static final String[] DIFFICULTIES = {"DE", "TRUNG_BINH", "KHO"};

    private QuestionGenerator() {}

    public static List<Question> generate() {
        Random random = new Random(20261121L);
        List<Question> questions = new ArrayList<>();
        for (String difficulty : DIFFICULTIES) {
            Set<String> used = new HashSet<>();
            int made = 0;
            int attempts = 0;
            String lastError = "không có";
            while (made < PER_DIFFICULTY) {
                if (++attempts > MAX_ATTEMPTS) {
                    throw new IllegalStateException("Không sinh đủ câu hỏi độ khó " + difficulty
                            + " (mới được " + made + "/" + PER_DIFFICULTY + "). Lỗi gần nhất: " + lastError);
                }
                String expression = expression(difficulty, random);
                if (!used.add(expression)) continue;
                try {
                    Question question = build(expression, difficulty, random);
                    if (question != null) {
                        questions.add(question);
                        made++;
                    }
                } catch (ApiException e) {
                    lastError = "'" + expression + "' -> " + e.getMessage();
                }
            }
        }
        return questions;
    }

    private static int between(Random r, int low, int high) {
        return low + r.nextInt(high - low + 1);
    }

    private static String expression(String difficulty, Random r) {
        return switch (difficulty) {
            case "DE" -> easy(r);
            case "TRUNG_BINH" -> medium(r);
            default -> hard(r);
        };
    }

    private static String easy(Random r) {
        int a = between(r, 1, 50), b = between(r, 1, 50);
        return switch (r.nextInt(3)) {
            case 0 -> a + " + " + b;
            case 1 -> Math.max(a, b) + " - " + Math.min(a, b);
            default -> between(r, 2, 9) + " × " + between(r, 2, 9);
        };
    }

    private static String medium(Random r) {
        return switch (r.nextInt(5)) {
            case 0 -> between(r, 2, 15) + " × " + between(r, 2, 15) + " + " + between(r, 1, 50);
            case 1 -> between(r, 2, 15) + " × " + between(r, 2, 15) + " - " + between(r, 1, 50);
            case 2 -> "(" + between(r, 1, 30) + " + " + between(r, 1, 30) + ") × " + between(r, 2, 9);
            case 3 -> between(r, 1, 50) + " + " + between(r, 2, 12) + " × " + between(r, 2, 12);
            default -> {
                int d = between(r, 2, 9);
                int k = between(r, 2, 20);
                yield (d * k) + " ÷ " + d + " + " + between(r, 1, 50);
            }
        };
    }

    private static String hard(Random r) {
        return switch (r.nextInt(5)) {
            case 0 -> "(" + between(r, 1, 20) + " + " + between(r, 1, 20) + ") × ("
                    + between(r, 10, 30) + " - " + between(r, 1, 9) + ")";
            case 1 -> between(r, 2, 15) + " × " + between(r, 2, 15) + " - "
                    + between(r, 2, 15) + " × " + between(r, 2, 15);
            case 2 -> {
                int c = between(r, 2, 9);
                int k = between(r, 2, 12);
                yield (c * k) + " × " + between(r, 2, 9) + " ÷ " + c + " + " + between(r, 1, 50);
            }
            case 3 -> {
                int c = between(r, 2, 9);
                int s = c * between(r, 3, 12);
                int a = between(r, 1, s - 1);
                yield "(" + a + " + " + (s - a) + ") ÷ " + c + " × " + between(r, 2, 9);
            }
            default -> between(r, 2, 9) + " × (" + between(r, 2, 15) + " + " + between(r, 2, 15) + ") - "
                    + between(r, 2, 15) + " × " + between(r, 2, 9);
        };
    }

    /** Ném ApiException nếu MathExpression từ chối biểu thức; trả về null nếu kết quả quá lớn. */
    private static Question build(String expression, String difficulty, Random random) {
        int answer = MathExpression.evaluate(expression);
        if (Math.abs(answer) > MAX_ABS_RESULT) return null;

        Set<Integer> options = new LinkedHashSet<>();
        options.add(answer);
        while (options.size() < 4) {
            int offset = 1 + random.nextInt(15);
            options.add(answer + (random.nextBoolean() ? offset : -offset));
        }
        List<Integer> list = new ArrayList<>(options);
        Collections.shuffle(list, random);

        Question q = new Question();
        q.content = expression + " = ?";
        q.optionA = list.get(0);
        q.optionB = list.get(1);
        q.optionC = list.get(2);
        q.optionD = list.get(3);
        q.correctOption = String.valueOf("ABCD".charAt(list.indexOf(answer)));
        q.difficulty = difficulty;
        q.explanation = "Tính theo thứ tự ưu tiên (ngoặc, nhân chia, cộng trừ): " + expression + " = " + answer + ".";
        q.status = "DANG_DUNG";
        return q;
    }
}