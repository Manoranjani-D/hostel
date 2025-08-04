package com.hostel.servlet;

import com.hostel.util.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/DeleteVisitorServlet")
public class DeleteVisitorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int visitorId = Integer.parseInt(request.getParameter("visitorId"));

            Connection conn = DBConnection.getConnection();
            String sql = "DELETE FROM visitors WHERE visitor_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, visitorId);
                ps.executeUpdate();
            }

            // Show success and redirect
            response.setContentType("text/html");
            response.getWriter().println("<html><head><script>" +
                    "setTimeout(function() { window.location.href = 'ViewVisitorsServlet?action=view'; }, 2000);" +
                    "</script></head><body>" +
                    "<h3 style='text-align:center;color:green;'>Visitor deleted successfully!</h3>" +
                    "</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Delete failed");
        }
    }
}
