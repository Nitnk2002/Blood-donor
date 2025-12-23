
package model;

import db.DBConnection;
import dto.UserDonorDTO;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author Nitra
 */
public class SearchDonor {
    public ArrayList<UserDonorDTO> getDonor(String compatibleGroup,String location,String date){
        ArrayList<UserDonorDTO> donor = new ArrayList<>();
        String query = "SELECT * FROM donor WHERE blood_group IN (" + compatibleGroup + ")"
             + " AND donate_address=? AND donate_date>=?";
        
        try{
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
            ps.setString(1, location);
            ps.setString(2, date);
            System.out.println(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                UserDonorDTO uddto = new UserDonorDTO();
                uddto.setId(rs.getString(1));
                uddto.setUnits(rs.getInt(2));
                uddto.setDate(rs.getString(3));
                uddto.setAddress(rs.getString(4));
                uddto.setBloodGroup(rs.getString(5));
                donor.add(uddto);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return donor;
    }
}
