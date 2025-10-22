package com.pjsd.batch1a.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class H2JdbcExample {
    public static void main(String[] args) {
        Connection connection = null;
        Statement statement = null;

        try {
            // 1. Load the H2 Driver
//            Class.forName("org.h2.Driver");
            Class.forName("org.h2.Driver");
//            Class.forName("com.mysql.cj.jdbc.Driver");
//

            // 2. Create a connection (Here we are using in-memory database)
            connection = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");

            // 3. Create a statement
            statement = connection.createStatement();

            // 4. Create a table
            String createTable = "CREATE TABLE students (id INT PRIMARY KEY, name VARCHAR(50), marks INT)";
            statement.execute(createTable);

            // 5. Insert data
            statement.executeUpdate("INSERT INTO students VALUES (1, 'John', 85)");
            statement.executeUpdate("INSERT INTO students VALUES (2, 'Emma', 90)");
            statement.executeUpdate("INSERT INTO students VALUES (3, 'Raj', 78)");

            // 6. Fetch and display data
            ResultSet rs = statement.executeQuery("SELECT * FROM students");

            System.out.println("ID | Name | Marks");
            System.out.println("------------------");

//            while (rs.next()) { //3 records
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                int marks = rs.getInt("marks");
//
//                System.out.println(id + " | " + name + " | " + marks);
//            }

            statement.executeUpdate("INSERT INTO students VALUES (11, 'Pjsd', 85)");
            statement.executeUpdate("INSERT INTO students VALUES (22, 'Java', 90)");
            statement.executeUpdate("INSERT INTO students VALUES (33, 'Python', 78)");
            rs = statement.executeQuery("SELECT * FROM students");
            //Students table how many
            while (rs.next()) { // 3 or 6 or 9
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");

                System.out.println(id + " | " + name + " | " + marks);
            }
            // 7. Close ResultSet
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                // 8. Close resourcesṄ
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
