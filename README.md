# Ascent Labs – Task 5: Report Card Generator

**Internship:** Java Development Internship  
**Organization:** Ascent Labs  
**Task:** Task 5 – Report Card Generator  
**Submitted By:** Samiksha Santosh Singh


## Project Overview

The Report Card Generator is a Java application that reads student names and marks from a text file, calculates percentages and grades and generates a report in a separate output file.

## Features

- Reads student records from a text file.
- Calculates total marks and percentage.
- Assigns grades based on percentage.
- Handles invalid marks and missing files.
- Generates a formatted report.
- Calculates class average and identifies the topper.
- Uses exception handling for file operations.

## Technologies Used

- Java 21
- IntelliJ IDEA
- File Handling
- ArrayList
- Exception Handling
- Object-Oriented Programming

## Project Structure

```text
AscentLabs_Java_Task5
│
├── src
│   ├── Main.java
│   ├── Student.java
│   └── ReportCardGenerator.java
│
├── input
│   └── students.txt
│
├── output
│   └── report.txt
│
├── screenshots/
│
├── README.md
├── REFLECTION.md
└── sample-run.txt
```

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 is configured.
4. Add student details to `input/students.txt`.
5. Run `Main.java`.
6. View the generated report in `output/report.txt`.

## Input File Format

Each line contains a student name followed by five subject marks separated by commas.

```text
Samiksha,95,92,98,96,94
Virat,85,80,88,90,82
Yash,75,78,72,80,76
Gopali,65,60,68,70,62
Gautami,35,40,38,42,30
InvalidStudent,90,abc,80,70,85
```

## Sample Output

```text
_______________________
| STUDENT REPORT CARD |
_______________________

Student Name : Samiksha
Total Marks  : 475.00 / 500
Percentage   : 95.00%
Grade        : A+
______________________________________________________

Student Name : Virat
Total Marks  : 425.00 / 500
Percentage   : 85.00%
Grade        : A
______________________________________________________

Student Name : Yash
Total Marks  : 381.00 / 500
Percentage   : 76.20%
Grade        : B
______________________________________________________

Student Name : Gopali
Total Marks  : 325.00 / 500
Percentage   : 65.00%
Grade        : C
______________________________________________________

Student Name : Gautami
Total Marks  : 185.00 / 500
Percentage   : 37.00%
Grade        : F
______________________________________________________

_____________ CLASS SUMMARY _____________
Class Average : 71.64%
Class Topper  : Samiksha
Topper Percentage : 95.00%
Total Students: 5
__________________________________________
```

Invalid records are skipped with an appropriate error message, while valid records continue to be processed.

## Learning Outcomes

- Understanding Java file reading and writing.
- Using exception handling.
- Validating user data.
- Working with ArrayList and classes.
- Generating formatted reports.

## Internship
Completed as part of the Java Development Internship at Ascent Labs.

**Hashtags:** #AscentLabs #JavaDevelopment #JavaProgramming #LearningJava

