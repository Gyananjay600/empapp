package GyanaProgramming.empapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection con;
    public static Connection craeteDBConnection(){

        try{
            //load Driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //get connection
            String url = "jdbc:mysql://localhost:3306/employeeDB?useSSl=false";
            String username = "root";
            String password = "Gyana@1234qw";
           con = DriverManager.getConnection(url,username,password);
        }catch (Exception ex){
            ex.printStackTrace();
        }

        return con;
    }

}
