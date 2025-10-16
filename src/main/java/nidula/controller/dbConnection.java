package nidula.controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbConnection {

	private static String url = "jdbc:mysql://localhost:3306/novafinance";
	private static String user = "root";
	private static String pass = "1111";
	private static Connection con;
	
//  private constructor
    private dbConnection() { }

    // static private instance
    private static dbConnection instance;

    //  public static method to get instance (Singleton logic)
    public static synchronized dbConnection getInstance() {
        if (instance == null) {
            instance = new dbConnection();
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
