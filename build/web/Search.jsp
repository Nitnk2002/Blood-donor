<%-- 
    Document   : Search
    Created on : 20-Sept-2025, 6:46:48 pm
    Author     : Nitra
--%>

<%@page import="dto.UserDTO"%>
<%@page import="dto.UserDataDTO"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@page import="dto.UserDonorDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Search Blood Requests</title>
  <link rel="stylesheet" href="styles.css">
  <link rel="stylesheet" href="search.css">

  <style>
    /* Horizontal search bar */
    .search-bar {
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 20px;
      flex-wrap: wrap;
      background: #fff;
      padding: 20px;
      border-radius: 8px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
      margin: 20px auto;
      max-width: 1000px;
    }

    .search-bar label {
      font-weight: bold;
      margin-right: 5px;
      color: #333;
    }

    .search-bar input,
    .search-bar select {
      padding: 8px 10px;
      border: 1px solid #ccc;
      border-radius: 6px;
      min-width: 150px;
    }

    .search-bar .btn {
      margin-top: 0; /* align with inputs */
    }
  </style>
</head>
<body>
<!-- Header -->
<header id="header" class="heading-container">
  <a href="index.html" class="header-link">
    <img class="logo" src="img/logo-blood.png" alt="Blood Bank Logo">
    <h1>Blood Bank</h1>
  </a>
  <form action="LogoutServlet" method="POST" style="margin-left:auto;">
    <button type="submit" class="btn">Logout</button>
  </form>
</header>

<!-- Divider line just below navbar -->
<hr class="nav-divider">


  <!-- Hero Section -->
  <section class="hero">
    <h2>🔍 Find Blood Requests & Donors</h2>
    <p>Search by date, location, blood group, or required units of blood.</p>
  </section>

  <!-- Search Section -->
  <section class="search-section">
    <form class="search-bar" action="SearchServlet" method="POST">

      <div>
        <label for="date">📅 Date:</label>
        <input type="date" id="date" name="date">
      </div>

      <div>
        <label for="place">📍 Location:</label>
        <input type="text" id="place" name="place" placeholder="Enter city/place">
      </div>

      <div>
        <label for="bloodGroup">🩸 Blood Group:</label>
        <select id="bloodGroup" name="bloodGroup">
          <option value="">-- Select --</option>
          <option value="A+">A+</option>
          <option value="A-">A-</option>
          <option value="B+">B+</option>
          <option value="B-">B-</option>
          <option value="O+">O+</option>
          <option value="O-">O-</option>
          <option value="AB+">AB+</option>
          <option value="AB-">AB-</option>
        </select>
      </div>

      <div>
        <label for="units">💉 Units:</label>
        <input type="number" id="units" name="units" placeholder="How many units?" min="1">
      </div>

      <button type="submit" class="btn">Search</button>
    </form>
  </section>


  <!-- Results Section -->
  <section class="results" id="results">
    <h2>Search Results</h2>

    <!-- Example Result Card -->
      <%
        // Get the session
        HttpSession hs = request.getSession();
        
        // Retrieve the list from session (or request)
        ArrayList<UserDonorDTO> donorList = (ArrayList<UserDonorDTO>) hs.getAttribute("results");
        String showId = request.getParameter("showId");
        // Check if list is not null
        if (donorList != null) {
            Iterator<UserDonorDTO> it = donorList.iterator();
            while (it.hasNext()) {
                UserDonorDTO donor = it.next();
                // Access donor fields
                String userId = donor.getId();
                UserDataDTO  udataDto = new UserDataDTO();
                UserDTO userdto = udataDto.getUser(userId);
                %>
                <div class="result-card">
                    <h3><%=userdto.getFirstname().toUpperCase()%> <%=userdto.getLastname().toUpperCase()%></h3>
                    <p><strong>Blood Group:</strong> <%=donor.getBloodGroup()%></p>
                    <p><strong>Location:</strong> <%=donor.getAddress().toUpperCase()%></p>
                    <p><strong>Date Available:</strong> <%=donor.getDate()%></p>
                    <p><strong>Units:</strong> <%=donor.getUnits()%></p>
                    <form action="Search.jsp" method="get">
                    <input type="hidden" name="showId" value="<%= donor.getId() %>">
                    <button type="submit" class="btn">📞 Show Mobile</button>
                    </form>

                    <% if (showId != null && showId.equals(String.valueOf(donor.getId()))) { %>
                    <p style="color:red; font-weight:bold;">
                        Mobile: <%= userdto.getMobno() %>
                    </p>
                    <% } %>
                </div>
      <%
                // ... other fields
            }
        } else {
            System.out.println("No donors found.");
        }

  %>

  </section>

  <!-- Footer -->
  <footer>
    <p>&copy; 2025 Blood Bank Project | Made with ❤️</p>
  </footer>

</body>
</html>
