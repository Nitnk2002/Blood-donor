
package model;

import db.DBConnection;
import dto.UserDTO;
import dto.UserDataDTO;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author Nitra
 */
public class UserAccess {
    
    public boolean donateBlood(String userId,int donateUnits,String donateAddress,String donateDate){
        
        String query ="insert into donor(id,donate_units,donate_address,donate_date,blood_group) values(?,?,?,?,?)";
        UserDataDTO  udataDto = new UserDataDTO();
        UserDTO userdto = udataDto.getUser(userId);
        try{
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
            ps.setString(1, userId);
            ps.setInt(2, donateUnits);
            ps.setString(3, donateAddress);
            ps.setString(4, donateDate);
            ps.setString(5, userdto.getBloodgroup());
            int x = ps.executeUpdate();
            
            if(x>0){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    public boolean applyBlood(String userId,int applyUnits,String applyAddress,String applyDate){
        
        String query ="insert into donor(id,donate_units,donate_address,donate_date) values(?,?,?,?)";
        try{
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
            ps.setString(1, userId);
            ps.setInt(2, applyUnits);
            ps.setString(3, applyAddress);
            ps.setString(4, applyDate);
            int x = ps.executeUpdate();
            if(x>0){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
}
