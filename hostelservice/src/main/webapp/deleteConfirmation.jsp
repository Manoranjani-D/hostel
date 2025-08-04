<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    int visitorId = (Integer) request.getAttribute("visitorId");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirm Delete</title>
    <style>
        body {
            font-family: Arial;
            background: #f9f9f9;
            text-align: center;
            padding-top: 100px;
        }
        .box {
            display: inline-block;
            padding: 30px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 12px rgba(0,0,0,0.1);
        }
        .btn {
            padding: 8px 16px;
            margin: 10px;
            border: none;
            border-radius: 5px;
            font-size: 14px;
        }
        .yes-btn {
            background-color: #f44336;
            color: white;
        }
        .no-btn {
            background-color: #ccc;
        }
    </style>
</head>
<body>
    <div class="box">
        <h3>Are you sure you want to delete this visitor?</h3>
        <form action="DeleteVisitorServlet" method="post" style="display:inline;">
            <input type="hidden" name="visitorId" value="<%= visitorId %>" />
            <button type="submit" class="btn yes-btn">Yes</button>
        </form>

        <form action="ViewVisitorsServlet" method="get" style="display:inline;">
            <input type="hidden" name="action" value="view" />
            <button type="submit" class="btn no-btn">No</button>
        </form>
    </div>
</body>
</html>
