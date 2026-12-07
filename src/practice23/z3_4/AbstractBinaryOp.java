package practice23.z3_4;

public abstract class AbstractBinaryOp implements TripleExpression {
    protected final TripleExpression left, right;
    public AbstractBinaryOp(TripleExpression left, TripleExpression right) {
        this.left = left;
        this.right = right;
    }
    @Override
    public int evaluate(int x, int y, int z) {
        return apply(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }
    protected abstract int apply(int a, int b);
}
