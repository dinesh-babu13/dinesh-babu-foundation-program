package com.utility;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    static Connection conn;
    public static Connection DbConnect()
    {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        }
        catch (ClassNotFoundException e)
        {
            IO.println(e.getMessage());
        }
        try{
            String url = "jdbc:mysql://localhost:3306/mydb";
            conn = DriverManager.getConnection(url,"root","root");
            
        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
        return conn;

    }
    public static void DbClose()
    {
        try{
            if(!conn.isClosed())
            {
                conn.close();

            }
        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
    }
    void main() {
        DbConnect();
        DbClose();
    }
}
