
package controller;

import model.LoginAuthentication;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Nitra
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getSession().invalidate();
        response.sendRedirect("login.html");
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        HttpSession hs = request.getSession(true);
        
        LoginAuthentication la = new LoginAuthentication();
        boolean isLogin = la.authenticateUser(username.toLowerCase(), password);
        hs.setAttribute("userid",la.getId());
        System.out.println("loginservlet : "+la.getId());
        if(isLogin){
            request.setAttribute("message", "Logged In successfully!");
            response.sendRedirect("Home.jsp");
        }else{
            response.sendRedirect("login.html");
            request.setAttribute("message", "Login Failed!");
        }
    }

}
