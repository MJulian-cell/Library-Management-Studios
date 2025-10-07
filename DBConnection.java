package mySQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/librarymanagementsystem?serverTimezone=UTC";
        String user = "root";
        String password = "Seminole@1996";

        try {
            // Load the JDBC driver (for MySQL 8+)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded");

            // Connect to a database
            try (Connection connection = DriverManager.getConnection(url, user, password);
                 Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery("SELECT * FROM books")) {

                System.out.println("Database connected");

                // Iterate through the result and print book details
                while (resultSet.next()) {
                    System.out.println(
                            resultSet.getInt("BookID") + "\t" +
                                    resultSet.getString("Title") + "\t" +
                                    resultSet.getString("Author")
                    );
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
        }
    }
}
