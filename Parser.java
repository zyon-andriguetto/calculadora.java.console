import java.util.*;


public class Parser {
    private final Tokenizer tz;
    private final OperationRegistry registry;

    public Parser(Tokenizer tz, OperationRegistry registry) {
        this.tz = tz;
        this.registry = registry;
    }

    public List<Token> toRPN() {
        List<Token> output = new ArrayList<>();
        Deque<Token> ops = new ArrayDeque<>();

        Token prev = null;
        Token t;
        while ((t = tz.next()).type != TokenType.EOF) {
            switch (t.type) {
                case NUMBER -> output.add(t);
                case IDENT -> {
                    output.add(Token.ident(t.text));
                    ops.push(Token.op("FUNC"));
                }
                case OP -> {
                    String sym = t.text;

                    if (sym.equals("-") && (prev == null ||
                            prev.type == TokenType.OP ||
                            prev.type == TokenType.LPAREN)) {
                        sym = "neg";
                    }
                    if (sym.equals("!")) {
                        while (!ops.isEmpty() && ops.peek().type == TokenType.OP) {
                            String top = ops.peek().text;
                            Operation atop = registry.get(top.equals("FUNC") ? "sqrt" : top);
                            Operation cur = registry.get("!");
                            if ((atop.getPrecedence() > cur.getPrecedence())
                                    || (atop.getPrecedence() == cur.getPrecedence() && !cur.isRightAssoc())) {
                                output.add(ops.pop());
                            } else break;
                        }
                        ops.push(Token.op("!"));
                    } else {
                        Operation cur = registry.get(sym);
                        while (!ops.isEmpty() && ops.peek().type == TokenType.OP) {
                            String topSym = ops.peek().text;
                            if (topSym.equals("FUNC")) break;
                            Operation atop = registry.get(topSym);
                            if ((atop.getPrecedence() > cur.getPrecedence())
                                    || (atop.getPrecedence() == cur.getPrecedence() && !cur.isRightAssoc())) {
                                output.add(ops.pop());
                            } else break;
                        }
                        ops.push(Token.op(sym));
                    }
                }
                case LPAREN -> ops.push(t);
                case RPAREN -> {
                    while (!ops.isEmpty() && ops.peek().type != TokenType.LPAREN) {
                        output.add(ops.pop());
                    }
                    if (ops.isEmpty()) throw new IllegalArgumentException("Parêntese desbalanceado.");
                    ops.pop();
                    if (!ops.isEmpty() && ops.peek().type == TokenType.OP && ops.peek().text.equals("FUNC")) {
                        ops.pop();
                    }
                }
                default -> throw new IllegalStateException("Token inesperado: " + t.type);
            }
            prev = t;
        }

        while (!ops.isEmpty()) {
            Token x = ops.pop();
            if (x.type == TokenType.LPAREN) throw new IllegalArgumentException("Parêntese desbalanceado no fim.");
            output.add(x);
        }
        return output;
    }
}
