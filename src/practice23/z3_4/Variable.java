package practice23.z3_4;

public class Variable implements TripleExpression {
    private final char name;
    public Variable(String name) {
        if (name.length() != 1 || !"xyz".contains(name)) {
            throw new IllegalArgumentException("Invalid variable: " + name);
        }
        this.name = name.charAt(0);
    }
    @Override
    public int evaluate(int x, int y, int z) {
        switch (name) {
            case 'x': return x;
            case 'y': return y;
            case 'z': return z;
            default: throw new IllegalStateException("Unknown variable");
        }
    }
}
