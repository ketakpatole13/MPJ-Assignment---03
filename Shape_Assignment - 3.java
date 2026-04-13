package polymorphism;

class Shape {

    private static final double PI = 3.14;

    double area;

    // Constructor Overloading: Default constructor
    public Shape() {
        this.area = 0;
    }

    // Constructor Overloading: Computes area of a square from side length
    public Shape(double side) {
        this.area = side * side;
    }

    // Method Overloading: Computes area of a circle (1 parameter)
    void calculateArea(double radius) {
        double result = PI * radius * radius;
        System.out.println("Area of Circle: " + result);
    }

    // Method Overloading: Computes area of a rectangle (2 parameters)
    void calculateArea(double length, double width) {
        double result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}

public class ShapeDemo {

    public static void main(String[] args) {
        // Overloaded constructor: computes square area at construction time
        Shape square = new Shape(5.0);
        System.out.println("Area of Square (from constructor): " + square.area);

        // Overloaded methods: compute area on demand
        Shape helper = new Shape();
        helper.calculateArea(4.0);        // Circle
        helper.calculateArea(5.0, 6.0);   // Rectangle
    }
}
