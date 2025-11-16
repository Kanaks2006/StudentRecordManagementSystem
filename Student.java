import java.util.Scanner;

public class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private String grade;

    public Student() {}

    public Student(int rollNo, String name, String email, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        this.rollNo = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Name: ");
        this.name = sc.nextLine();

        System.out.print("Enter Email: ");
        this.email = sc.nextLine();

        System.out.print("Enter Course: ");
        this.course = sc.nextLine();

        System.out.print("Enter Marks: ");
        this.marks = Double.parseDouble(sc.nextLine());

        calculateGrade();
    }

    public void calculateGrade() {
        if (marks >= 85) grade = "A";
        else if (marks >= 70) grade = "B";
        else if (marks >= 55) grade = "C";
        else grade = "D";
    }

    public void displayDetails() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }

    @Override
    public void displayInfo() {
        displayDetails();
    }

    public int getRollNo() { return rollNo; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return rollNo + "," + name + "," + email + "," + course + "," + marks;
    }

    public static Student fromString(String line) {
        String[] p = line.split(",");
        return new Student(
            Integer.parseInt(p[0]),
            p[1],
            p[2],
            p[3],
            Double.parseDouble(p[4])
        );
    }
}

