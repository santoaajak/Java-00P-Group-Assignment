public class Shape {

    // Q5 (a): Method Overloading vs Method Overriding

    /*
     * Method overloading means creating multiple methods
     * with the same name but different parameters.
     *
     * Method overriding means a subclass provides its
     * own implementation of a method inherited from
     * its parent class.
     *
     * Overloading is resolved at compile time.
     * Overriding is resolved at runtime.
     */

    // Q5 (b): Parent class Shape

    double area() {
        return 0;
    }

    String name() {
        return "Shape";
    }

    // Q5 (c): Find the shape with the biggest area

    static Shape largest(Shape[] shapes) {

        Shape biggest = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > biggest.area()) {
                biggest = shapes[i];
            }
        }

        return biggest;
    }

    public static void main(String[] args) {

        // Create different shape objects
        Shape[] shapes = {
                new Circle(5),
                new Square(4),
                new Triangle(6, 3)
        };

        // Display each shape and its area
        for (Shape shape : shapes) {
            System.out.println(
                    shape.name() + " area: " + shape.area()
            );
        }

        // Find the shape with the largest area
        Shape biggest = largest(shapes);

        System.out.println("\nLargest shape: " + biggest.name());
        System.out.println("Largest area: " + biggest.area());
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
        return Math.PI * radius * radius;
    }

    @Override
    String name() {
        return "Circle";
    }
}

// Square subclass
class Square extends Shape {

    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }

    @Override
    String name() {
        return "Square";
    }
}

// Triangle subclass
class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    String name() {
        return "Triangle";
    }
}

/*
 * Why does largest() work with future shape types?
 *
 * Because all shapes inherit from Shape and override
 * the area() method. Java uses runtime polymorphism
 * to call the correct area() method for each object.
 *
 * Therefore, new shape types can be added without
 * changing the largest() method.
 */