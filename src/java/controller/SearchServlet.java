
package controller;

import dto.UserDonorDTO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.SearchDonor;

/**
 *
 * @author Nitra
 */
@WebServlet(name = "SearchServlet", urlPatterns = {"/SearchServlet"})
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Home.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String date = request.getParameter("date");
        String bloodGroup = request.getParameter("bloodGroup");
        String place = request.getParameter("place");
        String units = request.getParameter("units");
        String requestedBloodGroup = request.getParameter("bloodGroup");
        String compatibleGroup = "";

        // Simple compatibility logic
        switch(bloodGroup) {
            case "A+":
                compatibleGroup = "'A+', 'A-', 'O+', 'O-'"; break;
            case "A-":
                compatibleGroup = "'A-', 'O-'"; break;
            case "B+":
                compatibleGroup = "'B+', 'B-', 'O+', 'O-'"; break;
            case "B-":
                compatibleGroup = "'B-', 'O-'"; break;
            case "AB+":
                compatibleGroup = "'A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'"; break;
            case "AB-":
                compatibleGroup = "'A-', 'B-', 'AB-', 'O-'"; break;
            case "O+":
                compatibleGroup = "'O+', 'O-'"; break;
            case "O-":
                compatibleGroup = "'O-'"; break;
            default:
                compatibleGroup = requestedBloodGroup; // fallback
        }
        SearchDonor sd = new SearchDonor();
        ArrayList<UserDonorDTO> donorlist = sd.getDonor(compatibleGroup, place, date);
        request.getSession().setAttribute("results", donorlist);
        RequestDispatcher rd = request.getRequestDispatcher("Search.jsp");
        rd.forward(request, response);
        
    }

}
