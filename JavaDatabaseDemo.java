import java.sql.*;
import java.util.Scanner;

public class JavaDatabaseDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/javadb";
        String user = "root";
        String password = "";
        String query = "SELECT studentid, lname, fname, mi FROM student";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("Existing Students in the database:");

            while (resultSet.next()) {
                String studentid = resultSet.getString("studentid");
                String lname = resultSet.getString("lname");
                String fname = resultSet.getString("fname");
                String mi = resultSet.getString("mi");
                System.out.println("Student ID: " + studentid + ", Last Name: " + lname + ", First Name: " + fname  + ", MI: " + mi);
            }

            resultSet.close();
            statement.close();
            connection.close();

            System.out.println("\nAdd a new student to the database.");
            System.out.print("Enter Student ID: ");
            String studentID = input.nextLine().trim();
            System.out.print("Enter Last Name: ");
            String lastName = input.nextLine().trim();
            System.out.print("Enter First Name: ");
            String firstName = input.nextLine().trim();
            System.out.print("Enter Middle Initital: ");
            String middleInitial = input.nextLine().trim();

            AddRecord record = new AddRecord(studentID, lastName, firstName, middleInitial);
            record.insertStudent();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }

        input.close();
    }
}

// PS javac -cp ".;lib\mysql-connector-j-9.7.0.jar" JavaDatabaseDemo.java
// PS java -cp ".;lib\mysql-connector-j-9.7.0.jar" JavaDatabaseDemo
