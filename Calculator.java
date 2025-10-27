public class Calculator {
    private final OperationRegistry registry;
    private final History history;

    public Calculator(OperationRegistry registry) {
        this.registry = registry;
        this.history = new History();
    }

    public double evaluate(String input) {
        Tokenizer tokenizer = new Tokenizer(input, registry);
        Parser parser = new Parser(tokenizer, registry);
        Evaluator evaluator = new Evaluator(registry);
        var rpn = parser.toRPN();
        double result = evaluator.evalRPN(rpn);
        history.add(new Expression(input, result));
        return result;
    }

    public History getHistory() { return history; }
}
