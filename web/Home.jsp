<%-- 
    Document   : Home
    Created on : 17-Sept-2025, 7:53:58 pm
    Author     : Nitra
--%>

<%@page import="dto.UserDTO"%>
<%@page import="dto.UserDataDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Blood Bank - Dashboard</title>
  <link rel="stylesheet" href="styles.css">
  <link rel="stylesheet" href="home.css">
</head>
<body>
    <% String msg = (String) request.getAttribute("message"); 
        if (msg != null) { %>
         <div style="padding:10px; margin-bottom:15px; background:#d4edda; color:#155724; border:1px solid #c3e6cb; border-radius:5px;">
             <%= msg %>
        </div>
    <% } %>
    <%
        HttpSession hs = request.getSession();
        String userId = (String) hs.getAttribute("userid");
        if(userId==null){
            response.sendRedirect("login.html");
        }
        UserDataDTO  udataDto = new UserDataDTO();
        UserDTO userdto = udataDto.getUser(userId);
    %>
  <!-- Header -->
  <header id="header" class="heading-container">
    <a href="index.html" class="header-link">
      <img class="logo" src="img/logo-blood.png" alt="Blood Bank Logo">
    </a>
      <h1>Welcome, <%=userdto.getFirstname()%> <%=userdto.getLastname()%> </h1>

      <form action="LogoutServlet" method="POST" style="margin-left:auto;">
             <button type="submit" class="btn">Logout</button>
        </form>
  </header>
    <div style="text-align: center; margin: 20px 0;">
      <a href="Search.jsp" class="btn">🔍 Search Blood</a>
    </div>
  <!-- Dashboard -->
  <main class="dashboard">
<!-- Search Redirect Button -->
    

    <!-- Left: User Profile -->
    <section class="user-details">
      <h2>User Profile</h2>
      <form action="UpdateServlet" method="POST" class="profile-form">
        <label>First Name:</label>
        <input type="text" name="firstname" value="<%=userdto.getFirstname()%>">

        <label>Last Name:</label>
        <input type="text" name="lastname" value="<%=userdto.getLastname()%>">
        <label>User Name:</label>
        <input type="text" name="username" value="<%=userdto.getUsername()%>">

        <label>Date of Birth:</label>
        <input type="date" name="dob" value="<%=userdto.getDob()%>">

        <label>Email:</label>
        <input type="email" name="email" value="<%=userdto.getEmail()%>">

        <label>Mobile:</label>
        <input type="number" name="mobno" value="<%=userdto.getMobno()%>">

        <label>Blood Group:</label>
        <input type="text" name="bloodgroup" value="<%=userdto.getBloodgroup()%>">

        <label>Gender:</label>
        <input type="text" name="gender" value="<%=userdto.getGender()%>">
        <tr>
        <td>
            <label for="donor">Donor Status:</label>
        </td>
        <td>
            <select id="donor" name="donor" required>
                <option value=""><%=userdto.getAreYouDonor()%></option>
                <option value="yes">Yes</option>
                <option value="no">No</option>
            </select>
        </td>
        </tr>
        <div class="profile-actions">
          <button type="submit" name="action" value="update" class="btn">Update</button>
            <button type="submit" name="action" value="delete" class="btn delete-btn">Delete Account</button>
        </div>
      </form>
    </section>
</div>

    <!-- Right: Blood Requests -->
<section class="form-section">
  <h2>Blood Requests</h2>

  <!-- Apply for Blood -->
  <form action="UserServlet" method="POST" class="blood-form">
    <h3>Apply for Blood</h3>

    <label for="apply-units">Required (in Units):</label>
    <input type="number" id="apply-units" name="apply-units" placeholder="Enter number of units" required>

    <label for="apply-address">Address:</label>
    <input type="text" id="apply-address" name="apply-address" placeholder="Enter your address" required>

    <label for="apply-date">When Required:</label>
    <input type="date" id="apply-date" name="apply-date" required>

    <button type="submit" name="action" value="apply" class="btn">Apply</button>
  </form>

  <!-- Donate Blood -->
  <form action="UserServlet" method="POST" class="blood-form">
    <h3>Donate Blood</h3>

    <label for="donate-units">Units to Donate:</label>
    <input type="number" id="donate-units" name="donate-units" placeholder="Enter number of units" required>

    <label for="donate-address">Address:</label>
    <input type="text" id="donate-address" name="donate-address" placeholder="Enter donation address" required>

    <label for="donate-date">When Available:</label>
    <input type="date" id="donate-date" name="donate-date" required>

    <button type="submit" name="action" value="donate" class="btn">Donate</button>
  </form>
</section>

  </main>

  <!-- Footer -->
  <footer>
    <p>&copy; 2025 Blood Bank Project | Made with ❤️</p>
  </footer>

</body>
</html>


