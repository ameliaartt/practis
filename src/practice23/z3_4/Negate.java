package practice23.z3_4;

public class Negate implements TripleExpression {
    private final TripleExpression operand;
    public Negate(TripleExpression operand) { this.operand = operand; }
    @Override
    public int evaluate(int x, int y, int z) {
        try {
            return Math.negateExact(operand.evaluate(x, y, z));
        } catch (ArithmeticException e) {
            throw new ExpressionException("overflow");
        }
    }
}
