import java.util.Scanner;

public class circle {
    private double radius;
    public circle(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    public double square(double radius) {
        return 3.14 * radius * radius ;
    }
    public double perimeter(double radius) {
        return 3.14 * radius * 2;
    }
}
