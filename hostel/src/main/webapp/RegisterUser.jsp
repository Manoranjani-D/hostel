<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>User Registration</title>
  <link rel="stylesheet" href="css/style.css" />
  <style>
    .error {
      color: red;
      font-size: 14px;
      margin-top: 4px;
      display: block;
    }
    .notification {
      font-size: 15px;
      font-weight: bold;
      margin-bottom: 15px;
    }
    .notification.success {
      color: green;
    }
    .notification.error {
      color: red;
    }
  </style>

  <%-- If registration successful, refresh form after 2 seconds --%>
  <%
    String successMsg = (String) request.getAttribute("successMessage");
    if (successMsg != null) {
  %>
    <script>
      setTimeout(function() {
        window.location.href = "RegisterUser.jsp"; // refresh same form
      }, 2000);
    </script>
  <%
    }
  %>
</head>

<body>
  <div class="container">
    <h2>User Registration</h2>

    <%-- Messages from servlet --%>
    <%
      String errorMsg = (String) request.getAttribute("errorMessage");
      String fullnameVal = (String) request.getAttribute("fullname");
      String emailVal = (String) request.getAttribute("email");
      String genderVal = (String) request.getAttribute("gender");
    %>

    <% if (errorMsg != null) { %>
      <div class="notification error"><%= errorMsg %></div>
    <% } else if (successMsg != null) { %>
      <div class="notification success"><%= successMsg %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/RegisterUserServlet" method="post" enctype="multipart/form-data" onsubmit="return validateForm()">
    
      <label for="fullname">Full Name</label>
      <input type="text" id="fullname" name="fullname" value="<%= fullnameVal != null ? fullnameVal : "" %>" />
      <span id="nameError" class="error"></span>

      <label for="email">Email ID</label>
      <input type="email" id="email" name="email" value="<%= emailVal != null ? emailVal : "" %>" />
      <span id="emailError" class="error"></span>

      <label>Gender</label>
      <div class="gender">
        <label><input type="radio" name="gender" value="Male" <%= "Male".equals(genderVal) ? "checked" : "" %> /> Male</label>
        <label><input type="radio" name="gender" value="Female" <%= "Female".equals(genderVal) ? "checked" : "" %> /> Female</label>
        <label><input type="radio" name="gender" value="Other" <%= "Other".equals(genderVal) ? "checked" : "" %> /> Other</label>
      </div>
      <span id="genderError" class="error"></span>

      <label for="image">Upload Image</label>
      <input type="file" id="image" name="image" accept="image/*" />
      <span id="imageError" class="error"></span>

      <label for="password">Password</label>
      <input type="password" id="password" name="password" />
      <span id="passwordError" class="error"></span>

      <button type="submit">Register</button>
    </form>

    <p class="redirect-text">Already registered? <a href="LoginUser.jsp">Login here</a></p>
  </div>

  <script>
    function validateForm() {
      let isValid = true;

      // Clear previous errors
      document.querySelectorAll(".error").forEach(e => e.innerText = "");

      const fullname = document.getElementById("fullname").value.trim();
      const email = document.getElementById("email").value.trim();
      const gender = document.querySelector('input[name="gender"]:checked');
      const image = document.getElementById("image").value.trim();
      const password = document.getElementById("password").value.trim();

      if (fullname === "") {
        document.getElementById("nameError").innerText = "Full name is required.";
        isValid = false;
      }

      if (email === "") {
        document.getElementById("emailError").innerText = "Email is required.";
        isValid = false;
      }

      if (!gender) {
        document.getElementById("genderError").innerText = "Please select a gender.";
        isValid = false;
      }

      if (image === "") {
        document.getElementById("imageError").innerText = "Please upload an image.";
        isValid = false;
      }

      if (password === "") {
        document.getElementById("passwordError").innerText = "Password is required.";
        isValid = false;
      }

      return isValid;
    }
  </script>
</body>
</html>
