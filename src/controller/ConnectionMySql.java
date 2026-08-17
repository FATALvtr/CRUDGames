package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionMySql {
        public Connection getConnection(){
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/lojagame","root","");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
    
