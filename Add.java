public class Add extends Operation {
    public Add() { super("+", 2, 2, false, false, false); }
    @Override public double execute(double... o) { return o[0] + o[1]; }
}
