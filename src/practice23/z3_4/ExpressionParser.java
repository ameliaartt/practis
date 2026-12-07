package practice23.z3_4;

public class ExpressionParser {
    private String expr;
    private int pos;

    public TripleExpression parse(String expression) {
        this.expr = expression;
        this.pos = 0;
        TripleExpression result = parseExpr();
        skipWhitespace();
        if (pos < expr.length()) {
            throw new ExpressionException("Unexpected characters at the end of expression");
        }
        return result;
    }

    private void skipWhitespace() {
        while (pos < expr.length() && Character.isWhitespace(expr.charAt(pos))) {
            pos++;
        }
    }

    private TripleExpression parseExpr() {
        TripleExpression result = parseTerm();
        while (true) {
            skipWhitespace();
            if (pos < expr.length() && expr.charAt(pos) == '+') {
                pos++;
                result = new Add(result, parseTerm());
            } else if (pos < expr.length() && expr.charAt(pos) == '-') {
                pos++;
                result = new Subtract(result, parseTerm());
            } else {
                break;
            }
        }
        return result;
    }

    private TripleExpression parseTerm() {
        TripleExpression result = parseFactor();
        while (true) {
            skipWhitespace();
            if (pos < expr.length() && expr.charAt(pos) == '*') {
                pos++;
                result = new Multiply(result, parseFactor());
            } else if (pos < expr.length() && expr.charAt(pos) == '/') {
                pos++;
                result = new Divide(result, parseFactor());
            } else {
                break;
            }
        }
        return result;
    }

    private TripleExpression parseFactor() {
        skipWhitespace();
        if (pos >= expr.length()) {
            throw new ExpressionException("Unexpected end of expression");
        }

        char c = expr.charAt(pos);

        if (c == '-') { // Унарный минус
            pos++;
            return new Negate(parseFactor());
        }

        if (c == '(') {
            pos++;
            TripleExpression result = parseExpr();
            skipWhitespace();
            if (pos >= expr.length() || expr.charAt(pos) != ')') {
                throw new ExpressionException("Missing closing parenthesis");
            }
            pos++;
            return result;
        }

        if (c == 'x' || c == 'y' || c == 'z') {
            pos++;
            return new Variable(String.valueOf(c));
        }

        if (Character.isDigit(c)) {
            int value = 0;
            while (pos < expr.length() && Character.isDigit(expr.charAt(pos))) {
                value = value * 10 + (expr.charAt(pos) - '0');
                pos++;
            }
            return new Const(value);
        }

        throw new ExpressionException("Unexpected character: " + c);
    }
}
