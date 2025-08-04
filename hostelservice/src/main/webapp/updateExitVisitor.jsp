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
    <title>Update Exit Time</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-image: url("images/bg2.jpg");
            background-size: cover;
            background-attachment: fixed;
            margin: 0;
            padding: 0;
        }

        .form-container {
            max-width: 600px;
            margin: 50px auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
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
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        .button-group {
            margin-top: 25px;
            display: flex;
            justify-content: space-between;
        }

        button {
            padding: 10px 18px;
            font-size: 15px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }

        .submit-btn {
            background-color: #4CAF50;
            color: white;
        }

        .exit-btn {
            background-color: #888;
            color: white;
            text-decoration: none;
            display: inline-block;
            line-height: 36px;
            padding: 0 18px;
        }

        .success-msg {
            color: green;
            text-align: center;
            font-weight: bold;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Update Exit Time</h2>

        <% if (success != null && success) { %>
            <div class="success-msg">Exit time updated successfully!</div>
            <meta http-equiv="refresh" content="3;URL=ViewVisitorsServlet?action=view">
        <% } %>

        <form action="UpdateExitVisitorServlet" method="post">
            <!-- Hidden Inputs -->
            <input type="hidden" name="visitorId" value="<%= visitor.getVisitorId() %>" />

            <!-- Read-only Fields -->
            <label>Student Name</label>
            <input type="text" value="<%= visitor.getStudentName() %>" readonly />

            <label>Visitor Name</label>
            <input type="text" value="<%= visitor.getVisitorName() %>" readonly />

            <label>Visitor Contact</label>
            <input type="text" value="<%= visitor.getVisitorContact() %>" readonly />

            <label>Visit Purpose</label>
            <input type="text" value="<%= visitor.getVisitPurpose() %>" readonly />

            <label>Visit Date</label>
            <input type="date" value="<%= visitor.getVisitDate() %>" readonly />

            <label>Entry Time</label>
            <input type="time" value="<%= visitor.getEntryTime().toString().substring(0,5) %>" readonly />

            <!-- Editable Exit Time -->
            <label>Exit Time</label>
            <input type="time" name="exitTime"
                   value="<%= visitor.getExitTime() != null ? visitor.getExitTime().toString().substring(0,5) : "" %>"
                   required />

            <div class="button-group">
                <button type="submit" class="submit-btn">Update Exit Time</button>
                <a href="ViewVisitorsServlet?action=view" class="exit-btn">Exit</a>
            </div>
        </form>
    </div>
</body>
</html>
