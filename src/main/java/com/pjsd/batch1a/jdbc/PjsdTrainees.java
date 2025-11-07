package com.pjsd.batch1a.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class PjsdTrainees {


    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Connection connection = null;
        Statement statement = null;
//        1. import the java.sql.*;
//        2. Load the driver( Whatever the DB ) : "com.mysql.cj.jdbc.Driver"
            Class.forName("com.mysql.cj.jdbc.Driver");
//        3. Establish the connection. DriverManager.getConnection(url,name,password)
            connection = DriverManager.getConnection("jdbc:mysql://localhost/pjsd_mobile_app_db?" +
                    "user=root&password=JessyJoy@032715");
//        4. get the statement obj by using connection obj
        statement = connection.createStatement();
//        5. execute the query

//        6.fetch the records



    }
}
