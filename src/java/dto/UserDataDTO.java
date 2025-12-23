
package dto;

import db.DBConnection;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author Nitra
 */
public class UserDataDTO {
    
    public UserDTO getUser(String userId){
    
        String query="select * from user where id='"+userId+"'";
        UserDTO userdto = new UserDTO();
        try{
        Statement st = DBConnection.getStatement();
        ResultSet rs = st.executeQuery(query);

        if(rs.next()){
            userdto.setId(rs.getString("id"));
            userdto.setFirstname(rs.getString("first_name"));
            userdto.setLastname(rs.getString("last_name"));
            userdto.setUsername(rs.getString("username"));
            userdto.setPassword(rs.getString("password"));
            userdto.setMobno(rs.getString("mobno"));
            userdto.setEmail(rs.getString("email"));
            userdto.setBloodgroup(rs.getString("blood_group"));
            userdto.setGender(rs.getString("gender"));
            userdto.setDob(rs.getString("dob"));
            userdto.setAreYouDonor(rs.getString("are_you_donor"));
        }
        System.out.println(userdto.getId());
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return userdto;
    }
    
}
