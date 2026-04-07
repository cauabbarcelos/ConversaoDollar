package aplication;

public class CurrrencyConverter {

    public static double IOF = 0.06;

    public static double DollarToReal(double dollar , double real) {
        return dollar * real * (1 + IOF);
    }

}
