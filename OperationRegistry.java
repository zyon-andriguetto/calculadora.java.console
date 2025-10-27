import java.util.*;

public class OperationRegistry {
    private final Map<String, Operation> bySymbol = new HashMap<>();

    public void register(Operation op) {
        bySymbol.put(op.getSymbol(), op);
    }

    public boolean has(String symbol) { return bySymbol.containsKey(symbol); }

    public Operation get(String symbol) {
        Operation op = bySymbol.get(symbol);
        if (op == null) throw new IllegalArgumentException("Operação desconhecida: " + symbol);
        return op;
    }

    public Collection<Operation> all() { return bySymbol.values(); }
}
