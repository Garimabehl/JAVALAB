
import java.sql.*;

public class JDBCExample {
    public static void main(String[] args) {

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Chitkara@2029"
            );

            System.out.println("Database Connected!");

            // Create Statement
            Statement st = con.createStatement();

            // Create Students table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Students (" +
                "StudentID INT PRIMARY KEY, " +
                "StudentName VARCHAR(50), " +
                "Department VARCHAR(20), " +
                "Semester INT, " +
                "Marks INT, " +
                "City VARCHAR(30))"
            );

            System.out.println("Table Created!");

            // Insert records (ignore duplicate IDs)
            st.executeUpdate(
                "INSERT IGNORE INTO Students VALUES " +
                "(101, 'Garima', 'CSE', 3, 90, 'Mohali')"
            );

            st.executeUpdate(
                "INSERT IGNORE INTO Students VALUES " +
                "(102, 'Aman', 'CSE', 3, 85, 'Chandigarh')"
            );

            System.out.println("Records Inserted!");

            // Select records
            ResultSet rs = st.executeQuery(
                "SELECT * FROM Students"
            );

            System.out.println("Student Records:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("StudentID") + " " +
                    rs.getString("StudentName") + " " +
                    rs.getString("Department") + " " +
                    rs.getInt("Semester") + " " +
                    rs.getInt("Marks") + " " +
                    rs.getString("City")
                );
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
