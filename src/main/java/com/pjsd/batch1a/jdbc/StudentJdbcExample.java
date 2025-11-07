package com.pjsd.batch1a.jdbc;

import java.sql.*;


public class StudentJdbcExample {

    Connection conn = null;
    PreparedStatement statement = null;

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {

        Class.forName("com.mysql.cj.jdbc.Driver");
        StudentJdbcExample mySqlJdbcExample = new StudentJdbcExample();
        mySqlJdbcExample.extracted();
    }

    private void extracted() {
        try {
            conn =
                    DriverManager.getConnection("jdbc:mysql://localhost/pjsd_mobile_app_db?" +
                            "user=root&password=JessyJoy@032715");

//            Statement
//            PreparedStatement
//            CallableStatement


            String query = "Select * from students WHERE marks > ?";
            statement = conn.prepareStatement(query);
            statement.setInt(1,400);
           statement.executeQuery();
//
//            String createTable = "CREATE TABLE students (ID INT PRIMARY KEY, name VARCHAR(50), marks INT)";
//            statement.execute(createTable);


//            statement.executeUpdate("INSERT INTO students VALUES (1, 'Venky', 360)");
//            statement.executeUpdate("INSERT INTO students VALUES (2, 'Jio', 520)");
//            statement.executeUpdate("INSERT INTO students VALUES (3, 'Jenny', 430)");

            // 6. Fetch and display data
            ResultSet rs = statement.executeQuery();

            System.out.println("EmpID | Name | Salary");
            System.out.println("------------------");
            while (rs.next()) {
                int empID = rs.getInt("ID");
                String name = rs.getString("name");
                int salary = rs.getInt("marks");

                System.out.println(empID + " | " + name + " | " + salary);
            }
            statement.close();
        conn.close();
        } catch (SQLException ex) {
            // handle any errors
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
    }
}
