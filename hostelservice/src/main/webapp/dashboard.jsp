<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("username") == null) {
        response.sendRedirect("LoginUser.jsp");
        return;
    }

    String username = (String) session.getAttribute("username");
    String userImage = (String) session.getAttribute("userImage");

    if (userImage == null || userImage.trim().isEmpty()) {
        userImage = "user.jpg";
    } else {
        userImage = "uploads/" + userImage;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>Dashboard</title>
  <link rel="stylesheet" href="css/dashboard.css" />
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
  <style>
    body {
      margin: 0;
      font-family: Arial, sans-serif;
    }

    .top-header {
      background-color: #d5f5d5;
      padding: 20px;
      text-align: center;
      font-size: 24px;
      font-weight: bold;
    }

    .user-bar {
      display: flex;
      justify-content: space-between;
      align-items: center;
      background-color: #333;
      padding: 10px 20px;
      color: white;
    }

    .home-icon {
      color: white;
      font-size: 24px;
      text-decoration: none;
    }

    .user-box {
      display: flex;
      align-items: center;
      gap: 12px;
      position: relative;
    }

    .user-img {
      width: 40px;
      height: 40px;
      border-radius: 50%;
      object-fit: cover;
      border: 2px solid #4CAF50;
    }

    .username {
      font-weight: bold;
      font-size: 16px;
    }

    .logout-form {
      margin: 0;
    }

    .logout-icon {
      background-color: white;
      border: none;
      border-radius: 50%;
      width: 36px;
      height: 36px;
      display: flex;
      justify-content: center;
      align-items: center;
      color: #333;
      font-size: 18px;
      cursor: pointer;
      transition: 0.3s ease;
    }

    .logout-icon:hover {
      background-color: #f44336;
      color: white;
    }

    .main-buttons {
      text-align: center;
      margin-top: 50px;
    }

    .main-buttons form {
      display: block;
      margin: 10px auto;
      width: 200px;
    }

    .main-buttons button {
      width: 100%;
      padding: 12px;
      font-size: 16px;
      background-color: #4CAF50;
      color: white;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      transition: background 0.3s ease;
    }

    .main-buttons button:hover {
      background-color: #388e3c;
    }
  </style>
</head>
<body>
  <!-- Header 1: App Title -->
  <header class="top-header">
    Hostel
  </header>

  <!-- Header 2: User Info Row -->
  <div class="user-bar">
    <div class="left">
      <a href="dashboard.jsp" class="home-icon"><i class="fas fa-home"></i></a>
    </div>
    <div class="right user-box">
      <img src="<%= userImage %>" alt="User Image" class="user-img" />
      <span class="username"><%= username %></span>
      <form action="LogoutServlet" method="post" class="logout-form">
        <button type="submit" class="logout-icon" title="Logout">
          <i class="fas fa-sign-out-alt"></i>
        </button>
      </form>
    </div>
  </div>

  <!-- Main Section with 4 Buttons -->
  <main class="main-buttons">
    <form action="ViewStudentsServlet" method="get">
      <input type="hidden" name="action" value="view" />
      <button type="submit">Students</button>
    </form>

    <form action="ViewStudentsServlet" method="get">
      <input type="hidden" name="action" value="add" />
      <button type="submit">Add Students</button>
    </form>

    <form action="ViewVisitorsServlet" method="get">
      <input type="hidden" name="action" value="view" />
      <button type="submit">Visitors</button>
    </form>

    <form action="ViewVisitorsServlet" method="get">
      <input type="hidden" name="action" value="add" />
      <button type="submit">Add Visitors</button>
    </form>
  </main>
</body>
</html>
