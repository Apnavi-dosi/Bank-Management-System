package Bank_Management_System;

// import java.beans.Statement;
// import java.sql.Connection;
// import java.sql.DriverManager;
import java.sql.*;

public class Conn {
    Connection connection;
    Statement statement;

    public Conn() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem", "root", "aashij@123");
            statement = (Statement) connection.createStatement();

        } catch (Exception e) {
           e.printStackTrace();
        }
    }
}
