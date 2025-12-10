public class rectangle {
    private double x;
    private double y;
    public rectangle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double square(double length, double width) {
        return x*y;
    }
    public double perimeter(double length, double width) {
        return 2*(length+width);
    }
}
