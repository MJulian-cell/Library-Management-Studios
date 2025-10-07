package mySQL;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;


public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3307/librarymanagementsystem?serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "Seminole@1996";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, user, password);
    }
}
