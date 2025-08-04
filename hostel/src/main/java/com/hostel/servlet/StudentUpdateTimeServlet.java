package com.hostel.servlet;

import java.io.IOException;
import java.sql.Connection;

import com.hostel.dao.StudentDAO;
import com.hostel.model.Student;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentUpdateTimeServlet")
public class StudentUpdateTimeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");

        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            response.sendRedirect("students.jsp");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            StudentDAO dao = new StudentDAO();
            Student student = dao.getStudentByRollNumber(rollNumber);

            if (student == null) {
                request.setAttribute("error", "No student found with Roll Number: " + rollNumber);
                request.getRequestDispatcher("students.jsp").forward(request, response);
                return;
            }

            request.setAttribute("student", student);
            request.getRequestDispatcher("UpdateStudent.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error while loading student data: " + e.getMessage());
            request.getRequestDispatcher("students.jsp").forward(request, response);
        }
    }
}
