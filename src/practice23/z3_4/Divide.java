package practice23.z3_4;

public class Divide extends AbstractBinaryOp {
    public Divide(TripleExpression left, TripleExpression right) { super(left, right); }
    @Override
    protected int apply(int a, int b) {
        try { return a / b; }
        catch (ArithmeticException e) { throw new ExpressionException("division by zero"); }
    }
}
