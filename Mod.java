public class Mod extends Operation {
    public Mod() { super("%", 2, 3, false, false, false); }
    @Override public double execute(double... o) {
        if (o[1] == 0.0) throw new ArithmeticException("Módulo por zero.");
        return o[0] % o[1];
    }
}
