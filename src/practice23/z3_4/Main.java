package practice23.z3_4;

import practice23.z2.LinkedQueue;
import practice23.z2.ArrayQueue;

public class Main {
    public static void main(String[] args) {
        ArrayQueue q1 = new ArrayQueue();
        q1.enqueue(10);
        q1.enqueue(20);
        System.out.println("ArrayQueue size: " + q1.size()); // 2
        System.out.println("ArrayQueue element: " + q1.element()); // 10
        System.out.println("ArrayQueue dequeue: " + q1.dequeue()); // 10

        LinkedQueue q2 = new LinkedQueue();
        q2.enqueue(100);
        System.out.println("LinkedQueue isEmpty: " + q2.isEmpty()); // false

        System.out.println("\nТест Задания 3 (x^2 - 2x + 1)");
        TripleExpression exprTask3 = new Add(
                new Subtract(
                        new Multiply(new Variable("x"), new Variable("x")),
                        new Multiply(new Const(2), new Variable("x"))
                ),
                new Const(1)
        );
        System.out.println("x=5: " + exprTask3.evaluate(5, 0, 0)); // 16

        System.out.println("\nТест Задания 4 (1000000*x*x*x*x*x/(x-1))");
        ExpressionParser parser = new ExpressionParser();
        try {
            TripleExpression exprTask4 = parser.parse("1000000*x*x*x*x*x/(x-1)");
            System.out.println("x  f");
            for (int x = 0; x <= 10; x++) {
                System.out.printf("%-2d ", x);
                try {
                    System.out.println(exprTask4.evaluate(x, 0, 0));
                } catch (ExpressionException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (ExpressionException e) {
            System.err.println("Ошибка парсинга: " + e.getMessage());
        }
    }
}