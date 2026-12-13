
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

public class Student {

    private static final int COURSE_FEE = 600;

    private static final String[] COURSES = {
        "History 101",
        "Mathematics 101",
        "English 101",
        "Chemistry 101",
        "Computer Science 101"
    };

    // 1. View all students
    public static void viewAllStudents() {

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== ALL STUDENTS ==========");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getString("student_id"));
                System.out.println("Name: " + rs.getString("first_name")
                        + " " + rs.getString("last_name"));
                System.out.println("Grade Year: " + rs.getInt("grade_year"));
                System.out.println("Tuition Balance: " + rs.getInt("tuition_balance"));

                System.out.println("----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving student records.");
            e.printStackTrace();
        }
    }


    // 2. View individual student status
    
public static void viewStudentStatus(String studentId) {

    String query = "SELECT * FROM students WHERE student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, studentId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n========== STUDENT STATUS ==========");
                System.out.println("Student ID: " + rs.getString("student_id"));
                System.out.println("Name: " + rs.getString("first_name")
                        + " " + rs.getString("last_name"));
                System.out.println("Grade Year: " + rs.getInt("grade_year"));

                System.out.println("\nEnrolled Courses:");

                String courseQuery =
                        "SELECT course_name FROM enrollments WHERE student_id = ?";

                try (PreparedStatement coursePs =
                        con.prepareStatement(courseQuery)) {

                    coursePs.setString(1, studentId);

                    try (ResultSet courseRs = coursePs.executeQuery()) {

                        boolean hasCourses = false;

                        while (courseRs.next()) {
                            System.out.println("- " + courseRs.getString("course_name"));
                            hasCourses = true;
                        }

                        if (!hasCourses) {
                            System.out.println("No courses enrolled yet.");
                        }
                    }
                }

                System.out.println("\nTuition Balance: $"
                        + rs.getInt("tuition_balance"));

            } else {
                System.out.println("Student not found!");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving student status.");
        e.printStackTrace();
    }
}



    // 3. Pay tuition
    public static void payTuition(String studentId, int amount) {

        String checkQuery =
                "SELECT tuition_balance FROM students WHERE student_id = ?";

        String updateQuery =
                "UPDATE students SET tuition_balance = tuition_balance - ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkQuery)) {

            checkPs.setString(1, studentId);

            try (ResultSet rs = checkPs.executeQuery()) {

                if (rs.next()) {

                    int balance = rs.getInt("tuition_balance");

                    if (amount <= 0) {
                        System.out.println("Payment amount must be greater than zero.");
                    }
                    else if (amount > balance) {
                        System.out.println("Payment exceeds the outstanding balance.");
                    }
                    else {

                        try (PreparedStatement updatePs =
                                con.prepareStatement(updateQuery)) {

                            updatePs.setInt(1, amount);
                            updatePs.setString(2, studentId);
                            updatePs.executeUpdate();

                            System.out.println("Payment successful!");
                            System.out.println("Amount Paid: " + amount);
                            System.out.println("Remaining Balance: "
                                    + (balance - amount));
                        }
                    }

                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Payment failed!");
            e.printStackTrace();
        }
    }


    // 4. Enroll in an additional course
    public static void enrollCourse(String studentId, int courseChoice) {

        if (courseChoice < 1 || courseChoice > COURSES.length) {
            System.out.println("Invalid course selection!");
            return;
        }

        String courseName = COURSES[courseChoice - 1];

        String studentQuery =
                "SELECT student_id FROM students WHERE student_id = ?";

        String duplicateQuery =
                "SELECT id FROM enrollments WHERE student_id = ? AND course_name = ?";

        String insertQuery =
                "INSERT INTO enrollments (student_id, course_name) VALUES (?, ?)";

        String updateQuery =
                "UPDATE students SET tuition_balance = tuition_balance + ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            try {
                con.setAutoCommit(false);

                // Check whether student exists
                try (PreparedStatement ps =
                        con.prepareStatement(studentQuery)) {

                    ps.setString(1, studentId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            System.out.println("Student not found!");
                            con.rollback();
                            return;
                        }
                    }
                }

                // Check for duplicate enrollment
                try (PreparedStatement ps =
                        con.prepareStatement(duplicateQuery)) {

                    ps.setString(1, studentId);
                    ps.setString(2, courseName);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            System.out.println("Student is already enrolled in this course!");
                            con.rollback();
                            return;
                        }
                    }
                }

                // Insert enrollment
                try (PreparedStatement ps =
                        con.prepareStatement(insertQuery)) {

                    ps.setString(1, studentId);
                    ps.setString(2, courseName);
                    ps.executeUpdate();
                }

                // Add course fee to tuition balance
                try (PreparedStatement ps =
                        con.prepareStatement(updateQuery)) {

                    ps.setInt(1, COURSE_FEE);
                    ps.setString(2, studentId);
                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("\nEnrollment successful!");
                System.out.println("Student ID: " + studentId);
                System.out.println("Course: " + courseName);
                System.out.println("Additional Tuition Fee: $" + COURSE_FEE);

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Enrollment failed!");
                e.printStackTrace();

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error!");
            e.printStackTrace();
        }
    }

//5. View Tution Balance
public static void viewTuitionBalance(String studentId) {

    String query = "SELECT tuition_balance FROM students WHERE student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, studentId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\nTuition Balance: $"
                        + rs.getInt("tuition_balance"));
            } else {
                System.out.println("Student not found!");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving tuition balance.");
        e.printStackTrace();
    }
}

//6. Add a new student with a unique 5-digit ID
public static void addStudent(String firstName, String lastName, int gradeYear) {

    Random random = new Random();
    String studentId;
    boolean exists;

    String checkQuery =
            "SELECT student_id FROM students WHERE student_id = ?";

    String insertQuery =
            "INSERT INTO students (first_name, last_name, grade_year, student_id, tuition_balance) "
            + "VALUES (?, ?, ?, ?, 0)";

    try (Connection con = DBConnection.getConnection()) {

        // Generate a unique 5-digit ID
        do {
            studentId = String.valueOf(10000 + random.nextInt(90000));

            try (PreparedStatement checkPs =
                    con.prepareStatement(checkQuery)) {

                checkPs.setString(1, studentId);

                try (ResultSet rs = checkPs.executeQuery()) {
                    exists = rs.next();
                }
            }

        } while (exists);

        // Insert the new student
        try (PreparedStatement ps =
                con.prepareStatement(insertQuery)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setInt(3, gradeYear);
            ps.setString(4, studentId);

            ps.executeUpdate();

            System.out.println("\nStudent added successfully!");
            System.out.println("Student Name: " + firstName + " " + lastName);
            System.out.println("Student ID: " + studentId);
            System.out.println("Initial Tuition Balance: $0");
        }

    } catch (SQLException e) {
        System.out.println("Error adding student.");
        e.printStackTrace();
    }
}
}



