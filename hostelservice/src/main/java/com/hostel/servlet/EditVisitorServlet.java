package com.hostel.servlet;

import com.hostel.model.Visitor;
import com.hostel.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/EditVisitorServlet")
public class EditVisitorServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int visitorId = Integer.parseInt(request.getParameter("visitorId"));

        try (Connection conn = DBConnection.getConnection()) {
            Visitor visitor = null;
            String sql = "SELECT v.*, s.roll_number, s.full_name FROM visitors v " +
                         "JOIN students s ON v.student_id = s.student_id WHERE v.visitor_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, visitorId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    visitor = new Visitor();
                    visitor.setVisitorId(visitorId);
                    visitor.setStudentId(rs.getInt("student_id"));
                    visitor.setVisitorName(rs.getString("visitor_name"));
                    visitor.setVisitPurpose(rs.getString("visit_purpose"));
                    visitor.setVisitDate(rs.getDate("visit_date"));
                    visitor.setEntryTime(rs.getTime("entry_time"));
                    visitor.setExitTime(rs.getTime("exit_time"));
                    visitor.setStudentRollNumber(rs.getString("roll_number"));
                    visitor.setStudentName(rs.getString("full_name"));
                }
            }

            if (visitor != null) {
                request.setAttribute("visitor", visitor);
                request.getRequestDispatcher("editVisitor.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Visitor not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading visitor");
        }
    }
}
