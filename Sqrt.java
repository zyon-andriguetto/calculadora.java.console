public class Sqrt extends Operation {
    public Sqrt() { super("sqrt", 1, 5, false, true, false); } // função sqrt(x)
    @Override public double execute(double... o) {
        if (o[0] < 0) throw new ArithmeticException("Raiz de número negativo.");
        return Math.sqrt(o[0]);
    }
}
