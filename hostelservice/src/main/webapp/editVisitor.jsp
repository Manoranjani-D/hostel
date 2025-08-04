<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.hostel.model.Visitor" %>
<%
    Visitor visitor = (Visitor) request.getAttribute("visitor");
    Boolean success = (Boolean) request.getAttribute("updateSuccess");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Visitor</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
    <style>
        body {
            font-family: Arial, sans-serif;
            background-image: url("images/bg2.jpg");
            background-size: cover;
            background-attachment: fixed;
            margin: 0;
        }
        .form-container {
            max-width: 600px;
            margin: 50px auto;
            background: #fff;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            color: #333;
        }
        label {
            font-weight: bold;
            display: block;
            margin-top: 15px;
        }
        input {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        .btn-row {
            display: flex;
            justify-content: space-between;
            gap: 10px;
            margin-top: 20px;
        }
        .exit-btn {
            background-color: #888;
            color: white;
            border: none;
            padding: 10px;
            width: 100%;
            cursor: pointer;
        }
        .success-msg {
            color: green;
            text-align: center;
            font-weight: bold;
            margin-bottom: 15px;
        }
        button[type="submit"] {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 10px;
            width: 100%;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Edit Visitor</h2>

        <% if (success != null && success) { %>
            <div class="success-msg">Visitor updated successfully!</div>
            <meta http-equiv="refresh" content="3;URL=ViewVisitorsServlet?action=view">
        <% } %>

        <form action="UpdateVisitorServlet" method="post">
            <input type="hidden" name="visitorId" value="<%= visitor.getVisitorId() %>" />
            <input type="hidden" name="roll" value="<%= visitor.getStudentRollNumber() %>" />
            <input type="hidden" name="studentName" value="<%= visitor.getStudentName() %>" />

            <label>Student Name</label>
            <input type="text" value="<%= visitor.getStudentName() %>" readonly />

            <label>Visitor Name</label>
            <input type="text" name="visitorName" value="<%= visitor.getVisitorName() %>" required />

            <label>Visitor Contact</label>
            <input type="text" name="visitorContact" value="<%= visitor.getVisitorContact() %>" required />

            <label>Visit Purpose</label>
            <input type="text" name="visitPurpose" value="<%= visitor.getVisitPurpose() %>" required />

            <label>Visit Date</label>
            <input type="date" name="visitDate" value="<%= visitor.getVisitDate() %>" required />

            <label>Entry Time</label>
            <input type="time" name="entryTime" value="<%= visitor.getEntryTime().toString().substring(0,5) %>" required />

            <div class="btn-row">
                <button type="submit">Update</button>
                <form action="ViewVisitorsServlet" method="get" style="margin: 0; width: 100%;">
                    <input type="hidden" name="action" value="view" />
                    <button type="submit" class="exit-btn">Exit</button>
                </form>
            </div>
        </form>
    </div>
</body>
</html>
