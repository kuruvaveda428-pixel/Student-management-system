
import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {

    private String name;
    private int rollNumber;
    private int[] marks;

    
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    
    public int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    
    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    
    public String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "F";
        }
    }
}


public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    
    public static int readInteger(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    
    public static boolean isDuplicate(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return true;
            }
        }
        return false;
    }

    
    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        int rollNumber;

        while (true) {
            rollNumber = readInteger("Enter roll number: ");

            if (rollNumber <= 0) {
                System.out.println("Roll number must be positive!");
            } else if (isDuplicate(rollNumber)) {
                System.out.println("Duplicate roll number! Try again.");
            } else {
                break;
            }
        }

        int[] marks = new int[5];

        
        for (int i = 0; i < 5; i++) {

            while (true) {
                int mark = readInteger(
                    "Enter marks for subject " + (i + 1) + ": "
                );

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println(
                        "Invalid marks! Enter marks between 0 and 100."
                    );
                }
            }
        }

        Student student = new Student(name, rollNumber, marks);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    
    public static void displayReport() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        System.out.println("\n================ STUDENT REPORT ================");

        System.out.printf(
            "%-15s %-12s %-10s %-12s %-8s%n",
            "Name", "Roll No", "Total", "Percentage", "Grade"
        );

        System.out.println(
            "-------------------------------------------------------------"
        );

        for (Student s : students) {
            System.out.printf(
                "%-15s %-12d %-10d %-11.2f %-8s%n",
                s.getName(),
                s.getRollNumber(),
                s.calculateTotal(),
                s.calculatePercentage(),
                s.calculateGrade()
            );
        }
    }

    // Find class topper
    public static void findTopper() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("\n========== CLASS TOPPER ==========");
        System.out.println("Name: " + topper.getName());
        System.out.println("Roll Number: " + topper.getRollNumber());
        System.out.println("Total Marks: " + topper.calculateTotal());

        System.out.printf(
            "Percentage: %.2f%%%n",
            topper.calculatePercentage()
        );

        System.out.println("Grade: " + topper.calculateGrade());
    }

    
    public static void searchStudent() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        int rollNumber = readInteger("Enter roll number to search: ");

        for (Student s : students) {

            if (s.getRollNumber() == rollNumber) {

                System.out.println("\nStudent Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Roll Number: " + s.getRollNumber());
                System.out.println("Total Marks: " + s.calculateTotal());

                System.out.printf(
                    "Percentage: %.2f%%%n",
                    s.calculatePercentage()
                );

                System.out.println("Grade: " + s.calculateGrade());

                return;
            }
        }

        System.out.println("Student not found!");
    }

    
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Find Class Topper");
            System.out.println("4. Search Student by Roll Number");
            System.out.println("5. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    findTopper();
                    break;

                case 4:
                    searchStudent();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
