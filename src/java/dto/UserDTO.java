
package dto;

import java.util.UUID;

/**
 *
 * @author Nitra
 */
public class UserDTO {

    private String id;
    private String username;
    private String password;
    private String email;
    private String mobno;
    private String gender;
    private String bloodgroup;
    private String areYouDonor;
    private String firstname;
    private String lastname;
    private String dob;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getMobno() {
        return mobno;
    }
    public void setMobno(String mobno) {
        this.mobno = mobno;
    }
    public String getGender() {
        return gender;
    }
    public void setGender (String gender){
        this.gender = gender;
    }
    public String getBloodgroup() {
        return bloodgroup;
    }
    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }
    public String getAreYouDonor() {
        return areYouDonor;
    }
    public void setAreYouDonor(String areYouDonor) {
        this.areYouDonor = areYouDonor;
    }
    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }


}
