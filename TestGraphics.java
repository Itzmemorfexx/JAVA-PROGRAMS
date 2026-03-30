import Graphics.*;
import java.util.Scanner;

public class TestGraphics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Rectangle
        System.out.print("Enter length of rectangle: ");
        double l = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double b = sc.nextDouble();
        rectangle r = new rectangle(l, b);

        // Triangle
        System.out.print("\nEnter base of triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();
        triangle t = new triangle(base, height);

        // Square
        System.out.print("\nEnter side of square: ");
        double side = sc.nextDouble();
        square s = new square(side);

        // Circle
        System.out.print("\nEnter radius of circle: ");
        double radius = sc.nextDouble();
        circle c = new circle(radius);

        // Output
        System.out.println("\n--- Areas ---");
        System.out.println("Rectangle Area: " + r.area());
        System.out.println("Triangle Area: " + t.area());
        System.out.println("Square Area: " + s.area());
        System.out.println("Circle Area: " + c.area());

        sc.close();
    }
}