
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.UserAccess;

/**
 *
 * @author Nitra
 */
@WebServlet(name = "UserServlet", urlPatterns = {"/UserServlet"})
public class UserServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Home.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        String action = request.getParameter("action");
        String userId = (String) request.getSession().getAttribute("userid");
        if(action.equals("donate")){
            String donateUnits = request.getParameter("donate-units");
            String donateAddress = request.getParameter("donate-address");
            String donateDate = request.getParameter("donate-date");
            UserAccess ua = new UserAccess();
            boolean isdonorUpdated = ua.donateBlood(userId,Integer.parseInt(donateUnits),donateAddress,donateDate);
            if (isdonorUpdated) {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Donate Info Updated!');");
            out.println("window.location.href='Home.jsp';");
            out.println("</script>");
            } else {
                out.println("<script type=\"text/javascript\">");
                out.println("alert('Donate Info failed !!');");
                out.println("window.location.href='Home.jsp';");
                out.println("</script>");
            }
        }else if(action.equals("apply")){
            String applyUnits = request.getParameter("apply-units");
            String applyAddress = request.getParameter("apply-address");
            String applyDate = request.getParameter("apply-date");
            UserAccess ua = new UserAccess();
            boolean isApplyUpdated = ua.applyBlood(userId,Integer.parseInt(applyUnits),applyAddress,applyDate);
            if (isApplyUpdated) {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Donate Info Updated!');");
            out.println("window.location.href='Home.jsp';");
            out.println("</script>");
        } else {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Donate Info failed !!');");
            out.println("window.location.href='Home.jsp';");
            out.println("</script>");
        }
        }
    }

}
