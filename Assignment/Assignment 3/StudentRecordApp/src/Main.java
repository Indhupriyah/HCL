import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nSTUDENT RECORD APPLICATION");
            System.out.println("1. Add student");
            System.out.println("2. Display students");
            System.out.println("3. Search by register number");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Register number: ");
                    String regNo = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Department: ");
                    String department = scanner.nextLine();
                    System.out.print("Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();

                    students.add(new Student(regNo, name, department, year));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student student : students) {
                            student.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter register number to search: ");
                    String searchNumber = scanner.nextLine();
                    Student found = StudentSearch.findByRegisterNumber(
                            students, searchNumber);
                    if (found == null) {
                        System.out.println("Student not found.");
                    } else {
                        found.display();
                    }
                    break;

                case 4:
                    System.out.println("Exiting application.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
