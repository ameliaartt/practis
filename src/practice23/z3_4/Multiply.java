package practice23.z3_4;

public class Multiply extends AbstractBinaryOp {
    public Multiply(TripleExpression left, TripleExpression right) { super(left, right); }
    @Override
    protected int apply(int a, int b) {
        try { return Math.multiplyExact(a, b); }
        catch (ArithmeticException e) { throw new ExpressionException("overflow"); }
    }
}
