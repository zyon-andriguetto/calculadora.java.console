import java.util.*;

public class Evaluator {
    private final OperationRegistry registry;

    public Evaluator(OperationRegistry registry) {
        this.registry = registry;
    }

    public double evalRPN(List<Token> rpn) {
        Deque<Double> stack = new ArrayDeque<>();
        for (int i = 0; i < rpn.size(); i++) {
            Token t = rpn.get(i);
            switch (t.type) {
                case NUMBER -> stack.push(t.number);
                case IDENT -> {
                    String fname = t.text;
                    Operation fn = registry.get(fname);
                    if (!fn.isFunction() || fn.getArity() != 1) {
                        throw new IllegalArgumentException("Função inválida: " + fname);
                    }
                    double a = pop1(stack);
                    stack.push(fn.execute(a));
                }
                case OP -> {
                    Operation op = registry.get(t.text);
                    int n = op.getArity();
                    if (n == 1) {
                        double a = pop1(stack);
                        stack.push(op.execute(a));
                    } else if (n == 2) {
                        double b = pop1(stack);
                        double a = pop1(stack);
                        stack.push(op.execute(a, b));
                    } else {
                        throw new IllegalArgumentException("Aridade não suportada: " + n);
                    }
                }
                default -> throw new IllegalStateException("Token inesperado em avaliação: " + t.type);
            }
        }
        if (stack.size() != 1) throw new IllegalStateException("Expressão inválida.");
        return stack.pop();
    }

    private double pop1(Deque<Double> st) {
        if (st.isEmpty()) throw new IllegalStateException("Operandos insuficientes.");
        return st.pop();
    }
}
