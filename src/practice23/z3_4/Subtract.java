package practice23.z3_4;

public class Subtract extends AbstractBinaryOp {
    public Subtract(TripleExpression left, TripleExpression right) { super(left, right); }
    @Override
    protected int apply(int a, int b) {
        try { return Math.subtractExact(a, b); }
        catch (ArithmeticException e) { throw new ExpressionException("overflow"); }
    }
}
