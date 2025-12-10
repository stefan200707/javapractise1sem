public class treangle {
    private double a;
    private double b;
    private double c;
    public treangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c ||
                a + c <= b ||
                b + c <= a) {
            throw new RuntimeException("There is no figure with such parameters.");
        }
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
    public double perimeter(double a, double b, double c) {
        return (a + b + c);
    }
}
