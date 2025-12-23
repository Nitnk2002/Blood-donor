
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
/**
 *
 * @author Nitra
 */
public class DBConnection {
    static String url = "jdbc:mysql://localhost:3306/bloodbank";
    static String username = "root";
    static String password = "Nitnk62656@";
    static Connection con;
    static Statement st;
    static{
        try {
            Class.forName ("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection (url, username, password);
            st = con.createStatement ();
            System.out.println("connection established!");
        }catch(ClassNotFoundException e){
            System.out.println (e.getMessage ());
        }catch(SQLException e){
            System.out.println (e.getMessage ());
        }
    }
    public static Connection getConnection(){
        return con;
    }
    public static Statement getStatement(){
        return st;
    }
}
