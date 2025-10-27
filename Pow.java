public class Pow extends Operation {
    public Pow() { super("^", 2, 4, true, false, false); } // direita-associativo
    @Override public double execute(double... o) { return Math.pow(o[0], o[1]); }
}
