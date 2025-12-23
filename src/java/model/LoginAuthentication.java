
package model;

import db.DBConnection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 *
 * @author Nitra
 */
public class LoginAuthentication {

    private String id;
    public boolean authenticateUser(String username,String password){
        String query = "select password,id from user where username='"+username+"'";
        //System.out.print("method "+username);
        try{
            Statement st = DBConnection.getStatement();
            ResultSet rs = st.executeQuery(query);

            if(rs.next()){
                String dbPassword = rs.getString("password");
                id = rs.getString("id");
                if(password.equals(dbPassword)){
                    return true;
                }else{
                    return false;
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    
    public String getId(){
        return id;
    }
}
