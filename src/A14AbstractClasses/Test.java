package A14AbstractClasses;

import java.util.Scanner;

abstract class Shape{
    public abstract double computeArea();
}
class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double computeArea() {
        return Math.PI * (Math.pow(radius,2));
    }
}
class Rectangle extends Shape{
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double computeArea() {
        return length * width;
    }
}
class Hexagon extends Shape{
    private double side;

    public Hexagon(double side) {
        this.side = side;
    }

    @Override
    public double computeArea() {
        return ((3 * Math.sqrt(3)) / 2) * Math.pow(side,2);
    }
}
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //circle
        double radius = sc.nextDouble();
        Circle circle = new Circle(radius);

        //rectangle
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        Rectangle rectangle = new Rectangle(length,width);

        //hexagon
        double side = sc.nextDouble();
        Hexagon hexagon = new Hexagon(side);


        System.out.printf("Circle area: %.5f%n" , circle.computeArea());
        System.out.printf("Rectangle area: %.1f%n" , rectangle.computeArea());
        System.out.printf("Hexagon area: %.5f%n" , hexagon.computeArea());
    }
}
