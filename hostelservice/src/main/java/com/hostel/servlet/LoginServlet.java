package com.hostel.servlet;

import java.io.IOException;
import java.sql.*;

import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        request.setAttribute("emailValue", email); 

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                request.setAttribute("emailError", "This email is not registered.");
                request.getRequestDispatcher("LoginUser.jsp").forward(request, response);
                return;
            }

            String correctPassword = rs.getString("password");

            if (!password.equals(correctPassword)) {
                request.setAttribute("passwordError", "Incorrect password.");
                request.getRequestDispatcher("LoginUser.jsp").forward(request, response);
                return;
            }

            
            HttpSession session = request.getSession();
            session.setAttribute("username", rs.getString("fullname")); 
            session.setAttribute("userImage", rs.getString("image_filename"));

            response.sendRedirect("dashboard.jsp");

        } catch (Exception e) {
            request.setAttribute("emailError", "Server error. Try again.");
            request.getRequestDispatcher("LoginUser.jsp").forward(request, response);
        }
    }
}
