<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Error Occurred</title>
  <style>
    body {
      background-color: #f8d7da;
      font-family: Arial, sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
    }

    .error-box {
      background-color: #f1b0b7;
      color: #721c24;
      padding: 40px;
      border-radius: 10px;
      width: 90%;
      max-width: 600px;
      text-align: center;
      box-shadow: 0 0 15px rgba(0,0,0,0.2);
    }

    .error-box h2 {
      margin-bottom: 15px;
      font-size: 24px;
    }

    .error-box p {
      font-size: 18px;
      margin-bottom: 25px;
    }

    .back-btn {
      padding: 10px 25px;
      background-color: #dc3545;
      color: white;
      border: none;
      border-radius: 6px;
      font-size: 16px;
      cursor: pointer;
      text-decoration: none;
    }

    .back-btn:hover {
      background-color: #c82333;
    }
  </style>
</head>
<body>

  <div class="error-box">
    <h2>⚠️ Something went wrong</h2>
    <p><strong>Error Message:</strong><br>
    <%= request.getAttribute("errorMessage") != null ? request.getAttribute("errorMessage") : "Unknown error" %></p>

    <a href="dashboard.jsp" class="back-btn">Back to Dashboard</a>
  </div>

</body>
</html>
