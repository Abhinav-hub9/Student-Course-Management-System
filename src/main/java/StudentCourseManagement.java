import java.util.ArrayList;
import java.util.Scanner;

/**
 * Simple Student Course Management System
 * Demonstrates Java classes, objects, collections, loops and user input.
 */
public class StudentCourseManagement {
    static class Student {
        private final int id;
        private final String name;
        private final String course;
        private final double fee;

        Student(int id, String name, String course, double fee) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.fee = fee;
        }

        void display() {
            System.out.printf("ID: %d | Name: %s | Course: %s | Fee: %.2f%n",
                    id, name, course, fee);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int nextId = 1;

        while (true) {
            System.out.println("\n=== Student Course Management ===");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine().trim();
                    System.out.print("Enter course fee: ");
                    try {
                        double fee = Double.parseDouble(scanner.nextLine().trim());
                        if (name.isEmpty() || course.isEmpty() || fee < 0) {
                            System.out.println("Please enter valid details.");
                            break;
                        }
                        students.add(new Student(nextId++, name, course, fee));
                        System.out.println("Student added successfully.");
                    } catch (NumberFormatException e) {
                        System.out.println("Fee must be a valid number.");
                    }
                    break;

                case "2":
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student student : students) {
                            student.display();
                        }
                    }
                    break;

                case "3":
                    System.out.print("Enter student ID: ");
                    try {
                        int searchId = Integer.parseInt(scanner.nextLine().trim());
                        Student found = null;
                        for (Student student : students) {
                            if (student.id == searchId) {
                                found = student;
                                break;
                            }
                        }
                        if (found == null) {
                            System.out.println("Student not found.");
                        } else {
                            found.display();
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("ID must be a whole number.");
                    }
                    break;

                case "4":
                    System.out.println("Thank you for using the system.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please select 1 to 4.");
            }
        }
    }
}
