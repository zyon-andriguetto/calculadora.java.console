public abstract class Operation {
    private final String symbol;
    private final int arity;
    private final int precedence;
    private final boolean rightAssoc;
    private final boolean function;
    private final boolean postfix;

    protected Operation(String symbol, int arity, int precedence,
                        boolean rightAssoc, boolean function, boolean postfix) {
        this.symbol = symbol;
        this.arity = arity;
        this.precedence = precedence;
        this.rightAssoc = rightAssoc;
        this.function = function;
        this.postfix = postfix;
    }

    public String getSymbol() { return symbol; }
    public int getArity() { return arity; }
    public int getPrecedence() { return precedence; }
    public boolean isRightAssoc() { return rightAssoc; }
    public boolean isFunction() { return function; }
    public boolean isPostfix() { return postfix; }

    public abstract double execute(double... operands);
}
