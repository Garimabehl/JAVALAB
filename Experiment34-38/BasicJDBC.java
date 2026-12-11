
import java.sql.*;

public class BasicJDBC {
    public static void main(String[] args) {

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Chitkara@2029"
            );

            System.out.println("Connection Successful!");

            // Create Statement
            Statement st = con.createStatement();

            // Create table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Studentss (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "marks INT)"
            );

            System.out.println("Table Created!");

            // Insert records
            st.executeUpdate(
                "INSERT INTO Studentss VALUES (201, 'Garima', 90)"
            );

            st.executeUpdate(
                "INSERT INTO Studentss VALUES (202, 'Angel', 85)"
            );

            System.out.println("Data Inserted Successfully!");

            // Retrieve records
            ResultSet rs = st.executeQuery("SELECT * FROM Studentss");

            System.out.println("\nStudent Details:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("marks")
                );
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

            System.out.println("\nConnection Closed!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
