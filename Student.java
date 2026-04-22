/*
 * Student.java
 * Core class of the portal. Holds student info, subjects, and attendance.
 * Demonstrates:
 *   - Encapsulation  (private fields + getters/setters)
 *   - Interface      (implements Displayable)
 *   - ArrayList      (dynamic list of subjects)
 */
import java.util.ArrayList;

public class Student implements Displayable {

    private String  id;
    private String  name;
    private String  username;
    private String  password;
    private int     attendance;        // percentage 0–100
    private String  department;
    private int     semester;
    private ArrayList<Subject> subjects;

    // Constructor
    public Student(String id, String name, String username,
                   String password, String department, int semester) {
        this.id         = id;
        this.name       = name;
        this.username   = username;
        this.password   = password;
        this.department = department;
        this.semester   = semester;
        this.attendance = 100;
        this.subjects   = new ArrayList<>();
    }

    // ── Getters ──────────────────────────────────────────
    public String  getId()         { return id;         }
    public String  getName()       { return name;       }
    public String  getUsername()   { return username;   }
    public String  getDepartment() { return department; }
    public int     getSemester()   { return semester;   }
    public int     getAttendance() { return attendance; }

    // Password check (never expose the raw password)
    public boolean checkPassword(String pw) {
        return password.equals(pw);
    }

    // ── Setters ──────────────────────────────────────────
    public void setAttendance(int a) {
        if (a >= 0 && a <= 100) this.attendance = a;
    }

    // ── Subjects ─────────────────────────────────────────
    public void addSubject(Subject s)              { subjects.add(s); }
    public ArrayList<Subject> getSubjects()        { return subjects; }

    // Calculate CGPA from all subjects
    public double getCGPA() {
        if (subjects.isEmpty()) return 0.0;
        double total = 0;
        for (Subject s : subjects) total += s.getGPA();
        return total / subjects.size();
    }

    // ── Displayable interface ─────────────────────────────
    @Override
    public void displayInfo() {
        String line = "─".repeat(38);
        System.out.println("\n" + line);
        System.out.println("        STUDENT PROFILE");
        System.out.println(line);
        System.out.printf("  %-14s : %s%n", "Student ID",  id);
        System.out.printf("  %-14s : %s%n", "Name",        name);
        System.out.printf("  %-14s : %s%n", "Username",    username);
        System.out.printf("  %-14s : %s%n", "Department",  department);
        System.out.printf("  %-14s : Semester %d%n", "Current",  semester);
        System.out.printf("  %-14s : %d%%%n", "Attendance", attendance);
        System.out.printf("  %-14s : %.2f / 4.00%n", "CGPA",  getCGPA());
        System.out.println(line);
    }
}
