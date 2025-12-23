
package controller;

import dto.UserDTO;
import dto.UserDataDTO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Registration;
import model.UpdateDetails;

/**
 *
 * @author Nitra
 */
@WebServlet(name = "UpdateServlet", urlPatterns = {"/UpdateServlet"})
public class UpdateServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Home.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userId = (String) request.getSession().getAttribute("userid");
        String action = request.getParameter("action");
        if(action.equals("update")){
            String username = request.getParameter("username");
            
            System.out.println("id : "+userId);
            UserDataDTO userdatadto = new UserDataDTO();
            UserDTO userdto = userdatadto.getUser(userId);

            String password = userdto.getPassword();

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

            user.setId(userId);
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

            UpdateDetails update = new UpdateDetails();
            boolean isUpdated = update.updateUserData(user);
            PrintWriter out = response.getWriter();

            if (isUpdated) {
                out.println("<script type=\"text/javascript\">");
                out.println("alert('Updated Successful!');");
                out.println("window.location.href='Home.jsp';");
                out.println("</script>");
            } else {
                out.println("<script type=\"text/javascript\">");
                out.println("alert('Update Failed !!');");
                out.println("window.location.href='Home.jsp';");
                out.println("</script>");
            }
        }else if ("delete".equals(action)) {

            Registration reg = new Registration();
            boolean deleted = reg.deleteUser(userId);

            if (deleted) {
                request.setAttribute("message", "Account deleted successfully!");
                request.getSession().invalidate();
                response.sendRedirect("index.html");
            } else {
                request.setAttribute("message", "Delete failed!");
                response.sendRedirect("home.jsp");
            }
        }

    }


}
