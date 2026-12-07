package practice22;

public class RPNCalculator {

    private static final int DEFAULT_CAPACITY = 100;

    public static double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new InvalidExpressionException("Выражение не может быть пустым");
        }

        String[] tokens = expression.trim().split("\\s+");
        Stack<Double> stack = new Stack<>(DEFAULT_CAPACITY);

        for (String token : tokens) {
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new InvalidExpressionException(
                            "Недостаточно операндов для операции '" + token +
                                    "'. Невозможно выполнить POP для пустого стека");
                }
                double b = stack.pop();
                double a = stack.pop();
                double result = applyOperator(token, a, b);
                stack.push(result);
            } else if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            } else {
                throw new InvalidExpressionException(
                        "Некорректный токен: '" + token + "'");
            }
        }

        if (stack.size() != 1) {
            throw new InvalidExpressionException(
                    "Выражение некорректно: в стеке осталось " + stack.size() +
                            " элементов вместо одного");
        }
        return stack.pop();
    }

    private static boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }


    private static boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static double applyOperator(String op, double a, double b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0.0) {
                    throw new DivisionByZeroException("Деление на ноль");
                }
                return a / b;
            default:
                throw new InvalidExpressionException("Неизвестная операция: " + op);
        }
    }
}
