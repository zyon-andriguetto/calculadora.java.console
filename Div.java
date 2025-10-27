public class Div extends Operation {
    public Div() { super("/", 2, 3, false, false, false); }
    @Override public double execute(double... o) {
        if (o[1] == 0.0) throw new ArithmeticException("Divisão por zero.");
        return o[0] / o[1];
    }
}
