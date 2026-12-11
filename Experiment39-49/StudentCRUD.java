
import java.sql.*;
import java.util.*;

class Student {
    int id, marks;
    String name;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class StudentCRUD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Chitkara@2029"
            );

            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Studentt (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "marks INT)"
            );

            int choice;

            do {
                System.out.println("\n1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Show Metadata");
                System.out.println("6. Transaction Demo");
                System.out.println("7. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO Studentt VALUES (?, ?, ?)"
                        );

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setInt(3, marks);

                        ps.executeUpdate();
                        System.out.println("Student Inserted!");
                        ps.close();
                        break;

                    case 2:
                        ResultSet rs = st.executeQuery(
                            "SELECT * FROM Studentt"
                        );

                        ArrayList<Student> list = new ArrayList<>();

                        while (rs.next()) {
                            list.add(new Student(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getInt("marks")
                            ));
                        }

                        for (Student s : list) {
                            System.out.println(s);
                        }

                        rs.close();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        PreparedStatement update = con.prepareStatement(
                            "UPDATE Student SET marks=? WHERE id=?"
                        );

                        update.setInt(1, newMarks);
                        update.setInt(2, uid);

                        int updated = update.executeUpdate();
                        System.out.println(updated > 0 ?
                            "Student Updated!" : "Student Not Found!");

                        update.close();
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int did = sc.nextInt();

                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM Student WHERE id=?"
                        );

                        delete.setInt(1, did);

                        int deleted = delete.executeUpdate();
                        System.out.println(deleted > 0 ?
                            "Student Deleted!" : "Student Not Found!");

                        delete.close();
                        break;

                    case 5:
                        ResultSet data = st.executeQuery(
                            "SELECT * FROM Student"
                        );

                        ResultSetMetaData rsm = data.getMetaData();

                        System.out.println("Column Count: " +
                            rsm.getColumnCount());

                        for (int i = 1; i <= rsm.getColumnCount(); i++) {
                            System.out.println(
                                rsm.getColumnName(i) + " - " +
                                rsm.getColumnTypeName(i)
                            );
                        }

                        data.close();

                        DatabaseMetaData dbm = con.getMetaData();

                        System.out.println("Database: " +
                            dbm.getDatabaseProductName());

                        System.out.println("Driver: " +
                            dbm.getDriverName());
                        break;

                    case 6:
                        try {
                            con.setAutoCommit(false);

                            PreparedStatement trans = con.prepareStatement(
                                "INSERT INTO Student VALUES (?, ?, ?)"
                            );

                            trans.setInt(1, 999);
                            trans.setString(2, "Test");
                            trans.setInt(3, 90);

                            trans.executeUpdate();

                            con.commit();
                            System.out.println("Transaction Committed!");

                            trans.close();

                        } catch (SQLException e) {
                            con.rollback();
                            System.out.println("Transaction Rolled Back!");
                            System.out.println(e.getMessage());

                        } finally {
                            con.setAutoCommit(true);
                        }
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
