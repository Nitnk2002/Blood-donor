
package controller;

import dto.UserDTO;
import model.Registration;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Nitra
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/RegisterServlet"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String mobno = request.getParameter("mobno");
        String gender = request.getParameter("gender");
        String bloodgroup = request.getParameter("bloodgroup");
        String areYouDonor = request.getParameter("donor");
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String dob = request.getParameter("dob");
        //System.out.println (username + " " + password + " " + email + " " + mobno + " ");
       // System.out.println (firstname + " " + lastname+" "+areYouDonor+" "+gender+" "+bloodgroup);
        
        UserDTO user = new UserDTO();
        
        UUID uuid = UUID.randomUUID();
        
        user.setId(uuid.toString());
        user.setUsername(username.toLowerCase());
        user.setPassword(password);
        user.setEmail(email);
        user.setMobno(mobno);
        user.setGender(gender);
        user.setBloodgroup(bloodgroup);
        user.setAreYouDonor(areYouDonor);
        user.setFirstname(firstname);
        user.setLastname(lastname);
        user.setDob(dob);
        
        Registration register = new Registration();
        boolean isRegistered = register.registerUser(user);
        PrintWriter out = response.getWriter();
        
        if (isRegistered) {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Registration Successful!');");
            out.println("window.location.href='login.html';");
            out.println("</script>");
        } else {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Registration Failed !!');");
            out.println("window.location.href='register.html';");
            out.println("</script>");
        }


    }


}
