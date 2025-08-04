<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.*, jakarta.servlet.*" %>
<%@ page import="java.util.*" %>
<%@ page import="com.hostel.model.Visitor" %>

<%
    HttpSession currentSession = request.getSession(false);
    if (currentSession == null || currentSession.getAttribute("username") == null) {
        response.sendRedirect("LoginUser.jsp");
        return;
    }

    String username = (String) currentSession.getAttribute("username");
    String userImage = (String) currentSession.getAttribute("userImage");
    if (userImage == null || userImage.trim().isEmpty()) {
        userImage = "user.jpg";
    } else {
        userImage = "uploads/" + userImage;
    }

    String action = (String) request.getAttribute("action");
    List<Visitor> visitors = (List<Visitor>) request.getAttribute("visitorList");
    List<Map<String, String>> studentList = (List<Map<String, String>>) request.getAttribute("studentList");
    String errorMessage = (String) request.getAttribute("errorMessage");
    String successMessage = (String) request.getAttribute("successMessage");

    String selectedRoll = request.getParameter("roll");
    String selectedName = request.getParameter("student");
    if ((selectedRoll != null && !selectedRoll.isEmpty()) && (selectedName == null || selectedName.isEmpty())) {
        for (Map<String, String> s : studentList) {
            if (selectedRoll.equals(s.get("roll"))) {
                selectedName = s.get("name");
                break;
            }
        }
    } else if ((selectedName != null && !selectedName.isEmpty()) && (selectedRoll == null || selectedRoll.isEmpty())) {
        for (Map<String, String> s : studentList) {
            if (selectedName.equals(s.get("name"))) {
                selectedRoll = s.get("roll");
                break;
            }
        }
    }

    List<String> departments = (List<String>) request.getAttribute("departments");
    List<String> years = (List<String>) request.getAttribute("years");
    List<String> hostels = (List<String>) request.getAttribute("hostels");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Visitors</title>
    <link rel="stylesheet" href="css/visitors.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
    <style>
        body {
            font-family: Arial, sans-serif;
            background-image: url("images/bg2.jpg");
            background-size: cover;
            background-repeat: no-repeat;
            background-attachment: fixed;
        }

        .user-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 30px;
            background-color: #333;
            color: white;
            position: relative;
        }

        .home-icon {
            font-size: 24px;
            color: white;
            text-decoration: none;
        }

        .page-title {
            position: absolute;
            left: 50%;
            transform: translateX(-50%);
            font-size: 22px;
            color: white;
            margin: 0;
        }

        .user-box {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        .user-img {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            border: 2px solid #4CAF50;
            object-fit: cover;
        }

        .username {
            font-weight: bold;
        }

        .logout-form {
            margin: 0;
        }

        .logout-icon {
            background: none;
            border: none;
            color: white;
            font-size: 24px;
            cursor: pointer;
        }

        .logout-icon:hover {
            color: #f44336;
        }

        .container {
            padding: 20px;
        }

        /* ✅ NEW NAVBAR SECTION */
        .navbar-filter {
            background-color: white;
            padding: 15px 20px;
            border-radius: 10px;
            box-shadow: 0 0 12px rgba(0,0,0,0.1);
            margin-bottom: 20px;
            max-width: 95%;
            margin-left: auto;
            margin-right: auto;
        }

        .navbar-filter form {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            align-items: center;
            justify-content: center;
        }

        .navbar-filter label {
            font-weight: bold;
        }

        .navbar-filter select, .navbar-filter input[type="text"], .navbar-filter input[type="date"] {
            padding: 7px;
            font-size: 14px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        .icon-button {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 8px 12px;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }

        .icon-button:hover {
            background-color: #45a049;
        }

        .exit-button {
            background-color: #f44336;
        }

        .exit-button:hover {
            background-color: #da190b;
        }

        /* ✅ REST OF ORIGINAL STYLES UNCHANGED BELOW */
        .form-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
            background-color: #fff;
            padding: 20px;
            max-width: 800px;
            margin: auto;
            border-radius: 10px;
            box-shadow: 0 0 12px rgba(0, 0, 0, 0.1);
        }

        .form-heading {
            text-align: center;
            grid-column: span 2;
            font-size: 20px;
        }

        .form-row label {
            font-weight: bold;
            display: block;
            margin-bottom: 5px;
        }

        .form-row input, .form-row select {
            width: 100%;
            padding: 8px;
            font-size: 14px;
        }

        .form-actions {
            grid-column: span 2;
            text-align: center;
        }

        .form-actions button {
            padding: 8px 20px;
            font-size: 15px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 5px;
        }

        .visitor-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: white;
        }

        .visitor-table th, .visitor-table td {
            padding: 10px;
            border: 1px solid #ccc;
            text-align: center;
        }

        .visitor-table th {
            background-color: #f2f2f2;
        }

        .action-icons i {
            cursor: pointer;
            margin: 0 5px;
        }

        .fa-pen {
            color: #4CAF50;
        }

        .fa-clock {
            color: #ff9800;
        }

        .fa-trash {
            color: #f44336;
        }

        .no-data {
            text-align: center;
            color: red;
            padding: 20px;
        }

        .error-msg {
            color: red;
            text-align: center;
            font-weight: bold;
            grid-column: span 2;
        }

        .success-msg {
            color: green;
            text-align: center;
            font-weight: bold;
            grid-column: span 2;
        }
       
        
    </style>
</head>
<body>
<div class="user-bar">
    <a href="dashboard.jsp" class="home-icon"><i class="fas fa-home"></i></a>
    <h2 class="page-title">Visitors</h2>
    <div class="user-box">
        <img src="<%= userImage %>" alt="User" class="user-img">
        <span class="username"><%= username %></span>
        <form action="LogoutServlet" method="post" class="logout-form">
            <button type="submit" class="logout-icon" title="Logout">
                <i class="fas fa-sign-out-alt"></i>
            </button>
        </form>
    </div>
</div>

<!-- ✅ NAVBAR FILTER UI --> 
<% if (!"add".equals(action)) { %>
<form action="ViewVisitorsServlet" method="get" style="display: flex; flex-wrap: wrap; gap: 10px; justify-content: center;">
    <input type="hidden" name="action" value="filter" />
    <div style="display: flex; gap: 10px;">
        <select name="department">
    <option value="">Department</option>
    <% if (departments != null) for(String dept : departments) { 
        String selectedDept = request.getParameter("department");
    %>
        <option value="<%= dept %>" <%= dept.equals(selectedDept) ? "selected" : "" %>><%= dept %></option>
    <% } %>
</select>
        <select name="year">
    <option value="">Year</option>
    <% if (years != null) for(String year : years) { 
        String selectedYear = request.getParameter("year");
    %>
        <option value="<%= year %>" <%= year.equals(selectedYear) ? "selected" : "" %>><%= year %></option>
    <% } %>
</select>
        
    </div>
    <div style="display: flex; gap: 10px;">
        <select name="hostel">
    <option value="">Hostel</option>
    <% if (hostels != null) for(String hostel : hostels) { 
        String selectedHostel = request.getParameter("hostel");
    %>
        <option value="<%= hostel %>" <%= hostel.equals(selectedHostel) ? "selected" : "" %>><%= hostel %></option>
    <% } %>
</select>
        <div style="display: flex; align-items: center; gap: 5px;">
            <label>Visit Date</label>
            <input type="date" name="fromDate" value="<%= request.getParameter("fromDate") != null ? request.getParameter("fromDate") : "" %>">
<input type="date" name="toDate" value="<%= request.getParameter("toDate") != null ? request.getParameter("toDate") : "" %>">
        </div>
    </div>
    <button type="submit" class="icon-button" title="Apply Filters"><i class="fas fa-filter"></i></button>
</form>

    <form action="ViewVisitorsServlet" method="get" style="display: flex; flex-wrap: wrap; gap: 10px; justify-content: center; margin-top: 10px;">
    <input type="hidden" name="action" value="filter" />
    <div style="display: flex; gap: 10px;">
    <input type="text" name="studentName" placeholder="Student Name" value="<%= request.getParameter("studentName") != null ? request.getParameter("studentName") : "" %>">
       <input type="text" name="visitorName" placeholder="Visitor Name" value="<%= request.getParameter("visitorName") != null ? request.getParameter("visitorName") : "" %>">
    </div>
    <div style="display: flex; gap: 10px;">
        <input type="text" name="roomNumber" placeholder="Room Number" value="<%= request.getParameter("roomNumber") != null ? request.getParameter("roomNumber") : "" %>">
        <button type="submit" class="icon-button" title="Search"><i class="fas fa-search"></i></button>
        <a href="ViewVisitorsServlet?action=view" class="icon-button exit-button">Exit</a>
    </div>
</form>
  <% } %>  
<!-- ✅ FILTER & SEARCH BAR END -->


<div class="container">
<% if ("add".equals(action)) { %>
    <form class="form-grid" method="post" action="VisitorRegisterServlet">
        <h3 class="form-heading">Visitor Registration Form</h3>

        <% if (errorMessage != null) { %>
            <div class="error-msg"><%= errorMessage %></div>
        <% } %>
       <% if (successMessage != null) { %>
    <div class="success-msg" id="successMessage"><%= successMessage %></div>
    <script>
        setTimeout(function() {
            const msg = document.getElementById("successMessage");
            if (msg) msg.style.display = "none";
        }, 3000);
    </script>
<% } %>
       

        <div class="form-row">
            <label for="roll">Student Roll Number</label>
            <select id="roll" name="roll" required onchange="this.form.submit()">
                <option value="" disabled <%= (selectedRoll == null || selectedRoll.isEmpty()) ? "selected" : "" %>>Select Roll Number</option>
                <% for (Map<String, String> student : studentList) { %>
                    <option value="<%= student.get("roll") %>" <%= student.get("roll").equals(selectedRoll) ? "selected" : "" %>>
                        <%= student.get("roll") %>
                    </option>
                <% } %>
            </select>
        </div>

        <div class="form-row">
            <label for="student">Student Name</label>
            <select id="student" name="student" required onchange="this.form.submit()">
                <option value="" disabled <%= (selectedName == null || selectedName.isEmpty()) ? "selected" : "" %>>Select Student Name</option>
                <% for (Map<String, String> student : studentList) { %>
                    <option value="<%= student.get("name") %>" <%= student.get("name").equals(selectedName) ? "selected" : "" %>>
                        <%= student.get("name") %>
                    </option>
                <% } %>
            </select>
        </div>

        <div class="form-row">
            <label>Visitor Name</label>
            <input type="text" name="visitorName" required>
        </div>

        <div class="form-row">
            <label>Visitor Contact</label>
            <input type="text" name="visitorContact" required>
        </div>

        <div class="form-row">
            <label>Visit Purpose</label>
            <input type="text" name="visitPurpose" required>
        </div>

        <div class="form-row">
            <label>Visit Date</label>
            <input type="date" name="visitDate" required>
        </div>

        <div class="form-row">
            <label>Entry Time</label>
            <input type="time" name="entryTime" required>
        </div>

        <div class="form-actions">
            <button type="submit">Submit</button>
        </div>
    </form>
<% } else if (visitors != null && !visitors.isEmpty()) { %>
    <table class="visitor-table">
        <thead>
            <tr>
                <th>Student Name</th>
                <th>Visitor Name</th>
                <th>Contact Number</th>
                <th>Visit Purpose</th>
                <th>Visit Date</th>
                <th>Entry Time</th>
                <th>Exit Time</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <% for (Visitor v : visitors) { %>
                <tr>
                    <td><%= v.getStudentName() %></td>
                    <td><%= v.getVisitorName() %></td>
                    <td><%= v.getVisitorContact() %></td>
                    <td><%= v.getVisitPurpose() %></td>
                    <td><%= v.getVisitDate() %></td>
                    <td><%= v.getEntryTime() %></td>
                    <td><%= v.getExitTime() != null ? v.getExitTime() : "--" %></td>
                    <td class="action-icons">
                        <form action="EditVisitorServlet" method="get" style="display:inline;">
                            <input type="hidden" name="visitorId" value="<%= v.getVisitorId() %>" />
                            <button type="submit" style="background:none;border:none;"><i class="fas fa-pen" title="Edit"></i></button>
                        </form>
                        <a href="UpdateExitVisitorServlet?visitorId=<%= v.getVisitorId() %>" title="Update Exit Time">
                          <i class="fa-solid fa-clock-rotate-left"></i>
                        </a>
                        <form action="DeleteConfirmationServlet" method="post" style="display:inline;">
                            <input type="hidden" name="visitorId" value="<%= v.getVisitorId() %>" />
                            <button type="submit" style="background:none;border:none;"><i class="fas fa-trash" title="Delete"></i></button>
                        </form>
                    </td>
                </tr>
            <% } %>
        </tbody>
    </table>
<% }else { %>
<p class="no-data">No visitor records found.</p>
<% } %>
</div>
</body>
</html>


