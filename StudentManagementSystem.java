
import java.util.ArrayList;
import java.util.Scanner;

// Student class stores the details of each student
class Student {

    // Instance variables to store student information
    int id;
    String name;
    int age;
    double[] marks;

    // Constructor initializes student details
    Student(int id, String name, int age, double[] marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Method to calculate total marks
    double calculateTotal() {
        double total = 0;

        // Loop through all subject marks
        for (double mark : marks) {
            total = total + mark;
        }

        return total;
    }

    // Method to calculate average marks
    double calculateAverage() {
        return calculateTotal() / marks.length;
    }

    // Method to check whether the student passed or failed
    String checkResult() {

        // Check marks of every subject
        for (double mark : marks) {

            // Student fails if any subject mark is below 35
            if (mark < 35) {
                return "FAIL";
            }
        }

        return "PASS";
    }

    // Method to display individual student details
    void displayDetails() {

        System.out.println("\n------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Student Age  : " + age);

        // Display marks of all subjects using a loop
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1)
                    + " Marks: " + marks[i]);
        }

        // Calling methods to display calculated results
        System.out.printf("Total Marks  : %.2f / %d%n",
                calculateTotal(), marks.length * 100);

        System.out.printf("Average Marks: %.2f%n",
                calculateAverage());

        System.out.println("Result       : " + checkResult());
        System.out.println("------------------------------");
    }
}


// Main class of the Student Management System
public class StudentManagementSystem {

    // Scanner object is used to receive user input
    static Scanner sc = new Scanner(System.in);

    // ArrayList stores multiple Student objects dynamically
    static ArrayList<Student> students = new ArrayList<>();

    // Constants define the number of subjects
    static final int SUBJECTS = 5;


    // Method to accept and validate integer input
    static int readInteger(String message, int min, int max) {

        while (true) {

            try {
                System.out.print(message);

                // Integer is a Wrapper Class.
                // parseInt() converts String into int.
                int value = Integer.parseInt(
                        sc.nextLine().trim());

                // Check whether input is within valid range
                if (value < min || value > max) {
                    System.out.println(
                            "Enter a value between "
                            + min + " and " + max);
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                // Handles invalid input such as letters
                System.out.println(
                        "Invalid input! Enter a valid integer.");
            }
        }
    }


    // Method to accept and validate subject marks
    static double readMarks(String message) {

        while (true) {

            try {
                System.out.print(message);

                // Double is a Wrapper Class.
                // parseDouble() converts String into double.
                double marks = Double.parseDouble(
                        sc.nextLine().trim());

                // Marks must be between 0 and 100
                // Also reject NaN and infinite values
                if (!Double.isFinite(marks)
                        || marks < 0 || marks > 100) {

                    System.out.println(
                            "Marks must be between 0 and 100.");
                    continue;
                }

                return marks;

            } catch (NumberFormatException e) {

                // Handles incorrect numeric input
                System.out.println(
                        "Invalid marks! Enter a valid number.");
            }
        }
    }


    // Method to find a student using ID
    static Student findStudent(int id) {

        // Loop through all registered students
        for (Student student : students) {

            if (student.id == id) {
                return student;
            }
        }

        // Return null if student is not found
        return null;
    }


    // Method to add a new student
    static void addStudent() {

        System.out.println("\n===== ADD STUDENT =====");

        int id = readInteger(
                "Enter Student ID: ", 1, Integer.MAX_VALUE);

        // Check whether the student ID already exists
        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        String name;

        // Loop until the user enters a non-empty name
        while (true) {

            System.out.print("Enter Student Name: ");
            name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                break;
            }

            System.out.println("Name cannot be empty!");
        }

        // Accept age within the allowed range
        int age = readInteger(
                "Enter Student Age: ", 1, 120);

        // Array to store marks of five subjects
        double[] marks = new double[SUBJECTS];

        // Loop to accept marks of each subject
        for (int i = 0; i < SUBJECTS; i++) {

            marks[i] = readMarks(
                    "Enter Subject " + (i + 1) + " Marks: ");
        }

        // Create a new Student object
        Student student = new Student(id, name, age, marks);

        // Add student object to ArrayList
        students.add(student);

        System.out.println("Student added successfully!");
    }


    // Method to display all student details
    static void displayStudents() {

        System.out.println("\n===== ALL STUDENTS =====");

        // Check whether the ArrayList is empty
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        // Enhanced for loop to display multiple students
        for (Student student : students) {
            student.displayDetails();
        }

        System.out.println(
                "Total Students: " + students.size());
    }


    // Method to search for a student
    static void searchStudent() {

        System.out.println("\n===== SEARCH STUDENT =====");

        int id = readInteger(
                "Enter Student ID: ", 1, Integer.MAX_VALUE);

        // Calling findStudent() method
        Student student = findStudent(id);

        // Conditional statement checks search result
        if (student != null) {
            student.displayDetails();
        } else {
            System.out.println("Student not found!");
        }
    }


    // Method to display only student results
    static void displayResults() {

        System.out.println("\n===== STUDENT RESULTS =====");

        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        // Display total, average and result of every student
        for (Student student : students) {

            System.out.println("\nID      : " + student.id);
            System.out.println("Name    : " + student.name);

            System.out.printf("Total   : %.2f%n",
                    student.calculateTotal());

            System.out.printf("Average : %.2f%n",
                    student.calculateAverage());

            System.out.println(
                    "Result  : " + student.checkResult());
        }
    }


    // Main method: execution starts from here
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Display Student Results");
            System.out.println("5. Exit");
            System.out.println("================================");

            choice = readInteger(
                    "Enter your choice: ", 1, 5);

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    displayResults();
                    break;

                case 5:
                    System.out.println(
                            "Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        // Close Scanner after completing the program
        sc.close();
    }
}
