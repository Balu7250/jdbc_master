package com.pjsd.batch1a.jdbc;


import java.sql.*;

public class MySqlJdbcExample {

    Connection conn = null;
    Statement statement = null;

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {

        Class.forName("com.mysql.cj.jdbc.Driver");
        MySqlJdbcExample mySqlJdbcExample = new MySqlJdbcExample();
        mySqlJdbcExample.extracted();
    }

    private void extracted() {
        try {
            conn =
                    DriverManager.getConnection("jdbc:mysql://localhost/pjsd_mobile_app_db?" +
                            "user=root&password=JessyJoy@032715");

            // 3. Create a statement
            statement = conn.createStatement();

            String createTable = "CREATE TABLE employees (empID INT PRIMARY KEY, name VARCHAR(50), salary INT)";
            statement.execute(createTable);


//            statement.executeUpdate("INSERT INTO employees VALUES (1, 'Suresh', 36000)");
//            statement.executeUpdate("INSERT INTO employees VALUES (2, 'Sundhar', 25000)");
            statement.executeUpdate("INSERT INTO employees VALUES (10, 'MahendraXuv', 430000)");

            // 6. Fetch and display data
            ResultSet rs = statement.executeQuery("SELECT * FROM employees");

            System.out.println("EmpID | Name | Salary");
            System.out.println("------------------");
            while (rs.next()) {
                int empID = rs.getInt("empID");
                String name = rs.getString("name");
                int salary = rs.getInt("salary");

                System.out.println(empID + " | " + name + " | " + salary);
            }

        } catch (SQLException ex) {
            // handle any errors
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
    }
}
