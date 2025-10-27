import java.util.ArrayList;
import java.util.List;

public class History {
    private final List<Expression> items = new ArrayList<>();

    public void add(Expression e) { items.add(e); }

    public void clear() { items.clear(); }

    public void print() {
        if (items.isEmpty()) {
            System.out.println("(vazio)");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            Expression e = items.get(i);
            System.out.printf("%02d) [%s] %s = %s%n",
                    i + 1, e.timestamp().toString(), e.text(), e.result());
        }
    }
}
