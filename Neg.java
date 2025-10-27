public class Neg extends Operation {
    public Neg() { super("neg", 1, 5, false, false, false); }
    @Override public double execute(double... o) { return -o[0]; }
}
