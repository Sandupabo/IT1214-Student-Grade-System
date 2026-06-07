import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== STUDENT GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add a Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search for a Student by ID");
            System.out.println("4. Calculate and Display Average Marks");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayAllStudents(); break;
                case 3: searchStudentById(); break;
                case 4: calculateAverageMarks(); break;
                case 5: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid selection!");
            }
        } while (choice != 5);
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Marks: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Enter a number.");
            scanner.next();
        }
        double marks = scanner.nextDouble();
        scanner.nextLine();

        studentList.add(new Student(id, name, marks));
        System.out.println("Added successfully!");
    }

    private static void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : studentList) {
            s.displayStudentDetails();
        }
    }

    // Temporary placeholder methods to make the code compile safely
    private static void searchStudentById() { 
        System.out.println("Search feature coming in the next commit..."); 
    }
    private static void calculateAverageMarks() { 
        System.out.println("Average calculation coming in the next commit..."); 
    }
}