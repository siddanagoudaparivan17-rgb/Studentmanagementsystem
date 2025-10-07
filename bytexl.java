import java.util.*;

abstract class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    abstract void displayDetails();
}

class Student extends Person {
    private int studentId;
    private double marks;
    static int count = 0;
    Student(String name, int age, int studentId, double marks) {
        super(name, age);
        this.studentId = studentId;
        this.marks = marks;
        count++;
    }
    public int getStudentId() {
        return studentId;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    public double getMarks() {
        return marks;
    }
    @Override
    void displayDetails() {
        System.out.println("ID: " + studentId + " | Name: " + name + " | Age: " + age + " | Marks: " + marks);
    }
    public final void sayHello() {
        System.out.println("Hello, I am " + name);
    }
    @Override
    protected void finalize() {
        System.out.println("Object destroyed: " + name);
    }
}

class GraduateStudent extends Student {
    String specialization;
    GraduateStudent(String name, int age, int studentId, double marks, String specialization) {
        super(name, age, studentId, marks);
        this.specialization = specialization;
    }
    @Override
    void displayDetails() {
        System.out.println("ID: " + getStudentId() + " | Name: " + name + " | Age: " + age +
                " | Marks: " + getMarks() + " | Specialization: " + specialization);
    }
}

public class bytexl{
    public static void main(String[] args) {
        try {
            Student s1 = new Student("Siddu", 20, 101, 92.5);
            Student s2 = new Student("Sandeep", 21, 102, 90.2);
            GraduateStudent s3 = new GraduateStudent("Ramu", 22, 103, 88.9, "AI & ML");
            Student[] arr = {s1, s2, s3};
            System.out.println("\n--- Student Details ---");
            for (Student s : arr)
                s.displayDetails();
            ArrayList<Student> studentList = new ArrayList<>(Arrays.asList(arr));
            System.out.println("--- Using Collections ---");
            for (Student s : studentList)
                System.out.println(s.getStudentId() + " - " + s.name);
            System.out.println("\nTotal Students: " + Student.count);
            System.out.println("--- Exception Handling ---");
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Error: Division by zero not allowed in the program.");
            } finally {
                System.out.println("Handled exception safely.");
            }
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e);
        } finally {
            System.out.println("Program Completed Successfully.");
        }
    }
}
