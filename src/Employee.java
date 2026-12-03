public class Employee {

    // Q4(a): THEORY - STATIC FIELD AND INSTANCE FIELD

    // A static field belongs to the class itself.
    // It is shared by all objects created from that class.
    //
    // An instance field belongs to an individual object.
    // Each object has its own separate copy of the field.
    //
    // Difference:
    // A static field is shared among all objects,
    // while an instance field is unique to each object.

    // Q4(b): THEORY - SUPER KEYWORD

    // The super keyword refers to the immediate parent class.
    //
    // 1. In a constructor:
    // super() is used to call the constructor of the parent class.
    //
    // Example: super(name, baseSalary);
    //
    // 2. In a method:
    // super is used to access a method from the parent class.
    //
    // Example: super.monthlyPay();

    // Q4(c): EMPLOYEE CLASS

    protected String name;
    protected double baseSalary;

    // Constructor
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Monthly pay method
    public double monthlyPay() {
        return baseSalary;
    }

    // Describe method
    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }


    // Q4(d): MANAGER CLASS

    public static void main(String[] args) {

        Employee employee = new Employee("John", 1000);

        Manager manager = new Manager("David", 2000, 500);

        Intern intern = new Intern("Peter", 1000);

        employee.describe();
        manager.describe();
        intern.describe();
    }
}


// Manager inherits from Employee
class Manager extends Employee {

    double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}


// ==========================================
// Q4(e): INTERN CLASS
// ==========================================

// Intern inherits from Employee
class Intern extends Employee {

    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2;
    }
}


// @Override is useful because it tells Java that a method
// is intended to replace a method from the parent class.
// It helps the compiler detect mistakes in method overriding