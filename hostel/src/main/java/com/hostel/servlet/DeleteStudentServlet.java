package com.hostel.servlet;

import com.hostel.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");

        try {
            StudentDAO dao = new StudentDAO();
            boolean deleted = dao.deleteStudent(rollNumber);

            if (deleted) {
                response.sendRedirect("ViewStudentsServlet?action=view&success=deleted");
            } else {
                request.setAttribute("errorMessage", "Failed to delete student.");
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}
