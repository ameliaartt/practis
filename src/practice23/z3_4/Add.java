package practice23.z3_4;

public class Add extends AbstractBinaryOp {
    public Add(TripleExpression left, TripleExpression right) { super(left, right); }
    @Override
    protected int apply(int a, int b) {
        try { return Math.addExact(a, b); }
        catch (ArithmeticException e) { throw new ExpressionException("overflow"); }
    }
}

