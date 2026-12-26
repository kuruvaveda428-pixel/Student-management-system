# Student-management-system
Student Grade Manager (Console)
Project Description

Student Grade Manager is a Java console-based application used to manage student details, calculate marks, percentages, and grades.

The application allows users to add students, display student reports, find the class topper, and search for students using their roll numbers.

Technologies Used
Java
Scanner
ArrayList
Classes and Objects
Methods
Exception Handling
Features
Add student details.
Store marks for 5 subjects.
Validate marks between 0 and 100.
Reject duplicate roll numbers.
Handle invalid input without crashing.
Calculate total marks.
Calculate percentage.
Calculate grades automatically.
Display a formatted student report.
Find the class topper.
Search students by roll number.
Grade Criteria
Percentage	Grade
90–100	A
75–89.99	B
60–74.99	C
40–59.99	D
Below 40	F
How to Run the Program
Step 1: Save the Java File

Save the complete code as:

Main.java

Step 2: Compile the Program

Open the terminal and execute:

bash
javac Main.java

Step 3: Run the Program

Execute:

bash
java Main

Sample Output
text
===== STUDENT GRADE MANAGER =====
1. Add Student
2. Display Student Report
3. Find Class Topper
4. Search Student by Roll Number
5. Exit

Enter your choice: 1

Enter student name: Rahul
Enter roll number: 101
Enter marks for subject 1: 95
Enter marks for subject 2: 90
Enter marks for subject 3: 85
Enter marks for subject 4: 92
Enter marks for subject 5: 88

Student added successfully!

Student Report
text
================ STUDENT REPORT ================

Name            Roll No      Total      Percentage  Grade
-------------------------------------------------------------
Rahul           101          450        90.00       A

Input Validation
Marks below 0 or above 100 are rejected.
Duplicate roll numbers are not allowed.
Text entered instead of numbers is handled safely.
Empty student names are rejected.
Roll numbers must be positive.
Project Structure
text
Student-Grade-Manager/
│
├── Main.java
└── README.md

Author

Your Name

Conclusion

This project demonstrates basic Java programming concepts such as classes, objects, methods, ArrayList, Scanner, loops, conditional statements, and exception handling.
