/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import db.DBConnection;
import dto.UserDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Nitra
 */
public class UpdateDetails {
    public boolean updateUserData(UserDTO user){
        String query="UPDATE user SET first_name=?, last_name=?, username=?, password=?, mobno=?, email=?, blood_group=?, gender=?, dob=?, are_you_donor=? WHERE id=?";
        try{
            System.out.println("updatedetails id : "+user.getId());
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, user.getFirstname());
            ps.setString(2, user.getLastname());
            ps.setString(3, user.getUsername());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getMobno());
            ps.setString(6, user.getEmail());
            ps.setString(7, user.getBloodgroup());
            ps.setString(8, user.getGender());
            ps.setString(9, user.getDob());
            ps.setString(10, user.getAreYouDonor());
            ps.setString(11, user.getId());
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
}
