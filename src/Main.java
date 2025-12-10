import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = input.nextDouble();
        circle Circle = new circle(radius);
        System.out.println("circle square: " + Circle.square(radius));
        System.out.println("circle perimetr: "+ Circle.perimeter(radius));

        System.out.print("Enter length: ");
        double length = input.nextDouble();
        System.out.print("Enter width: ");
        double width = input.nextDouble();
        rectangle Rectangle = new rectangle(length, width);
        System.out.println("rectangle square: " + Rectangle.square(length, width));
        System.out.println("rectangle perimetr: " + Rectangle.perimeter(length, width));

        System.out.print("Enter treangle a, b, c: ");
        double a, b, c;
        a = input.nextDouble();
        b = input.nextDouble();
        c = input.nextDouble();
        treangle Treangle = new treangle(a, b, c);
        System.out.println("treangle square: " + Treangle.square(a, b, c));
        System.out.println("treangle perimetr: " + Treangle.perimeter(a, b, c));
    }
}

