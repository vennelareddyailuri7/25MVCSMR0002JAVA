package PRACTICAL.session4;

class Shape {

    double area() {
        return 0;
    }

    public String toString() {
        return "Shape";
    }
}

// Circle subclass
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle with radius: " + radius;
    }
}

// Rectangle subclass
class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle with length: " + length
                + " and width: " + width;
    }
}

// Triangle subclass
class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle with base: " + base
                + " and height: " + height;
    }
}

// Driver class
public class ShapeDemo {
    public static void main(String[] args) {

        // Array of Shape references
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(10, 4),
                new Triangle(6, 8)
        };

        // Runtime polymorphism
        for (Shape s : shapes) {
            System.out.println(s);
            System.out.println("Area: " + s.area());
            System.out.println("----------------");
        }
    }
}

