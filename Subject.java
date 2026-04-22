/*
 * Subject.java
 * Represents a single subject and its marks for a student.
 * Demonstrates: Encapsulation (private fields + getters)
 */
public class Subject {

    private String name;
    private double marks;   // out of 100

    // Constructor
    public Subject(String name, double marks) {
        this.name  = name;
        this.marks = marks;
    }

    // Getters
    public String getName()  { return name;  }
    public double getMarks() { return marks; }

    // Calculate letter grade from marks
    public String getGrade() {
        if (marks >= 80) return "A";
        if (marks >= 65) return "B";
        if (marks >= 50) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    // GPA points per subject (used for CGPA calculation)
    public double getGPA() {
        if (marks >= 80) return 4.0;
        if (marks >= 65) return 3.0;
        if (marks >= 50) return 2.0;
        if (marks >= 40) return 1.0;
        return 0.0;
    }

    @Override
    public String toString() {
        return String.format("  %-20s | Marks: %5.1f | Grade: %s", name, marks, getGrade());
    }
}
