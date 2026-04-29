import java.sql.*;

public class AddRecord {
    String url = "jdbc:mysql://localhost:3306/javadb";
    String user = "root";
    String password = "";

    private String studentID;
    private String lastName;
    private String firstName;
    private String middleInitial;

    AddRecord(String studentID, String lastName, String firstName, String middleInitial) {
        this.studentID = studentID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleInitial = middleInitial;
    }

    public void insertStudent() {
        String query = "INSERT INTO student (studentid, lname, fname, mi) VALUES ('" + studentID + "', '" + lastName + "', '" + firstName + "', '" + middleInitial + "')";

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();

            statement.executeUpdate(query);
            System.out.println("Successfully added the student: " + studentID + ", " + lastName + ", " + firstName + " " + middleInitial);

        } catch (SQLException e) {
            System.out.println("Failed to add record.");
            e.printStackTrace();;
        }
    }
}
