package Chenuka.controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class UserController_DB {
     private static String url = "jdbc:mysql://localhost:3306/novafinance";
     private static String user = "root";
     private static String pass = "1111";
     private static Connection con;

    //  private constructor
    private UserController_DB() { }

    // static private instance
    private static UserController_DB instance;

    //  public static method to get instance (Singleton logic)
    public static synchronized UserController_DB getInstance() {
        if (instance == null) {
             instance = new UserController_DB();
        }
         return instance;
    }

    // keep method non-static if preferred
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
             con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Database Not Connect!");
        }
            return con;
    }
}
