public class Factorial extends Operation {
    public Factorial() { super("!", 1, 6, false, false, true); }
    @Override public double execute(double... o) {
        double x = o[0];
        if (x < 0) throw new ArithmeticException("Fatorial de negativo.");
        if (x != Math.floor(x)) throw new ArithmeticException("Fatorial requer inteiro.");
        long n = (long) x;
        long acc = 1L;
        for (long i = 2; i <= n; i++) acc *= i;
        return (double) acc;
    }
}
