public class Student {

    // Q3(a) THEORY

    // Encapsulation is the process of wrapping data
    // and methods into a single unit called a class.
    //
    // It protects data by making fields private and
    // providing public getters and setters.
    //
    // Benefits:
    // 1. Data security: Prevents direct unauthorized
    //    access to the fields.
    //
    // 2. Data validation: Allows us to control and
    //    validate values assigned to variables.

    // Q3(b) PRIVATE FIELDS

    private String name;
    private int age;
    private double grade;

    // CONSTRUCTOR

    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    // GETTERS

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    // SETTERS

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Name cannot be null or blank"
            );
        }

        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 5 and 100"
            );
        }

        this.age = age;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException(
                    "Grade must be between 0 and 20"
            );
        }

        this.grade = grade;
    }

    // Q3(c) PASSING METHOD

    public boolean isPassing() {
        return grade >= 10;
    }

    // Q3(d) THEORY

    // Removing the setter for name makes the class safer
    // because the name cannot be changed after the object
    // has been created.
    //
    // This prevents unauthorized or accidental changes
    // to the student's name.

    // MAIN METHOD FOR TESTING

    public static void main(String[] args) {

        Student student = new Student("John", 24, 15);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Grade: " + student.getGrade());

        System.out.println("Passing: " + student.isPassing());
    }
}