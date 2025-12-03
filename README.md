# 📊 Student Grade Tracker System

A comprehensive Java-based console application for tracking and managing student grades, developed as part of the **CodeAlpha Java Programming Internship** (December 2025).

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Status](https://img.shields.io/badge/Status-Complete-success?style=for-the-badge)

## 📋 Table of Contents
- [About](#about)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Installation](#installation)
- [Usage](#usage)
- [Screenshots](#screenshots)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [Developer](#developer)

## 🎯 About

The Student Grade Tracker is an interactive console application that allows users to efficiently manage and analyze student grades. It provides a user-friendly menu-driven interface for adding, removing, and analyzing academic performance data.

## ✨ Features

- ✅ **Add Grades** - Input grades with automatic validation (0-100 range)
- ❌ **Remove Grades** - Delete specific grades from student records
- 📋 **View All Grades** - Display complete list of recorded grades
- 📊 **Calculate Average** - Automatic grade average calculation (rounded to 2 decimals)
- 🏆 **Highest Grade** - Find the best performance score
- 📉 **Lowest Grade** - Identify the lowest score
- 🎓 **Letter Grade** - Automatic letter grade assignment (A, B, C, D, F)
- 📄 **Generate Report** - Comprehensive grade report with all statistics
- 🛡️ **Input Validation** - Robust error handling and data validation
- 🎨 **Interactive Menu** - Easy-to-use console interface

## 🛠️ Technologies Used

- **Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections:** ArrayList
- **Input/Output:** Scanner, System.out
- **Version Control:** Git & GitHub

## 💻 Installation

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any Java IDE (Eclipse, IntelliJ IDEA, VS Code) or terminal

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/student-grade-tracker.git
   cd student-grade-tracker
   ```

2. **Compile the program**
   ```bash
   javac com/codealpha/gradetracker/Student.java
   ```

3. **Run the application**
   ```bash
   java com.codealpha.gradetracker.Student
   ```

## 🚀 Usage

1. Launch the application
2. Enter student name and ID when prompted
3. Use the interactive menu to:

```
========== MENU ==========
1. Add Grade
2. Remove Grade
3. Display All Grades
4. Display Grade Report
5. Exit
```

### Example Workflow

```
Enter student name: Bismark Mankata
Enter student ID: S003

========== MENU ==========
1. Add Grade
Enter your choice: 1
Enter grade (0-100): 85.5
Grade 85.5 added successfully!

Enter your choice: 4

========== GRADE REPORT ==========
Student Name: Bismark Mankata
Student ID: S003
Total Grades: 3
Highest Grade: 92.0
Lowest Grade: 78.5
Average Grade: 85.33
Letter Grade: B
==================================
```

## 📸 Screenshots

### Main Menu
```
========================================
   STUDENT GRADE TRACKER SYSTEM
   CodeAlpha Internship Project
========================================
```

### Grade Report
```
========== GRADE REPORT ==========
Student Name: Bismark Mankata
Student ID: S003
Total Grades: 3
Highest Grade: 92.0
Lowest Grade: 78.5
Average Grade: 85.33
Letter Grade: B
==================================
```

## 📁 Project Structure

```
student-grade-tracker/
│
├── com/
│   └── codealpha/
│       └── gradetracker/
│           └── Student.java       # Main application class
│
├── README.md                       # Project documentation
└── .gitignore                      # Git ignore file
```

## 🎓 Grading Scale

| Letter Grade | Percentage Range |
|--------------|------------------|
| A            | 90 - 100         |
| B            | 80 - 89          |
| C            | 70 - 79          |
| D            | 60 - 69          |
| F            | 0 - 59           |

## 🤝 Contributing

This is an internship project, but suggestions and feedback are welcome!

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 👨‍💻 Developer

**Bismark Mankata**  
Student ID: CA/DE1/1590  
CodeAlpha Java Programming Internship  
Duration: December 1 - 30, 2025

## 📧 Contact

For questions or feedback, please reach out through GitHub issues.

## 📄 License

This project is part of an educational internship program at CodeAlpha.

---

⭐ **If you found this project helpful, please give it a star!** ⭐

---

*Developed with ☕ and Java*