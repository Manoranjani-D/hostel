package com.hostel.servlet;

import com.hostel.util.DBConnection;
import com.hostel.model.Visitor;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/UpdateVisitorServlet")
public class UpdateVisitorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int visitorId = Integer.parseInt(request.getParameter("visitorId"));
            String visitorName = request.getParameter("visitorName");
            String visitorContact = request.getParameter("visitorContact");
            String visitPurpose = request.getParameter("visitPurpose");
            String visitDateStr = request.getParameter("visitDate");
            String entryTimeStr = request.getParameter("entryTime");

            if (visitorName == null || visitDateStr == null || entryTimeStr == null) {
                throw new IllegalArgumentException("Missing required fields.");
            }

            Date visitDate = Date.valueOf(visitDateStr);
            Time entryTime = Time.valueOf(entryTimeStr + ":00");

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "UPDATE visitors SET visitor_name = ?, visitor_contact = ?, visit_purpose = ?, visit_date = ?, entry_time = ? WHERE visitor_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, visitorName);
                    ps.setString(2, visitorContact);
                    ps.setString(3, visitPurpose);
                    ps.setDate(4, visitDate);
                    ps.setTime(5, entryTime);
                    ps.setInt(6, visitorId);
                    ps.executeUpdate();
                }
            }

            Visitor updatedVisitor = new Visitor();
            updatedVisitor.setVisitorId(visitorId);
            updatedVisitor.setVisitorName(visitorName);
            updatedVisitor.setVisitorContact(visitorContact);
            updatedVisitor.setVisitPurpose(visitPurpose);
            updatedVisitor.setVisitDate(visitDate);
            updatedVisitor.setEntryTime(entryTime);
            updatedVisitor.setStudentRollNumber(request.getParameter("roll"));
            updatedVisitor.setStudentName(request.getParameter("studentName"));

            request.setAttribute("visitor", updatedVisitor);
            request.setAttribute("updateSuccess", true);
            request.getRequestDispatcher("editVisitor.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Update failed");
        }
    }
}
