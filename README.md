# CodeAlpha_StudentGradeTracker

Java Programming Internship – **Task 1: Student Grade Tracker** (CodeAlpha)

A console-based Java application to input and manage student grades.

## Features
- Add, view, update and remove students (stored in an `ArrayList`)
- Calculates **average, highest and lowest** scores
- Letter grade for each student (A–F)
- **Summary report** of all students
- Input validation (grades must be 0–100, no empty names, no duplicates)

## Project Structure
```
CodeAlpha_StudentGradeTracker/
├── Student.java               # Student model (name, grade, letter grade)
├── StudentGradeTracker.java   # Main program (menu, calculations, report)
└── README.md
```

## How to Run
Requires JDK 14+ (uses switch expressions).

```bash
javac *.java
java StudentGradeTracker
```

## Sample Output
```
========== SUMMARY REPORT ==========
No.  Name                 Grade    Letter
------------------------------------
1    Asha                 92.50    A
2    Ravi                 78.00    C
------------------------------------
Total students : 2
Average score  : 85.25
Highest score  : 92.50 (Asha)
Lowest score   : 78.00 (Ravi)
====================================
```
