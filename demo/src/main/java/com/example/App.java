package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class App {
    public static void main(String[] args) {
        // 1. Database details (URL, Username, Password)
        // 'mydb' is the name of your database schema
        String url = "jdbc:mysql://localhost:3306/demojdbc"; 
        String username = "root";
        String password = ""; // Put your actual MySQL password here

        System.out.println("Connecting to database...");

        // 2. Establish the connection using Try-With-Resources 
        // (It automatically closes the connection when done!)
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            
            if (connection != null) {
                System.out.println("Success! Connected to the MySQL database successfully.");
            }

        } catch (SQLException e) {
            System.out.println("Oops! Something went wrong.");
            e.printStackTrace(); // This prints the error details if it fails
        }
    }
}