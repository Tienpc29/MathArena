package vn.ptit.matharena.game;
import vn.ptit.matharena.dto.ApiException;

/**
 * Tính giá trị biểu thức số nguyên gồm: số nguyên không âm, + - * /, dấu ngoặc,
 * dấu âm/dương một ngôi. Phép chia phải chia hết, kết quả và mọi bước trung gian
 * phải nằm trong phạm vi int. Biểu thức sai thì ném ApiException 400.
 */
public final class MathExpression {
    private static final int MAX_LENGTH = 200;
    private static final int MAX_DEPTH = 50;

    private final String text;
    private int pos;
    private int depth;

    private MathExpression(String text) {
        this.text = text;
    }

    public static int evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw invalid("Biểu thức không được để trống");
        }
        String normalized = expression.trim()
                .replace('×', '*')
                .replace('÷', '/')
                .replace('−', '-');
        if (normalized.length() > MAX_LENGTH) {
            throw invalid("Biểu thức quá dài");
        }
        MathExpression parser = new MathExpression(normalized);
        int value = parser.parseExpression();
        parser.skipSpaces();
        if (parser.pos != parser.text.length()) {
            throw invalid("Ký tự không hợp lệ tại vị trí " + parser.pos);
        }
        return value;
    }

    // expression = term (('+' | '-') term)*
    private int parseExpression() {
        int value = parseTerm();
        while (true) {
            skipSpaces();
            if (match('+')) {
                value = add(value, parseTerm());
            } else if (match('-')) {
                value = subtract(value, parseTerm());
            } else {
                return value;
            }
        }
    }

    // term = unary (('*' | '/') unary)*
    private int parseTerm() {
        int value = parseUnary();
        while (true) {
            skipSpaces();
            if (match('*')) {
                value = multiply(value, parseUnary());
            } else if (match('/')) {
                value = divide(value, parseUnary());
            } else {
                return value;
            }
        }
    }

    // unary = ('+' | '-') unary | primary
    private int parseUnary() {
        skipSpaces();
        if (match('+')) {
            return parseUnary();
        }
        if (match('-')) {
            return negate(parseUnary());
        }
        return parsePrimary();
    }

    // primary = number | '(' expression ')'
    private int parsePrimary() {
        skipSpaces();
        if (match('(')) {
            if (++depth > MAX_DEPTH) {
                throw invalid("Biểu thức lồng ngoặc quá sâu");
            }
            int value = parseExpression();
            skipSpaces();
            if (!match(')')) {
                throw invalid("Thiếu dấu đóng ngoặc");
            }
            depth--;
            return value;
        }
        return parseNumber();
    }

    private int parseNumber() {
        skipSpaces();
        int start = pos;
        while (pos < text.length() && text.charAt(pos) >= '0' && text.charAt(pos) <= '9') {
            pos++;
        }
        if (start == pos) {
            throw invalid("Thiếu số tại vị trí " + start);
        }
        try {
            return Integer.parseInt(text.substring(start, pos));
        } catch (NumberFormatException e) {
            throw invalid("Số quá lớn");
        }
    }

    private boolean match(char expected) {
        if (pos < text.length() && text.charAt(pos) == expected) {
            pos++;
            return true;
        }
        return false;
    }

    private void skipSpaces() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) {
            pos++;
        }
    }

    private static int add(int a, int b) {
        try {
            return Math.addExact(a, b);
        } catch (ArithmeticException e) {
            throw invalid("Kết quả vượt giới hạn số nguyên");
        }
    }

    private static int subtract(int a, int b) {
        try {
            return Math.subtractExact(a, b);
        } catch (ArithmeticException e) {
            throw invalid("Kết quả vượt giới hạn số nguyên");
        }
    }

    private static int multiply(int a, int b) {
        try {
            return Math.multiplyExact(a, b);
        } catch (ArithmeticException e) {
            throw invalid("Kết quả vượt giới hạn số nguyên");
        }
    }

    private static int negate(int a) {
        try {
            return Math.negateExact(a);
        } catch (ArithmeticException e) {
            throw invalid("Kết quả vượt giới hạn số nguyên");
        }
    }

    private static int divide(int a, int b) {
        if (b == 0) {
            throw invalid("Không thể chia cho 0");
        }
        if (a % b != 0) {
            throw invalid("Phép chia phải chia hết");
        }
        if (a == Integer.MIN_VALUE && b == -1) {
            throw invalid("Kết quả vượt giới hạn số nguyên");
        }
        return a / b;
    }

    private static ApiException invalid(String message) {
        return new ApiException(400, "Biểu thức không hợp lệ: " + message);
    }
}