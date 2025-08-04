<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.hostel.model.*" %>
<%@ page import="java.util.List" %>

<%
    Student student = (Student) request.getAttribute("student");
    List<DepartmentOption> departments = (List<DepartmentOption>) request.getAttribute("departments");
    List<YearOption> years = (List<YearOption>) request.getAttribute("years");
    List<HostelOption> hostels = (List<HostelOption>) request.getAttribute("hostels");
    List<FoodPreference> foods = (List<FoodPreference>) request.getAttribute("foods");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Student</title>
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

        .form-group input,
        .form-group select {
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
    </style>
</head>
<body>

<div class="form-container">
    <h3>Edit Student</h3>

    <form action="StudentEditServlet" method="post">
        <input type="hidden" name="roll_number" value="<%= student.getRollNumber() %>">

        <div class="form-row">
            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="full_name" value="<%= student.getFullName() %>" required>
            </div>
            <div class="form-group">
                <label>Gender</label>
                <input type="text" name="gender" value="<%= student.getGender() %>" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Department</label>
                <select name="department" required>
                    <option value="">-- Select Department --</option>
                    <% for (DepartmentOption d : departments) { %>
                        <option value="<%= d.getDepartmentId() %>" <%= d.getDepartmentId() == student.getDepartmentId() ? "selected" : "" %>>
                            <%= d.getDepartmentName() %>
                        </option>
                    <% } %>
                </select>
            </div>

            <div class="form-group">
                <label>Year</label>
                <select name="year" required>
                    <option value="">-- Select Year --</option>
                    <% for (YearOption y : years) { %>
                        <option value="<%= y.getYearId() %>" <%= y.getYearId() == student.getYearId() ? "selected" : "" %>>
                            <%= y.getYearLabel() %>
                        </option>
                    <% } %>
                </select>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Contact</label>
                <input type="text" name="contact" value="<%= student.getContact() %>" required>
            </div>
            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" value="<%= student.getEmail() %>" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Hostel</label>
                <select name="hostel" required>
                    <option value="">-- Select Hostel --</option>
                    <% for (HostelOption h : hostels) { %>
                        <option value="<%= h.getHostelId() %>" <%= h.getHostelId() == student.getHostelId() ? "selected" : "" %>>
                            <%= h.getHostelName() %>
                        </option>
                    <% } %>
                </select>
            </div>
            <div class="form-group">
                <label>Room Number</label>
                <input type="text" name="room_number" value="<%= student.getRoomNumber() %>" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Check-In</label>
                <input type="datetime-local" name="check_in"
                       value="<%= student.getCheckIn() != null ? student.getCheckIn().toLocalDateTime().toString().replace(' ', 'T') : "" %>">
            </div>
            <div class="form-group">
                <label>Guardian Name</label>
                <input type="text" name="guardian_name" value="<%= student.getGuardianName() %>" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Guardian Contact</label>
                <input type="text" name="guardian_contact" value="<%= student.getGuardianContact() %>" required>
            </div>
            <div class="form-group">
                <label>Food Preference</label>
                <select name="food" required>
                    <option value="">-- Select Food --</option>
                    <% for (FoodPreference f : foods) { %>
                        <option value="<%= f.getFoodId() %>" <%= f.getFoodId() == student.getFoodId() ? "selected" : "" %>>
                            <%= f.getFoodType() %>
                        </option>
                    <% } %>
                </select>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit">Save Changes</button>
            <a href="ViewStudentsServlet"><button type="button">Cancel</button></a>
        </div>
    </form>
</div>

</body>
</html>
