<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  String rollNumber = request.getParameter("roll_number");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Confirm Delete</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: #f4f4f4;
      text-align: center;
      padding-top: 100px;
    }
    .box {
      display: inline-block;
      background: white;
      padding: 30px;
      border-radius: 10px;
      box-shadow: 0px 0px 10px #aaa;
    }
    .buttons {
      margin-top: 20px;
    }
    .buttons form {
      display: inline;
    }
    button {
      padding: 10px 20px;
      margin: 0 10px;
      border: none;
      border-radius: 5px;
      font-weight: bold;
      cursor: pointer;
    }
    .yes {
      background-color: #e74c3c;
      color: white;
    }
    .no {
      background-color: #ccc;
      color: black;
    }
  </style>
</head>
<body>

<div class="box">
  <h2>Are you sure you want to delete?</h2>
  <p>Roll Number: <strong><%= rollNumber %></strong></p>

  <div class="buttons">
    <!-- YES: Go to delete servlet -->
    <form action="DeleteStudentServlet" method="post">
      <input type="hidden" name="roll_number" value="<%= rollNumber %>">
      <button type="submit" class="yes">Yes</button>
    </form>

    <!-- NO: Go back to student list -->
    <form action="ViewStudentsServlet" method="get">
      <input type="hidden" name="action" value="view">
      <button type="submit" class="no">No</button>
    </form>
  </div>
</div>

</body>
</html>
