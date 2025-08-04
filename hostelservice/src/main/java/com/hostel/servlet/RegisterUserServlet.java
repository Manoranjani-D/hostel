package com.hostel.servlet;

import java.io.File;
import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.hostel.util.DBConnection;

@WebServlet("/RegisterUserServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,   
    maxFileSize = 1024 * 1024 * 10,        
    maxRequestSize = 1024 * 1024 * 50      
)
public class RegisterUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("RegisterUser.jsp");
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String gender = request.getParameter("gender");
        String password = request.getParameter("password");

        
        request.setAttribute("fullname", fullname);
        request.setAttribute("email", email);
        request.setAttribute("gender", gender);

        try (Connection conn = DBConnection.getConnection()) {

            
            String checkSql = "SELECT 1 FROM users WHERE email = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                request.setAttribute("errorMessage", "This email is already registered.");
                request.getRequestDispatcher("RegisterUser.jsp").forward(request, response);
                return;
            }

            
            Part filePart = request.getPart("image");
            String fileName = extractFileName(filePart);

            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            
            filePart.write(uploadPath + File.separator + fileName);

            
            String insertSql = "INSERT INTO users (fullname, email, gender, image_filename, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertSql);
            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setString(3, gender);
            ps.setString(4, fileName);
            ps.setString(5, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                request.setAttribute("successMessage", "Registration successful. Please log in.");
            } else {
                request.setAttribute("errorMessage", "Registration failed. Please try again.");
            }

        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                request.setAttribute("errorMessage", "This email is already registered.");
            } else {
                request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            }
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Unexpected error occurred.");
        }

        
        request.getRequestDispatcher("RegisterUser.jsp").forward(request, response);
    }

    
    private String extractFileName(Part part) {
        if (part == null) return "default.png";
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return new File(token.substring(token.indexOf('=') + 1).replace("\"", "")).getName();
            }
        }
        return "default.png";
    }
}
