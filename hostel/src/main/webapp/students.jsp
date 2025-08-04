<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.hostel.model.Student" %>
<%@ page import="com.hostel.model.DepartmentOption" %>
<%@ page import="com.hostel.model.YearOption" %>
<%@ page import="com.hostel.model.HostelOption" %>
<%@ page import="com.hostel.model.FoodPreference" %>

<%
    if (session == null || session.getAttribute("username") == null) {
        response.sendRedirect("LoginUser.jsp");
        return;
    }

    String username = (String) session.getAttribute("username");
    String userImage = (String) session.getAttribute("userImage");
    if (userImage == null || userImage.trim().isEmpty()) {
        userImage = "images/user.jpg";
    } else {
        userImage = "uploads/" + userImage;
    }

    String action = (String) request.getAttribute("action");
    if (action == null) {
        action = request.getParameter("action");
    }

    String successMsg = (String) request.getAttribute("success");
    String formError = (String) request.getAttribute("error");
    Student formData = (Student) request.getAttribute("formData");

    List<Student> students = (List<Student>) request.getAttribute("students");
    List<DepartmentOption> departments = (List<DepartmentOption>) request.getAttribute("departments");
    List<YearOption> years = (List<YearOption>) request.getAttribute("years");
    List<HostelOption> hostels = (List<HostelOption>) request.getAttribute("hostels");
    List<FoodPreference> foods = (List<FoodPreference>) request.getAttribute("foods");
%>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Students</title>
  <link rel="stylesheet" href="css/students.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
  <style>
    body {
      margin: 0;
      font-family: Arial, sans-serif;
      background: url('images/bg2.jpg') no-repeat center center fixed;
      background-size: cover;
    }

    .header-box {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 15px 30px;
      background-color: #333;
      color: white;
    }

    .home-icon {
      font-size: 24px;
      color: white;
      text-decoration: none;
    }

    .header-title {
      margin: 0;
      font-size: 24px;
      color: white;
    }

    .right-section {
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
      color: white;
    }

    .logout-icon {
      background: none;
      border: none;
      color: white;
      font-size: 22px;
      cursor: pointer;
    }

    .logout-icon:hover {
      color: #f44336;
    }

    .container {
      margin: 20px auto;
      max-width: 95vw;
      overflow-x: visible;
    }

    .student-table-container {
      background: white;
      border-radius: 10px;
      padding: 20px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    .student-table {
      width: 100%;
      border-collapse: collapse;
      table-layout: auto;
      font-size: 9px;
    }

    .student-table th, .student-table td {
      border: 1px solid #ccc;
      padding: 8px;
      text-align: center;
    }

    .action-icons i {
      cursor: pointer;
      margin: 0 5px;
    }

    .fa-pen { color: #4CAF50; }
    .fa-clock { color: #ff9800; }
    .fa-trash { color: #f44336; }

    .success-msg {
      color: green;
      text-align: center;
      font-weight: bold;
    }

    .error-msg {
      color: red;
      text-align: center;
      font-weight: bold;
    }

    .student-form {
      background: #fff;
      padding: 20px;
      border-radius: 8px;
      max-width: 600px;
      margin: 30px auto;
      font-size: 14px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    .student-form h3 {
      text-align: center;
      margin-bottom: 20px;
      font-size: 18px;
    }

    .form-row {
      display: flex;
      justify-content: space-between;
      margin-bottom: 10px;
    }

    .form-row .form-group {
      flex: 0 0 48%;
    }

    .form-group label {
      display: block;
      margin-bottom: 4px;
      font-weight: bold;
    }

    .form-group input,
    .form-group select {
      width: 100%;
      padding: 6px 10px;
      border: 1px solid #ccc;
      border-radius: 4px;
      font-size: 13px;
    }

    .form-actions {
      text-align: center;
      margin-top: 15px;
    }

    .form-actions button {
      padding: 6px 20px;
      font-size: 14px;
      border: none;
      background-color: #4CAF50;
      color: white;
      border-radius: 4px;
      cursor: pointer;
    }

    .form-actions button:hover {
      background-color: #45a049;
    }
    .nav-bar {
  display: flex;
  justify-content: center;
  align-items: center;
  background: #f9f9f9;
  padding: 12px 20px;
  border-bottom: 1px solid #ccc;
  gap: 15px;
  flex-wrap: wrap;
}

.filter-wrapper {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.search-box input {
  padding: 6px 10px;
  border: 1px solid #ccc;
  border-radius: 4px;
  font-size: 14px;
}

.search-box button {
  padding: 6px 12px;
  background-color: #4CAF50;
  border: none;
  color: white;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.filter-dropdown {
  position: relative;
}

.filter-icon {
  padding: 6px 10px;
  border: 1px solid #ccc;
  border-radius: 4px;
  background: #eee;
  cursor: pointer;
}

.filter-menu {
  display: none;
  position: absolute;
  top: 35px;
  right: 0;
  background: white;
  border: 1px solid #ccc;
  border-radius: 6px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.15);
  z-index: 1000;
}

.filter-dropdown:hover .filter-menu {
  display: block;
}

.filter-menu div {
  padding: 10px;
  font-size: 14px;
  border-bottom: 1px solid #eee;
}

.filter-menu div:last-child {
  border-bottom: none;
}

.filter-menu a {
  text-decoration: none;
  color: #333;
}

.filter-menu a:hover {
  background-color: #f2f2f2;
} 

select, input[type="text"] {
    border: 1px solid #ccc;
    border-radius: 4px;
    font-size: 14px;
  }

  .filter-form button i:hover {
    color: #007bff;
  }

  .filter-form a:hover {
    background-color: #c82333;
  }
    
  </style>
</head>
<body>

<!-- Header -->
<div class="header-box">
  <a href="dashboard.jsp" class="home-icon"><i class="fas fa-home"></i></a>
  <h2 class="header-title">Students</h2>
  <div class="right-section">
    <img src="<%= userImage %>" class="user-img" />
    <span class="username"><%= username %></span>
    <form action="LogoutServlet" method="post" style="display:inline;">
      <button type="submit" class="logout-icon" title="Logout">
        <i class="fas fa-sign-out-alt"></i>
      </button>
    </form>
  </div>
</div>

<div class="container">

<% if (successMsg != null || formError != null) { %>
  <div id="message-box" class="<%= successMsg != null ? "success-msg" : "error-msg" %>">
    <%= successMsg != null ? successMsg : formError %>
  </div>
  <script>
    setTimeout(function() {
      const msg = document.getElementById("message-box");
      if (msg) {
        msg.style.display = "none";
      }
    }, 3000); // 3 seconds
  </script>
<% } %>

<% if (!"add".equals(action)) { %>
<nav class="nav-bar" style="margin: 20px auto; display: flex; justify-content: center;">
  <form action="ViewStudentsServlet" method="get" class="filter-form" style="display: flex; flex-direction: column; gap: 10px; align-items: center;">

    <!-- 🔼 First Row: Filters -->
    <div style="display: flex; gap: 10px; flex-wrap: wrap;">
      <!-- Department -->
      <select name="department_id" style="padding: 8px;">
        <option value="">Department</option>
        <% for (DepartmentOption d : departments) { %>
          <option value="<%= d.getDepartmentId() %>" <%= request.getParameter("department_id") != null && request.getParameter("department_id").equals(String.valueOf(d.getDepartmentId())) ? "selected" : "" %>>
            <%= d.getDepartmentName() %>
          </option>
        <% } %>
      </select>

      <!-- Year -->
      <select name="year_id" style="padding: 8px;">
        <option value="">Year</option>
        <% for (YearOption y : years) { %>
          <option value="<%= y.getYearId() %>" <%= request.getParameter("year_id") != null && request.getParameter("year_id").equals(String.valueOf(y.getYearId())) ? "selected" : "" %>>
            <%= y.getYearLabel() %>
          </option>
        <% } %>
      </select>

      <!-- Hostel -->
      <select name="hostel_id" style="padding: 8px;">
        <option value="">Hostel</option>
        <% for (HostelOption h : hostels) { %>
          <option value="<%= h.getHostelId() %>" <%= request.getParameter("hostel_id") != null && request.getParameter("hostel_id").equals(String.valueOf(h.getHostelId())) ? "selected" : "" %>>
            <%= h.getHostelName() %>
          </option>
        <% } %>
      </select>

      <!-- Food -->
      <select name="food_id" style="padding: 8px;">
        <option value="">Food</option>
        <% for (FoodPreference f : foods) { %>
          <option value="<%= f.getFoodId() %>" <%= request.getParameter("food_id") != null && request.getParameter("food_id").equals(String.valueOf(f.getFoodId())) ? "selected" : "" %>>
            <%= f.getFoodType() %>
          </option>
        <% } %>
      </select>

      <!-- Apply Filter Button (Filter Icon) -->
      <button type="submit" title="Apply Filter" style="background: none; border: none; font-size: 20px; cursor: pointer;">
        <i class="fas fa-filter"></i>
      </button>
    </div>

    <!-- 🔽 Second Row: Search and Exit -->
    <div style="display: flex; gap: 10px; flex-wrap: wrap; margin-top: 10px;">
      <!-- Student Name -->
      <input type="text" name="searchTerm" placeholder="Student Name"
             value="<%= request.getParameter("searchTerm") != null ? request.getParameter("searchTerm") : "" %>"
             style="padding: 8px;" />

      <!-- Room Number -->
      <input type="text" name="room_number" placeholder="Room No"
             value="<%= request.getParameter("room_number") != null ? request.getParameter("room_number") : "" %>"
             style="padding: 8px;" />

      <!-- Search Button with Icon -->
      <button type="submit" title="Search" style="background: none; border: none; font-size: 18px; cursor: pointer;">
        <i class="fas fa-search"></i>
      </button>

      <!-- Exit button -->
      <a href="ViewStudentsServlet" style="padding: 8px 16px; background-color: #dc3545; color: white; text-decoration: none; border-radius: 4px; font-weight: bold;">
        Exit
      </a>
    </div>
  </form>
</nav>
<% } %>

<!-- Add Student Form -->
<% if ("add".equals(action)) { %>
  <div class="student-form">
    <h3>Student Registration Form</h3>
    <form action="StudentRegisterServlet" method="post">
      <div class="form-row">
        <div class="form-group">
          <label>Full Name</label>
          <input type="text" name="full_name" required>
        </div>
        <div class="form-group">
          <label>Roll Number</label>
          <input type="text" name="roll_number" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Gender</label>
          <select name="gender" required>
            <option value="">Select Gender</option>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
          </select>
        </div>
        <div class="form-group">
          <label>Department</label>
          <select name="department_id" required>
            <option value="">Select Department</option>
            <% for (DepartmentOption d : departments) { %>
              <option value="<%= d.getDepartmentId() %>"><%= d.getDepartmentName() %></option>
            <% } %>
          </select>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Year</label>
          <select name="year_id" required>
            <option value="">Select Year</option>
            <% for (YearOption y : years) { %>
              <option value="<%= y.getYearId() %>"><%= y.getYearLabel() %></option>
            <% } %>
          </select>
        </div>
        <div class="form-group">
          <label>Contact</label>
          <input type="text" name="contact_number" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Email</label>
          <input type="email" name="email" required>
        </div>
        <div class="form-group">
          <label>Hostel</label>
          <select name="hostel_id" required>
            <option value="">Select Hostel</option>
            <% for (HostelOption h : hostels) { %>
              <option value="<%= h.getHostelId() %>"><%= h.getHostelName() %></option>
            <% } %>
          </select>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Room Number</label>
          <input type="text" name="room_number" required>
        </div>
        <div class="form-group">
          <label>Check-In</label>
          <input type="datetime-local" name="check_in" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Guardian Name</label>
          <input type="text" name="guardian_name" required>
        </div>
        <div class="form-group">
          <label>Guardian Contact</label>
          <input type="text" name="guardian_contact" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group" style="width: 100%;">
          <label>Food Preference</label>
          <select name="food_id" required>
            <option value="">Select Food</option>
            <% for (FoodPreference f : foods) { %>
              <option value="<%= f.getFoodId() %>"><%= f.getFoodType() %></option>
            <% } %>
          </select>
        </div>
      </div>
      <div class="form-actions">
        <button type="submit">Submit</button>
      </div>
    </form>
  </div>
<% } %>

<!-- Student Table -->
<%
    List<Student> studentList = (List<Student>) request.getAttribute("students");
%>

<!-- Student Table -->
<% if (studentList != null && !studentList.isEmpty() && !"add".equals(action)) { %>
  <div class="student-table-container">
    <table class="student-table">
      <thead>
        <tr>
          <th>Roll No</th><th>Full Name</th><th>Gender</th><th>Department</th>
          <th>Year</th><th>Contact</th><th>Email</th><th>Hostel</th>
          <th>Room</th><th>Guardian</th><th>Guardian Contact</th>
          <th>Food</th>
          <th>Check-In</th><th>Check-Out</th><th>Action</th>
        </tr>
      </thead>
      <tbody>
        <% for (Student s : studentList) { %>
          <tr>
            <td><%= s.getRollNumber() %></td>
            <td><%= s.getFullName() %></td>
            <td><%= s.getGender() %></td>
            <td><%= s.getDepartment() %></td>
            <td><%= s.getYear() %></td>
            <td><%= s.getContact() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getHostel() %></td>
            <td><%= s.getRoomNumber() %></td>
            <td><%= s.getGuardianName() %></td>
            <td><%= s.getGuardianContact() %></td>
            <td><%= s.getFood() %></td>
            <td><%= s.getCheckIn() %></td>
            <td><%= s.getCheckOut() != null ? s.getCheckOut() : "--" %></td>
            <td class="action-icons">
              <form action="StudentEditServlet" method="get" style="display:inline;">
                <input type="hidden" name="roll_number" value="<%= s.getRollNumber() %>"/>
                <button type="submit" style="background:none; border:none;">
                  <i class="fas fa-pen" title="Edit"></i>
                </button>
              </form>
              <a href="StudentUpdateTimeServlet?roll_number=<%= s.getRollNumber() %>" title="Update Exit Time">
                <i class="fas fa-clock"></i>
              </a>
              <form action="DeleteStudentServlet" method="post" style="display:inline;" onsubmit="return confirm('Are you sure you want to delete this student?');">
                <input type="hidden" name="roll_number" value="<%= s.getRollNumber() %>"/>
                <button type="submit" style="background:none; border:none;">
                  <i class="fas fa-trash" title="Delete"></i>
                </button>
              </form>
            </td>
          </tr>
        <% } %>
      </tbody>
    </table>
  </div>
<% } else if (!"add".equals(action)) { %>
  <p style="text-align:center; color:red; padding:20px;">No student records found.</p>
<% } %>

</body>
</html>
