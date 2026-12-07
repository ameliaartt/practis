package practice22;

public class RPNCalculatorTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("Запуск тестов RPN-калькулятора\n");

        assertEval("2 3 +",           5.0,   "Простое сложение");
        assertEval("10 4 -",          6.0,   "Вычитание");
        assertEval("2 3 * 4 5 * +",   26.0,  "(2*3)+(4*5)");
        assertEval("5 1 2 + 4 * + 3 -", 14.0,"Классический пример");
        assertEval("10 2 /",          5.0,   "Деление");
        assertEval("42",              42.0,  "Одно число");
        assertEval("-3 4 +",          1.0,   "Отрицательное число");
        assertEval("2.5 2.5 +",       5.0,   "Вещественные числа");
        assertEval("3 4 5 * +",       23.0,  "3 + (4*5)");
        assertEval("5 10 2 * /",      0.25,  "5 / (10*2)");

        //Ошибочные ситуации
        assertThrows("1 +",           InvalidExpressionException.class,
                "Недостаточно операндов для '+'");
        assertThrows("1 2 + *",       InvalidExpressionException.class,
                "Лишняя операция (пример из задания)");
        assertThrows("5 0 /",         DivisionByZeroException.class,
                "Деление на ноль");
        assertThrows("1 2 a +",       InvalidExpressionException.class,
                "Некорректный токен 'a'");
        assertThrows("",              InvalidExpressionException.class,
                "Пустая строка");
        assertThrows("   ",           InvalidExpressionException.class,
                "Строка из пробелов");
        assertThrows("1 2",           InvalidExpressionException.class,
                "В стеке осталось >1 элемента");
        assertThrows("+",             InvalidExpressionException.class,
                "Операция без операндов");

        //Тесты самого стека
        testStack();

        System.out.println("\nРезультаты:");
        System.out.println("Пройдено тестов: " + passed);
        System.out.println("Провалено тестов: " + failed);
        System.out.println(failed == 0 ? "Все тесты пройдены успешно" :
                "Тесты не пройдены!");
    }

    //Проверка корректного вычисления
    private static void assertEval(String expr, double expected, String name) {
        try {
            double actual = RPNCalculator.evaluate(expr);
            boolean ok = Math.abs(actual - expected) < 1e-9;
            report(ok, name,
                    "expr='" + expr + "' => " + actual + " (ожидалось " + expected + ")");
        } catch (Exception e) {
            report(false, name, "expr='" + expr + "' => исключение: " + e.getMessage());
        }
    }

    // Проверка, что выражение выбрасывает ожидаемое исключение
    private static void assertThrows(String expr,
                                     Class<? extends Throwable> expectedEx,
                                     String name) {
        try {
            RPNCalculator.evaluate(expr);
            report(false, name,
                    "expr='" + expr + "' => ожидалось " + expectedEx.getSimpleName() +
                            ", но исключений не было");
        } catch (Throwable t) {
            boolean ok = expectedEx.isInstance(t);
            report(ok, name,
                    "expr='" + expr + "' => " + t.getClass().getSimpleName() +
                            ": " + t.getMessage());
        }
    }

    // Тестирование стека
    private static void testStack() {
        System.out.println("\nТесты класса Stack:");

        try {
            Stack<Integer> s = new Stack<>(3);
            s.push(10); s.push(20); s.push(30);
            if (s.pop() == 30 && s.pop() == 20 && s.pop() == 10 && s.isEmpty()) {
                report(true, "Stack: push/pop LIFO", "");
            } else {
                report(false, "Stack: push/pop LIFO", "неверный порядок");
            }
        } catch (Exception e) {
            report(false, "Stack: push/pop LIFO", e.getMessage());
        }

        try {
            new Stack<Integer>(2).pop();
            report(false, "Stack: POP из пустого", "исключения не было");
        } catch (EmptyStackException e) {
            report(true, "Stack: POP из пустого", e.getMessage());
        }

        try {
            Stack<Integer> s = new Stack<>(2);
            s.push(1); s.push(2); s.push(3);
            report(false, "Stack: переполнение", "исключения не было");
        } catch (StackOverflowException e) {
            report(true, "Stack: переполнение", e.getMessage());
        }

        try {
            Stack<String> s = new Stack<>(5);
            s.push("A"); s.push("B");
            if (s.peek().equals("B") && s.size() == 2) {
                report(true, "Stack: peek()", "");
            } else {
                report(false, "Stack: peek()", "неверное поведение");
            }
        } catch (Exception e) {
            report(false, "Stack: peek()", e.getMessage());
        }
    }

    private static void report(boolean ok, String name, String details) {
        if (ok) {
            passed++;
            System.out.println("[ OK ] " + name + (details.isEmpty() ? "" : " — " + details));
        } else {
            failed++;
            System.out.println("[FAIL] " + name + (details.isEmpty() ? "" : " — " + details));
        }
    }
}
