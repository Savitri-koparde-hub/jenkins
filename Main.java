import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add student\n2. View students\n3. Search student\n4. Delete student\n5. Exit");
                System.out.print("Enter choice: ");
                try {
                    int choice = Integer.parseInt(scanner.nextLine().trim());
                    if (choice == 5) {
                        System.out.println("Goodbye!");
                        return;
                    }
                    if (choice == 2) {
                        if (students.isEmpty()) System.out.println("No students found.");
                        else students.forEach(System.out::println);
                        continue;
                    }
                    if (choice != 1 && choice != 3 && choice != 4) {
                        System.out.println("Invalid choice.");
                        continue;
                    }
                    System.out.print("Enter student ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    if (id <= 0) {
                        System.out.println("ID must be positive.");
                        continue;
                    }
                    Student found = null;
                    for (Student student : students) {
                        if (student.getId() == id) { found = student; break; }
                    }
                    if (choice == 1) {
                        if (found != null) { System.out.println("ID already exists."); continue; }
                        System.out.print("Enter name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter course: ");
                        String course = scanner.nextLine().trim();
                        if (name.isEmpty() || course.isEmpty()) { System.out.println("Name and course are required."); continue; }
                        students.add(new Student(id, name, course));
                        System.out.println("Student added successfully.");
                    } else if (found == null) {
                        System.out.println("Student not found.");
                    } else if (choice == 3) {
                        System.out.println(found);
                    } else {
                        students.remove(found);
                        System.out.println("Student deleted successfully.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        }
    }
}
