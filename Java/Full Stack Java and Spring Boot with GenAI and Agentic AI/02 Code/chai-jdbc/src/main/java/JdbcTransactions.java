import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JdbcTransactions {
    static void enrollAfterPayment(Connection connection, long studentId, long courseId, long paymentId) throws SQLException {
        String insertPayment = "INSERT INTO payments (student_id, course_id, status) VALUES (?, ?, ?)";
        String insertEnrollment = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";

        try {
            connection.setAutoCommit(false);

            try (
                    PreparedStatement paymentStatus = connection.prepareStatement(insertPayment);
                    PreparedStatement enrollmentStatus = connection.prepareStatement(insertEnrollment);
                    ) {
                // Operation 1
                paymentStatus.setLong(1, studentId);
                paymentStatus.setLong(2, courseId);
                paymentStatus.setString(3, "SUCCESS");

                paymentStatus.executeUpdate();

                // Operation 2
                enrollmentStatus.setLong(1, studentId);
                enrollmentStatus.setLong(2, courseId);

                enrollmentStatus.executeUpdate();
            }

            connection.commit();
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
            connection.rollback();
        } finally {
            connection.setAutoCommit(true);
        }
    }

    static void main() {
        String DB_URL = "jdbc:postgresql://localhost:5432/chaidatabase";
        String DB_USERNAME = "username";
        String DB_PASSWORD = "password";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Student ID: ");
            long studentId = scanner.nextLong();

            System.out.println("Course ID: ");
            long courseId = scanner.nextLong();

            System.out.println("Payment ID: ");
            long paymentId = scanner.nextLong();

            enrollAfterPayment(connection, studentId, courseId, paymentId);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
