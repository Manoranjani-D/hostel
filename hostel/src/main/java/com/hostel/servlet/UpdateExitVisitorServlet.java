package com.hostel.servlet;

import com.hostel.model.Visitor;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/UpdateExitVisitorServlet")
public class UpdateExitVisitorServlet extends HttpServlet {

    // Handles GET request to open the form
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("visitorId");
        try {
            int visitorId = Integer.parseInt(idStr);

            Connection conn = DBConnection.getConnection();
            String sql = "SELECT v.*, s.full_name FROM visitors v " +
                         "JOIN students s ON v.student_id = s.student_id WHERE v.visitor_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, visitorId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Visitor visitor = new Visitor();
                visitor.setVisitorId(rs.getInt("visitor_id"));
                visitor.setVisitorName(rs.getString("visitor_name"));
                visitor.setVisitorContact(rs.getString("visitor_contact"));
                visitor.setVisitPurpose(rs.getString("visit_purpose"));
                visitor.setVisitDate(rs.getDate("visit_date"));
                visitor.setEntryTime(rs.getTime("entry_time"));
                visitor.setExitTime(rs.getTime("exit_time"));
                visitor.setStudentName(rs.getString("full_name"));

                request.setAttribute("visitor", visitor);
                request.getRequestDispatcher("updateExitVisitor.jsp").forward(request, response);
            } else {
                response.sendRedirect("ViewVisitorsServlet?action=view");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid visitor ID.");
        }
    }

    // Handles POST update of exit time
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String visitorIdStr = request.getParameter("visitorId");
        String exitTimeStr = request.getParameter("exitTime");

        try {
            int visitorId = Integer.parseInt(visitorIdStr);
            Time exitTime = Time.valueOf(exitTimeStr + ":00");

            try (Connection conn = DBConnection.getConnection()) {
                String updateSQL = "UPDATE visitors SET exit_time = ? WHERE visitor_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                    ps.setTime(1, exitTime);
                    ps.setInt(2, visitorId);
                    ps.executeUpdate();
                }

                // Reload updated data
                String fetchSQL = "SELECT v.*, s.full_name FROM visitors v JOIN students s ON v.student_id = s.student_id WHERE v.visitor_id = ?";
                try (PreparedStatement fetchStmt = conn.prepareStatement(fetchSQL)) {
                    fetchStmt.setInt(1, visitorId);
                    ResultSet rs = fetchStmt.executeQuery();
                    if (rs.next()) {
                        Visitor visitor = new Visitor();
                        visitor.setVisitorId(visitorId);
                        visitor.setVisitorName(rs.getString("visitor_name"));
                        visitor.setVisitorContact(rs.getString("visitor_contact"));
                        visitor.setVisitPurpose(rs.getString("visit_purpose"));
                        visitor.setVisitDate(rs.getDate("visit_date"));
                        visitor.setEntryTime(rs.getTime("entry_time"));
                        visitor.setExitTime(rs.getTime("exit_time"));
                        visitor.setStudentName(rs.getString("full_name"));

                        request.setAttribute("visitor", visitor);
                        request.setAttribute("updateSuccess", true);
                        request.getRequestDispatcher("updateExitVisitor.jsp").forward(request, response);
                        return;
                    }
                }

                response.sendRedirect("ViewVisitorsServlet?action=view");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error updating exit time.");
        }
    }
}
