public class Mul extends Operation {
    public Mul() { super("*", 2, 3, false, false, false); }
    @Override public double execute(double... o) { return o[0] * o[1]; }
}
