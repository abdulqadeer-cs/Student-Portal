/*
 * ============================================================
 *   Student Portal — Java OOP Semester Project
 *   Entry point: Main.java
 * ============================================================
 *
 * OOP Concepts used:
 *   ✓ Encapsulation  — private fields + getters in all classes
 *   ✓ Abstraction    — Displayable interface
 *   ✓ Classes        — Student, Subject, Notice, Portal
 *   ✓ ArrayList      — dynamic collections
 *   ✓ File I/O       — save to .txt files
 *
 * Demo login credentials:
 *   Student 1 → username: ali   | password: 1234
 *   Student 2 → username: sara  | password: 5678
 *   Admin     → username: admin | password: admin123
 *
 * Compile:  javac *.java
 * Run:      java Main
 * ============================================================
 */
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String  line = "─".repeat(38);

    // ── Entry point ───────────────────────────────────────
    public static void main(String[] args) {
        Portal portal = new Portal();
        portal.seedData();   // load demo students & notices

        System.out.println("\n  Welcome to the Student Portal!");
        System.out.println("  " + line);

        int option;
        do {
            showMainMenu();
            option = readInt();

            switch (option) {
                case 1: studentLogin(portal);  break;
                case 2: adminLogin(portal);    break;
                case 3:
                    System.out.println("\n" + line);
                    portal.saveToFile();
                    System.out.println("  Goodbye! Data saved.");
                    System.out.println(line);
                    break;
                default:
                    System.out.println("  Invalid choice. Enter 1, 2, or 3.");
            }
        } while (option != 3);

        sc.close();
    }

    // ── Main menu ─────────────────────────────────────────
    static void showMainMenu() {
        System.out.println("\n" + line);
        System.out.println("         STUDENT PORTAL");
        System.out.println(line);
        System.out.println("  1. Student Login");
        System.out.println("  2. Admin Login");
        System.out.println("  3. Save & Exit");
        System.out.println(line);
        System.out.print("  Enter option: ");
    }

    // ── Student login ─────────────────────────────────────
    static void studentLogin(Portal portal) {
        sc.nextLine();
        System.out.print("  Username: ");
        String user = sc.nextLine().trim();
        System.out.print("  Password: ");
        String pass = sc.nextLine().trim();

        Student found = portal.login(user, pass);
        if (found == null) {
            System.out.println("\n  Incorrect username or password!");
        } else {
            System.out.println("\n  Login successful! Welcome, " + found.getName());
            studentDashboard(found, portal);
        }
    }

    // ── Student dashboard ─────────────────────────────────
    static void studentDashboard(Student student, Portal portal) {
        int choice;
        do {
            System.out.println("\n" + line);
            System.out.println("  Hello, " + student.getName() + "!");
            System.out.println(line);
            System.out.println("  1. My Profile");
            System.out.println("  2. My Grades");
            System.out.println("  3. My Attendance");
            System.out.println("  4. Notice Board");
            System.out.println("  5. Logout");
            System.out.println(line);
            System.out.print("  Choice: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    student.displayInfo();
                    break;

                case 2:
                    showGrades(student);
                    break;

                case 3:
                    showAttendance(student);
                    break;

                case 4:
                    showNotices(portal);
                    break;

                case 5:
                    System.out.println("\n  Logged out successfully.");
                    break;

                default:
                    System.out.println("  Invalid choice.");
            }
        } while (choice != 5);
    }

    // ── Grades screen ─────────────────────────────────────
    static void showGrades(Student student) {
        System.out.println("\n" + line);
        System.out.println("           MY GRADES");
        System.out.println(line);

        ArrayList<Subject> subjects = student.getSubjects();
        if (subjects.isEmpty()) {
            System.out.println("  No subjects added yet.");
            return;
        }

        System.out.printf("  %-22s | %6s | %5s%n", "Subject", "Marks", "Grade");
        System.out.println("  " + "─".repeat(36));
        for (Subject sub : subjects) {
            System.out.println(sub);
        }
        System.out.println("  " + "─".repeat(36));
        System.out.printf("  CGPA: %.2f / 4.00%n", student.getCGPA());
        System.out.println(line);
    }

    // ── Attendance screen ─────────────────────────────────
    static void showAttendance(Student student) {
        int att = student.getAttendance();
        System.out.println("\n" + line);
        System.out.println("         MY ATTENDANCE");
        System.out.println(line);
        System.out.printf("  Attendance : %d%%%n", att);

        // Visual bar
        int filled = att / 5;
        System.out.print("  [");
        for (int i = 0; i < 20; i++) System.out.print(i < filled ? "█" : "░");
        System.out.println("]");

        // Status message
        if (att >= 90)      System.out.println("  Status: Excellent — keep it up!");
        else if (att >= 75) System.out.println("  Status: Satisfactory.");
        else                System.out.println("  WARNING: Below 75% — risk of detention!");
        System.out.println(line);
    }

    // ── Notice board ──────────────────────────────────────
    static void showNotices(Portal portal) {
        ArrayList<Notice> notices = portal.getNotices();
        System.out.println("\n" + line);
        System.out.println("          NOTICE BOARD");
        System.out.println(line);

        if (notices.isEmpty()) {
            System.out.println("  No notices at this time.");
        } else {
            for (Notice n : notices) {
                System.out.println(n);
            }
        }
        System.out.println("\n" + line);
    }

    // ── Admin login ───────────────────────────────────────
    static void adminLogin(Portal portal) {
        sc.nextLine();
        System.out.print("  Admin username: ");
        String user = sc.nextLine().trim();
        System.out.print("  Admin password: ");
        String pass = sc.nextLine().trim();

        // Simple hardcoded admin credentials
        if (!user.equals("admin") || !pass.equals("admin123")) {
            System.out.println("  Access denied!");
            return;
        }

        System.out.println("  Admin access granted.");
        adminPanel(portal);
    }

    // ── Admin panel ───────────────────────────────────────
    static void adminPanel(Portal portal) {
        int choice;
        do {
            System.out.println("\n" + line);
            System.out.println("          ADMIN PANEL");
            System.out.println(line);
            System.out.println("  1. Add New Student");
            System.out.println("  2. Add Notice");
            System.out.println("  3. View All Students");
            System.out.println("  4. Back to Main Menu");
            System.out.println(line);
            System.out.print("  Choice: ");
            choice = readInt();

            switch (choice) {
                case 1: addStudent(portal); break;
                case 2: addNotice(portal);  break;
                case 3: listStudents(portal); break;
                case 4: System.out.println("  Returning to main menu."); break;
                default: System.out.println("  Invalid choice.");
            }
        } while (choice != 4);
    }

    // ── Add student (admin) ───────────────────────────────
    static void addStudent(Portal portal) {
        sc.nextLine();
        System.out.println("\n  --- Add New Student ---");
        System.out.print("  Student ID  : "); String id   = sc.nextLine().trim();
        System.out.print("  Full Name   : "); String name = sc.nextLine().trim();
        System.out.print("  Username    : "); String user = sc.nextLine().trim();
        System.out.print("  Password    : "); String pass = sc.nextLine().trim();
        System.out.print("  Department  : "); String dept = sc.nextLine().trim();
        System.out.print("  Semester    : "); int    sem  = readInt();
        sc.nextLine();

        Student s = new Student(id, name, user, pass, dept, sem);

        System.out.print("  How many subjects? "); int count = readInt(); sc.nextLine();
        for (int i = 0; i < count; i++) {
            System.out.print("  Subject " + (i+1) + " name  : "); String sName = sc.nextLine().trim();
            System.out.print("  Subject " + (i+1) + " marks : "); double marks = sc.nextDouble(); sc.nextLine();
            s.addSubject(new Subject(sName, marks));
        }

        System.out.print("  Attendance % : "); int att = readInt(); sc.nextLine();
        s.setAttendance(att);

        portal.addStudent(s);
        System.out.println("  Student '" + name + "' added successfully!");
    }

    // ── Add notice (admin) ────────────────────────────────
    static void addNotice(Portal portal) {
        sc.nextLine();
        System.out.println("\n  --- Add Notice ---");
        System.out.print("  Date (YYYY-MM-DD) : "); String date  = sc.nextLine().trim();
        System.out.print("  Title             : "); String title = sc.nextLine().trim();
        System.out.print("  Message           : "); String msg   = sc.nextLine().trim();
        portal.addNotice(new Notice(title, msg, date));
        System.out.println("  Notice added to board!");
    }

    // ── List all students (admin) ─────────────────────────
    static void listStudents(Portal portal) {
        System.out.println("\n" + line);
        System.out.println("  ALL REGISTERED STUDENTS");
        System.out.println(line);
        System.out.printf("  %-6s %-18s %-10s %-4s%n", "ID", "Name", "Dept", "Att");
        System.out.println("  " + "─".repeat(42));
        for (Student s : portal.getStudents()) {
            System.out.printf("  %-6s %-18s %-10s %d%%%n",
                s.getId(),
                s.getName(),
                s.getDepartment().length() > 9
                    ? s.getDepartment().substring(0, 9) : s.getDepartment(),
                s.getAttendance());
        }
        System.out.println(line);
    }

    // ── Safe integer reader ───────────────────────────────
    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  Please enter a number: ");
            }
        }
    }
}
