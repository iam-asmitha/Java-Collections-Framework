import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

/**
 * Console-based Student Management System.
 *
 * ArrayList stores the student records.
 * HashMap provides fast lookup by student ID.
 * HashSet keeps a collection of unique department names.
 */
public class StudentManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final HashMap<Integer, Student> studentsById = new HashMap<>();
    private static final HashSet<String> departments = new HashSet<>();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("=================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    viewDepartments();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 0 to 6.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. View unique departments");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        int id = readInt("Student ID: ");

        if (studentsById.containsKey(id)) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        String name = readNonEmptyText("Student name: ");
        String department = readNonEmptyText("Department: ").toUpperCase();
        int year = readIntInRange("Year of study (1-4): ", 1, 4);

        Student student = new Student(id, name, department, year);
        students.add(student);
        studentsById.put(id, student);
        departments.add(department);

        System.out.println("Student added successfully.");
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("Total students: " + students.size());
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int id = readInt("Enter student ID: ");
        Student student = studentsById.get(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter student ID to update: ");
        Student student = studentsById.get(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readNonEmptyText("New name: ");
        String department = readNonEmptyText("New department: ").toUpperCase();
        int year = readIntInRange("New year of study (1-4): ", 1, 4);

        student.setName(name);
        student.setDepartment(department);
        student.setYear(year);
        departments.add(department);

        System.out.println("Student updated successfully.");
        System.out.println(student);
        System.out.println("Note: The department set tracks departments entered; "
                + "it is not recalculated when a student changes department.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter student ID to delete: ");
        Student student = studentsById.remove(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully.");
    }

    private static void viewDepartments() {
        System.out.println("\n--- Unique Departments ---");

        if (departments.isEmpty()) {
            System.out.println("No departments have been added yet.");
            return;
        }

        for (String department : departments) {
            System.out.println(department);
        }
        System.out.println("Total unique departments: " + departments.size());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Enter a number between " + min + " and " + max + ".");
        }
    }

    private static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
