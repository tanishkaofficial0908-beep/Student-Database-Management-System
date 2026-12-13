
import java.util.Scanner;

public class StudentDatabaseApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       STUDENT DATABASE MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. View All Students");
            System.out.println("2. View Student Status");
            System.out.println("3. View Tuition Balance");
            System.out.println("4. Pay Tuition");
            System.out.println("5. Enroll in Additional Courses");
            System.out.println("6. Add New Student");
            System.out.println("7. Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            // Validate menu input
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    // View all students
                    Student.viewAllStudents();
                    break;

                case 2:
                    // View individual student status
                    System.out.print("Enter Student ID: ");
                    String statusId = sc.next();

                    Student.viewStudentStatus(statusId);
                    break;

                case 3:
                    // View tuition balance
                    System.out.print("Enter Student ID: ");
                    String balanceId = sc.next();

                    Student.viewTuitionBalance(balanceId);
                    break;

                case 4:
                    // Pay tuition
                    System.out.print("Enter Student ID: ");
                    String paymentId = sc.next();

                    System.out.print("Enter payment amount: $");

                    if (sc.hasNextInt()) {
                        int amount = sc.nextInt();
                        Student.payTuition(paymentId, amount);
                    } else {
                        System.out.println("Invalid payment amount!");
                        sc.next();
                    }
                    break;

                case 5:
                    // Enroll in additional courses
                    System.out.print("Enter Student ID: ");
                    String enrollId = sc.next();

                    System.out.println("\nAvailable Courses:");
                    System.out.println("1. History 101");
                    System.out.println("2. Mathematics 101");
                    System.out.println("3. English 101");
                    System.out.println("4. Chemistry 101");
                    System.out.println("5. Computer Science 101");

                    System.out.print("Select course number: ");

                    if (sc.hasNextInt()) {
                        int courseChoice = sc.nextInt();
                        Student.enrollCourse(enrollId, courseChoice);
                    } else {
                        System.out.println("Invalid course selection!");
                        sc.next();
                    }
                    break;

                case 6:
                    // Add a new student
                    sc.nextLine(); // Clear input buffer

                    System.out.print("Enter First Name: ");
                    String firstName = sc.nextLine().trim();

                    System.out.print("Enter Last Name: ");
                    String lastName = sc.nextLine().trim();

                    System.out.print("Enter Grade Year: ");

                    if (sc.hasNextInt()) {
                        int gradeYear = sc.nextInt();

                        if (firstName.isEmpty() || lastName.isEmpty()
                                || gradeYear <= 0) {
                            System.out.println("Invalid student details!");
                        } else {
                            Student.addStudent(firstName, lastName, gradeYear);
                        }

                    } else {
                        System.out.println("Invalid grade year!");
                        sc.next();
                    }
                    break;

                case 7:
                    // Exit application
                    System.out.println(
                            "Thank you for using Student Database Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}

