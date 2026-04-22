# 🎓 Student Portal System

A comprehensive **Java-based Student Management System** built using Object-Oriented Programming principles. This console application allows students to view their academic information and enables administrators to manage student records efficiently.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Concepts-blue?style=for-the-badge)
![Console](https://img.shields.io/badge/Console-Application-green?style=for-the-badge)

---

## 📋 Table of Contents

- [Features](#-features)
- [OOP Concepts Implemented](#-oop-concepts-implemented)
- [Project Structure](#-project-structure)
- [Installation & Setup](#-installation--setup)
- [How to Use](#-how-to-use)
- [Demo Credentials](#-demo-credentials)
- [Screenshots](#-screenshots)
- [Classes Overview](#-classes-overview)
- [Future Enhancements](#-future-enhancements)
- [Contributing](#-contributing)
- [License](#-license)
- [Contact](#-contact)

---

## ✨ Features

### 👨‍🎓 Student Features
- **Secure Login System** - Username and password authentication
- **View Profile** - Display complete student information
- **Check Grades** - View subject-wise marks and letter grades
- **Calculate CGPA** - Automatic CGPA calculation (0-4.0 scale)
- **Track Attendance** - Visual attendance bar with percentage
- **Notice Board** - View important announcements and updates

### 👨‍💼 Admin Features
- **Add New Students** - Register students with complete details
- **Post Notices** - Announce important information
- **View All Students** - List all registered students with key details
- **Data Persistence** - Save all data to text files

### 🔧 System Features
- **File I/O Operations** - Automatic data saving to `.txt` files
- **Input Validation** - Safe input handling with error messages
- **Clean UI** - Formatted console interface with borders
- **Pre-loaded Demo Data** - Sample students and notices for testing

---

## 🎯 OOP Concepts Implemented

This project demonstrates **4 core pillars of Object-Oriented Programming**:

| Concept | Implementation |
|---------|----------------|
| **Encapsulation** | All classes use `private` fields with `public` getters/setters |
| **Abstraction** | `Displayable` interface enforces `displayInfo()` method |
| **Inheritance** | Student class implements `Displayable` interface |
| **Polymorphism** | Method overriding (`toString()`, `displayInfo()`) |

### Additional OOP Features:
- ✅ **Classes & Objects** - Student, Subject, Notice, Portal
- ✅ **ArrayLists** - Dynamic collections for students, subjects, and notices
- ✅ **Constructors** - Proper initialization of objects
- ✅ **Method Overloading** - Multiple constructors and methods
- ✅ **Access Modifiers** - Public, private encapsulation

---

## 📁 Project Structure

```
student-portal/
│
├── Main.java           # Entry point - handles menus and user interaction
├── Student.java        # Student model with subjects and attendance
├── Subject.java        # Subject model with marks and grade calculation
├── Notice.java         # Notice/announcement model
├── Portal.java         # Portal manager - handles login, data, and file I/O
├── Displayable.java    # Interface for displayable objects
│
├── students.txt        # Generated - stores student data
├── notices.txt         # Generated - stores notice data
│
└── README.md          # This file
```

---

## 🚀 Installation & Setup

### Prerequisites
- **Java JDK 8** or higher
- Any text editor or IDE (VS Code, IntelliJ IDEA, Eclipse, NetBeans)
- Terminal/Command Prompt

### Steps to Run

1. **Clone the Repository**
   ```bash
   git clone https://github.com/yourusername/student-portal.git
   cd student-portal
   ```

2. **Compile All Java Files**
   ```bash
   javac *.java
   ```

3. **Run the Application**
   ```bash
   java Main
   ```

4. **That's it!** The portal will launch with demo data pre-loaded.

---

## 📖 How to Use

### Main Menu Options

```
         STUDENT PORTAL
──────────────────────────────────────
  1. Student Login
  2. Admin Login
  3. Save & Exit
──────────────────────────────────────
```

### Student Dashboard

After logging in as a student, you can:

1. **My Profile** - View your complete academic profile
2. **My Grades** - Check all subject marks and CGPA
3. **My Attendance** - Visual attendance bar with status
4. **Notice Board** - Read all announcements
5. **Logout** - Return to main menu

### Admin Panel

After logging in as admin, you can:

1. **Add New Student** - Register a new student with subjects
2. **Add Notice** - Post announcements to the notice board
3. **View All Students** - List all registered students
4. **Back to Main Menu** - Return to login screen

---

## 🔑 Demo Credentials

The system comes with pre-loaded demo accounts:

### Student Accounts

| Username | Password | Name | Department | Semester |
|----------|----------|------|------------|----------|
| `ali` | `1234` | Ali Hassan | Computer Science | 3 |
| `sara` | `5678` | Sara Khan | Software Engineering | 2 |

### Admin Account

| Username | Password |
|----------|----------|
| `admin` | `admin123` |

---

## 📸 Screenshots

### Main Menu
```
──────────────────────────────────────
         STUDENT PORTAL
──────────────────────────────────────
  1. Student Login
  2. Admin Login
  3. Save & Exit
──────────────────────────────────────
```

### Student Profile
```
──────────────────────────────────────
        STUDENT PROFILE
──────────────────────────────────────
  Student ID     : S001
  Name           : Ali Hassan
  Username       : ali
  Department     : Computer Science
  Current        : Semester 3
  Attendance     : 88%
  CGPA           : 2.75 / 4.00
──────────────────────────────────────
```

### Grades Display
```
──────────────────────────────────────
           MY GRADES
──────────────────────────────────────
  Subject                | Marks  | Grade
  ────────────────────────────────────
  Object Oriented Programming | 85.0 | A
  Data Structures            | 72.0 | B
  Calculus                   | 60.0 | C
  Digital Logic Design       | 78.0 | B
  ────────────────────────────────────
  CGPA: 2.75 / 4.00
──────────────────────────────────────
```

### Attendance Visual
```
──────────────────────────────────────
         MY ATTENDANCE
──────────────────────────────────────
  Attendance : 88%
  [█████████████████░░░]
  Status: Excellent — keep it up!
──────────────────────────────────────
```

---

## 🏗️ Classes Overview

### 1. **Main.java**
- Entry point of the application
- Handles all user menus and navigation
- Manages student and admin login flows
- Contains helper methods for displaying screens

**Key Methods:**
- `main()` - Application entry point
- `studentLogin()` - Student authentication
- `adminLogin()` - Admin authentication
- `studentDashboard()` - Student menu system
- `adminPanel()` - Admin menu system

---

### 2. **Student.java**
Represents a student with complete academic information.

**Fields:**
- `id` - Unique student identifier
- `name` - Full name
- `username` - Login username
- `password` - Login password (encapsulated)
- `department` - Academic department
- `semester` - Current semester
- `attendance` - Attendance percentage (0-100)
- `subjects` - ArrayList of Subject objects

**Key Methods:**
- `getCGPA()` - Calculates CGPA from all subjects
- `addSubject()` - Add a new subject
- `displayInfo()` - Display complete profile (implements Displayable)
- `checkPassword()` - Secure password verification

---

### 3. **Subject.java**
Represents a single subject with marks and grade calculation.

**Fields:**
- `name` - Subject name
- `marks` - Marks obtained (out of 100)

**Key Methods:**
- `getGrade()` - Returns letter grade (A/B/C/D/F)
- `getGPA()` - Returns GPA points (4.0/3.0/2.0/1.0/0.0)
- `toString()` - Formatted subject display

**Grading Scale:**
| Marks | Grade | GPA |
|-------|-------|-----|
| 80-100 | A | 4.0 |
| 65-79 | B | 3.0 |
| 50-64 | C | 2.0 |
| 40-49 | D | 1.0 |
| 0-39 | F | 0.0 |

---

### 4. **Notice.java**
Simple class for announcements.

**Fields:**
- `title` - Notice title
- `message` - Notice content
- `date` - Date of posting (YYYY-MM-DD)

**Key Methods:**
- `toString()` - Formatted notice display

---

### 5. **Portal.java**
The "brain" of the system - manages all data and operations.

**Fields:**
- `students` - ArrayList of all students
- `notices` - ArrayList of all notices

**Key Methods:**
- `login()` - Authenticate student credentials
- `addStudent()` - Register new student
- `addNotice()` - Post new notice
- `saveToFile()` - Save data to text files
- `seedData()` - Load demo data on startup

**File Format:**
- `students.txt`: `ID,Name,Username,Department,Semester,Attendance`
- `notices.txt`: `Date|Title|Message`

---

### 6. **Displayable.java** (Interface)
Ensures any implementing class has a `displayInfo()` method.

```java
public interface Displayable {
    void displayInfo();
}
```

**Purpose:** Demonstrates **abstraction** - forces classes to implement specific behavior.

---

## 🔮 Future Enhancements

Potential features for future versions:

- [ ] **Database Integration** - MySQL/PostgreSQL instead of text files
- [ ] **GUI Interface** - JavaFX or Swing-based UI
- [ ] **Email Notifications** - Send notices via email
- [ ] **Fee Management** - Track fee payments
- [ ] **Timetable Module** - Class schedule management
- [ ] **Library System** - Book issue/return tracking
- [ ] **Result Generation** - PDF report cards
- [ ] **Multi-user Roles** - Teacher, Parent access levels
- [ ] **Attendance Marking** - Admin can mark daily attendance
- [ ] **Grade Statistics** - Charts and analytics
- [ ] **Password Encryption** - Hash passwords for security
- [ ] **Search Functionality** - Search students by name/ID
- [ ] **Edit/Delete Student** - Modify existing records
- [ ] **Semester-wise History** - Track progress over semesters

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** a new branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

### Contribution Ideas:
- Add new features from the enhancement list
- Improve error handling
- Write unit tests
- Improve documentation
- Fix bugs
- Optimize code performance

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2024 [Your Name]

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software...
```

---

## 📞 Contact

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com
- LinkedIn: [Your Name](https://linkedin.com/in/yourprofile)

**Project Link:** [https://github.com/yourusername/student-portal](https://github.com/yourusername/student-portal)

---

## 🙏 Acknowledgments

- Thanks to all contributors
- Inspired by real-world student management systems
- Built as a semester project to demonstrate OOP concepts
- Special thanks to the Java community

---

## 📊 Project Stats

![GitHub repo size](https://img.shields.io/github/repo-size/yourusername/student-portal)
![GitHub stars](https://img.shields.io/github/stars/yourusername/student-portal?style=social)
![GitHub forks](https://img.shields.io/github/forks/yourusername/student-portal?style=social)
![GitHub issues](https://img.shields.io/github/issues/yourusername/student-portal)
![GitHub pull requests](https://img.shields.io/github/issues-pr/yourusername/student-portal)

---

<div align="center">

### ⭐ If you found this project helpful, please give it a star!

**Made with ❤️ using Java**

</div>
