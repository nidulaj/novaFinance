package dewduni.con_controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class con_DB_controller {
    private static String url = "jdbc:mysql://localhost:3306/novafinance";
    private static String user = "root";
    private static String pass = "1111";
    private static Connection con;

    //  private constructor
    private con_DB_controller() { }

    // static private instance
    private static con_DB_controller instance;

    //  public static method to get instance (Singleton logic)
    public static synchronized con_DB_controller getInstance() {
        if (instance == null) {
            instance = new con_DB_controller();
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
