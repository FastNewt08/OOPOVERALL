package GeoCalculator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

abstract class Shape{
    private String shapeName;

    public Shape(String shapeName) {
        this.shapeName = shapeName;
    }
    public String getShapeName() {
        return shapeName;
    }
    public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }
    public abstract double getArea();
    public abstract double getPerimeter();

    public String toString(){
        return "Shape: " + shapeName + " | Area: " + getArea() + " | Perimeter: " + getPerimeter();
    }
}
class Rectangle extends Shape{
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
    @Override
    public double getArea(){
        return length * width;
    }
    @Override
    public double getPerimeter(){
        return Math.pow(length,2) + Math.pow(width,2);
    }
    @Override
    public String toString(){
        return super.toString();
    }
}
class Circle extends Shape{
    private double radius;

    public Circle (double radius){
        super("Circle");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * (Math.pow(radius,2));
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    public String toString(){
        return super.toString();
    }
}
public class GeometryCalculator {
    public static ArrayList<Shape> shapes = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    public static void addRectangle(){
        System.out.println("Enter Length: ");
        double length =sc.nextDouble();
        System.out.println("Enter Width: ");
        double width = sc.nextDouble();

        Rectangle rectangle = new Rectangle(length, width);
        shapes.add(rectangle);
        System.out.println("Rectangle added successfully.");
    }
    public static void addCircle(){
        System.out.println("Enter Radius: ");
        double radius =sc.nextDouble();

        Circle circle = new Circle(radius);
        shapes.add(circle);
        System.out.println("Circle added successfully.");
    }
    public static void displayAllShapes(){
        if (shapes.isEmpty()){
            System.out.println("Empty list.");
            return;
        }
        System.out.println("=== LIST OF SHAPES ===");
        for (Shape shape : shapes){
            System.out.println(shape);
        }
    }
    public static void sortShapes(){
        if (shapes.isEmpty()){
            System.out.println("Empty list.");
            return;
        }

        shapes.sort(Comparator.comparingDouble(Shape::getArea));
        displayAllShapes();
    }
    public static void displayMenu(){
        System.out.println("=== Geometry Calculator ===");
        System.out.println("1. Add Rectangle");
        System.out.println("2. Add Circle");
        System.out.println("3. Display All Shapes");
        System.out.println("4. Sort Shapes by Area");
        System.out.println("5. Exit");
        System.out.println("Enter choice: ");
    }

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    addRectangle();
                    break;
                case 2:
                    addCircle();
                    break;
                case 3:
                    displayAllShapes();
                    break;
                case 4:
                    sortShapes();
                    break;
            }
        } while ((!(choice == 5)));
        System.out.println("Exiting...");
    }
}
