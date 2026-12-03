public class Rectangle {

    //Question 2 a:
    // A constructor in Java is a special of code used to initialize an object when it is created.
    // It has the same name as the class and does not have a return type, not even void.

    //Ordinary method: it is used to perform a specific task or operation.
    // It has a return type, which can be any valid data type, including  void.
    // A method can be called multiple times on an object to perform different or calculations.

    //Difference between a constructor and an ordinary method:
    //1. A constructor used to initialize an object, while an ordinary method is used to perform a specific
    //task or operation.
    //2. A constructor has the same name as the class and does not have a return type, while an ordinary
    //method has a different name and a return type.

    //Question 2 b&c:

    double width;
    double height;

    public Rectangle() {
        this(1.0, 1.0);
    }

    public Rectangle(double side) {
        this(side, side);
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }

    void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    void scale(double fx, double fy) {
        this.width *= fx;
        this.height *= fy;
    }

    //main method to test the Rectangle class
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5.0);
        Rectangle r3 = new Rectangle(4.0, 6.0);

        System.out.println("Area of r1:" + r1.area() + ",Perimeter of r1:" + r1.perimeter());
        System.out.println("Area of r2: " + r2.area() + ",Perimeter of r2:" + r2.perimeter());
        System.out.println("Area of r3: " + r3.area() + ", Perimeter of r3:" + r3.perimeter());
    }
}
