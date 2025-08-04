<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page pageEncoding="UTF-8"%>
<%@ page import="com.hostel.model.Student" %>
<%
    Student student = (Student) request.getAttribute("student");
    String successMsg = (String) request.getAttribute("success");
    String errorMsg = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Update Check-In/Out</title>
  <link rel="stylesheet" href="css/students.css">
  <style>
    body {
      background: url('images/bg2.jpg') no-repeat center center fixed;
      background-size: cover;
      font-family: Arial, sans-serif;
    }
    .form-container {
      max-width: 900px;
      background-color: #fff;
      padding: 30px;
      border-radius: 10px;
      margin: 30px auto;
      box-shadow: 0 0 15px rgba(0, 0, 0, 0.2);
    }
    .form-container h3 {
      text-align: center;
      margin-bottom: 20px;
    }
    .form-row {
      display: flex;
      gap: 20px;
      margin-bottom: 15px;
    }
    .form-group {
      flex: 1;
    }
    .form-group label {
      display: block;
      font-weight: bold;
      margin-bottom: 5px;
    }
    .form-group input {
      width: 100%;
      padding: 8px;
      border: 1px solid #ccc;
      border-radius: 4px;
    }
    .form-actions {
      text-align: center;
      margin-top: 20px;
    }
    .form-actions button {
      padding: 10px 25px;
      border: none;
      border-radius: 4px;
      background-color: #4CAF50;
      color: white;
      cursor: pointer;
    }
    .form-actions a button {
      background-color: #ccc;
      color: black;
      margin-left: 10px;
    }
    .success-msg, .error-msg {
      width: 900px;
      margin: 10px auto;
      padding: 10px;
      border-radius: 4px;
      text-align: center;
    }
    .success-msg {
      background-color: #d4edda;
      color: #155724;
      border: 1px solid #c3e6cb;
    }
    .error-msg {
      background-color: #f8d7da;
      color: #721c24;
      border: 1px solid #f5c6cb;
    }
  </style>

  <%-- Auto redirect after 3 seconds if update is successful --%>
  <% if (successMsg != null) { %>
    <script>
      setTimeout(() => {
        window.location.href = "ViewStudentsServlet?action=view";
      }, 3000);
    </script>
  <% } %>
</head>
<body>

<% if (successMsg != null || errorMsg != null) { %>
  <div id="message-box" class="<%= successMsg != null ? "success-msg" : "error-msg" %>">
    <%= successMsg != null ? successMsg : errorMsg %>
  </div>
  <script>
    setTimeout(() => {
      const msgBox = document.getElementById("message-box");
      if (msgBox) msgBox.style.display = "none";
    }, 3000);
  </script>
<% } %>

<div class="form-container">
  <h3>Update Check-In & Check-Out</h3>
  <form action="StudentUpdateServlet" method="post">
    <input type="hidden" name="roll_number" value="<%= student.getRollNumber() %>">

    <div class="form-row">
      <div class="form-group">
        <label>Full Name</label>
        <input type="text" value="<%= student.getFullName() %>" readonly>
      </div>
      <div class="form-group">
        <label>Gender</label>
        <input type="text" value="<%= student.getGender() %>" readonly>
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Department</label>
        <input type="text" value="<%= student.getDepartment() %>" readonly>
      </div>
      <div class="form-group">
        <label>Year</label>
        <input type="text" value="<%= student.getYear() %>" readonly>
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Contact</label>
        <input type="text" value="<%= student.getContact() %>" readonly>
      </div>
      <div class="form-group">
        <label>Email</label>
        <input type="text" value="<%= student.getEmail() %>" readonly>
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Hostel</label>
        <input type="text" value="<%= student.getHostel() %>" readonly>
      </div>
      <div class="form-group">
        <label>Room Number</label>
        <input type="text" value="<%= student.getRoomNumber() %>" readonly>
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Check-In</label>
        <input type="datetime-local" name="check_in"
               value="<%= student.getCheckIn().toLocalDateTime().toString().replace(' ', 'T') %>" required>
      </div>
      <div class="form-group">
        <label>Check-Out</label>
        <input type="datetime-local" name="check_out"
               value="<%= student.getCheckOut() != null ? student.getCheckOut().toLocalDateTime().toString().replace(' ', 'T') : "" %>">
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Guardian Name</label>
        <input type="text" value="<%= student.getGuardianName() %>" readonly>
      </div>
      <div class="form-group">
        <label>Guardian Contact</label>
        <input type="text" value="<%= student.getGuardianContact() %>" readonly>
      </div>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>Food Preference</label>
        <input type="text" value="<%= student.getFood() %>" readonly>
      </div>
      <div class="form-group"><!-- empty to balance row --></div>
    </div>

    <div class="form-actions">
      <button type="submit">Update</button>
      <a href="ViewStudentsServlet?action=view"><button type="button">Exit</button></a>
    </div>
  </form>
</div>

</body>
</html>
