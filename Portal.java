/*
 * Portal.java
 * Manages all students and notices. Handles login, search, and file I/O.
 * This is the "brain" of the system.
 */
import java.util.*;
import java.io.*;

public class Portal {

    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Notice>  notices  = new ArrayList<>();

    // ── Login ─────────────────────────────────────────────
    // Returns the matching Student, or null if not found
    public Student login(String username, String password) {
        for (Student s : students) {
            if (s.getUsername().equals(username) && s.checkPassword(password))
                return s;
        }
        return null;
    }

    // ── Add data ──────────────────────────────────────────
    public void addStudent(Student s) { students.add(s); }
    public void addNotice(Notice n)   { notices.add(n);  }

    // ── Getters ───────────────────────────────────────────
    public ArrayList<Notice>  getNotices()  { return notices;  }
    public ArrayList<Student> getStudents() { return students; }

    // ── Save to file ──────────────────────────────────────
    public void saveToFile() {
        // Save students
        try (FileWriter fw = new FileWriter("students.txt")) {
            for (Student s : students) {
                fw.write(s.getId()         + ","
                       + s.getName()       + ","
                       + s.getUsername()   + ","
                       + s.getDepartment() + ","
                       + s.getSemester()   + ","
                       + s.getAttendance() + "\n");
            }
            System.out.println("  Students saved to students.txt");
        } catch (IOException e) {
            System.out.println("  Error saving students: " + e.getMessage());
        }

        // Save notices
        try (FileWriter fw = new FileWriter("notices.txt")) {
            for (Notice n : notices) {
                fw.write(n.getDate() + "|" + n.getTitle() + "|" + n.getMessage() + "\n");
            }
            System.out.println("  Notices saved to notices.txt");
        } catch (IOException e) {
            System.out.println("  Error saving notices: " + e.getMessage());
        }
    }

    // ── Seed demo data ────────────────────────────────────
    // Pre-loads two students so the portal works on first run
    public void seedData() {
        // Student 1
        Student s1 = new Student("S001", "Ali Hassan", "ali", "1234", "Computer Science", 3);
        s1.addSubject(new Subject("Object Oriented Programming", 85));
        s1.addSubject(new Subject("Data Structures",            72));
        s1.addSubject(new Subject("Calculus",                   60));
        s1.addSubject(new Subject("Digital Logic Design",       78));
        s1.setAttendance(88);
        students.add(s1);

        // Student 2
        Student s2 = new Student("S002", "Sara Khan", "sara", "5678", "Software Engineering", 2);
        s2.addSubject(new Subject("Programming Fundamentals",   90));
        s2.addSubject(new Subject("Discrete Mathematics",       68));
        s2.addSubject(new Subject("English Communication",      80));
        s2.setAttendance(95);
        students.add(s2);

        // Notices
        notices.add(new Notice("Mid-term Exams",    "Mid exams begin on November 10. Prepare accordingly.", "2024-11-01"));
        notices.add(new Notice("Campus Holiday",    "Campus will remain closed on Friday November 8.",      "2024-11-02"));
        notices.add(new Notice("Fee Submission",    "Last date for fee submission is November 15.",         "2024-11-03"));
        notices.add(new Notice("Lab Report Due",    "OOP lab reports must be submitted by November 9.",     "2024-11-04"));
    }
}
