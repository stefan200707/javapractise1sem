public class treangle {
    private double a;
    private double b;
    private double c;
    public treangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double getA() {
        return a;
    }
    public double getB() {
        return b;
    }
    public double getC() {
        return c;
    }
    public double square(double a, double b, double c) {
        double p = (a + b + c) / 2.0;

        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        return area;
    }
}
