import java.util.List;
import java.util.Scanner;

/**
 * Student Management System
 * -------------------------
 * A console-based application to add, view, search, update, and delete
 * student records. Data is persisted to students.csv so it survives
 * between runs.
 *
 * Run with: java Main
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDatabase db = new StudentDatabase("students.csv");

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addStudent();
                case "2" -> viewAllStudents();
                case "3" -> searchStudent();
                case "4" -> updateStudent();
                case "5" -> deleteStudent();
                case "6" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose 1-6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student (by name)");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent() {
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter department: ");
            String department = scanner.nextLine().trim();

            System.out.print("Enter GPA (0.0 - 10.0): ");
            double gpa = Double.parseDouble(scanner.nextLine().trim());

            int id = db.getNextId();
            db.addStudent(new Student(id, name, age, department, gpa));
            System.out.println("Student added successfully with ID: " + id);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Age must be a whole number and GPA must be a decimal number.");
        }
    }

    private static void viewAllStudents() {
        List<Student> all = db.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printTableHeader();
        for (Student s : all) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter name (or part of name) to search: ");
        String query = scanner.nextLine().trim();
        List<Student> results = db.findByName(query);

        if (results.isEmpty()) {
            System.out.println("No matching students found.");
            return;
        }
        printTableHeader();
        for (Student s : results) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter ID of student to update: ");
        int id = readInt();
        if (id == -1) return;

        Student student = db.findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        System.out.println("Leave a field blank to keep its current value.");

        System.out.print("Name [" + student.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) student.setName(name);

        System.out.print("Age [" + student.getAge() + "]: ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                student.setAge(Integer.parseInt(ageInput));
            } catch (NumberFormatException e) {
                System.out.println("Invalid age, keeping previous value.");
            }
        }

        System.out.print("Department [" + student.getDepartment() + "]: ");
        String dept = scanner.nextLine().trim();
        if (!dept.isEmpty()) student.setDepartment(dept);

        System.out.print("GPA [" + student.getGpa() + "]: ");
        String gpaInput = scanner.nextLine().trim();
        if (!gpaInput.isEmpty()) {
            try {
                student.setGpa(Double.parseDouble(gpaInput));
            } catch (NumberFormatException e) {
                System.out.println("Invalid GPA, keeping previous value.");
            }
        }

        // Re-save by removing and re-adding (keeps StudentDatabase's save logic centralized)
        db.deleteStudent(id);
        db.addStudent(student);
        System.out.println("Student record updated.");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID of student to delete: ");
        int id = readInt();
        if (id == -1) return;

        boolean removed = db.deleteStudent(id);
        if (removed) {
            System.out.println("Student with ID " + id + " deleted.");
        } else {
            System.out.println("No student found with ID " + id);
        }
    }

    private static void printTableHeader() {
        System.out.printf("%-6s %-20s %-5s %-15s %-5s%n", "ID", "NAME", "AGE", "DEPARTMENT", "GPA");
        System.out.println("---------------------------------------------------------");
    }

    /** Reads an integer from input, returns -1 on invalid input (and prints a message). */
    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
            return -1;
        }
    }
}