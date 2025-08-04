<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>User Login</title>
  <link rel="stylesheet" href="css/style.css" />
  <style>
    .error {
      color: red;
      font-size: 14px;
      display: block;
      margin-top: 4px;
    }
    .login-container {
      width: 350px;
      margin: auto;
      padding: 30px;
      border-radius: 10px;
      background: #fff;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
      margin-top: 80px;
    }
    .login-container h2 {
      text-align: center;
      margin-bottom: 20px;
    }
    label {
      display: block;
      margin-bottom: 6px;
      font-weight: bold;
    }
    input {
      width: 100%;
      padding: 8px;
      margin-bottom: 10px;
    }
    button {
      width: 100%;
      padding: 10px;
      background: #0055aa;
      color: white;
      border: none;
      font-weight: bold;
    }
  </style>
</head>
<body>
  <div class="login-container">
    <h2>User Login</h2>

    <form action="LoginServlet" method="post">
      <%
        String emailError = (String) request.getAttribute("emailError");
        String passwordError = (String) request.getAttribute("passwordError");
        String emailValue = (String) request.getAttribute("emailValue");
      %>

      <label for="email">Email</label>
      <input type="email" id="email" name="email" value="<%= emailValue != null ? emailValue : "" %>" required />
      <% if (emailError != null) { %>
        <span class="error"><%= emailError %></span>
      <% } %>

      <label for="password">Password</label>
      <input type="password" id="password" name="password" required />
      <% if (passwordError != null) { %>
        <span class="error"><%= passwordError %></span>
      <% } %>

      <button type="submit">Login</button>
    </form>

    <p style="margin-top: 15px; text-align: center;">Don't have an account? <a href="RegisterUser.jsp">Register here</a></p>
  </div>
</body>
</html>
