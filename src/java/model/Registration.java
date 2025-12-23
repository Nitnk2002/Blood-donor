
package model;

import dto.UserDTO;
import db.DBConnection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
/**
 *
 * @author Nitra
 */
public class Registration {
    public boolean registerUser(UserDTO user){
        String query="insert into user(id,first_name,last_name,username,password,mobno,email,blood_group,gender,dob,are_you_donor" +
                ") values(?,?,?,?,?,?,?,?,?,?,?)";
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1,user.getId());
            ps.setString(2, user.getFirstname());
            ps.setString(3, user.getLastname());
            ps.setString(4, user.getUsername());
            ps.setString(5, user.getPassword());
            ps.setString(6, user.getMobno());
            ps.setString(7, user.getEmail());
            ps.setString(8, user.getBloodgroup());
            ps.setString(9, user.getGender());
            ps.setString(10, user.getDob());
            ps.setString(11, user.getAreYouDonor());
            int x = ps.executeUpdate();
            if(x>0) {
                return true;
            }
            else
            {
                return false;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    public boolean deleteUser(String userId){
        String query = "DELETE FROM user WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(query)) {
            ps.setString(1, userId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
