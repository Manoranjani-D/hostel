package com.hostel.servlet;

import com.hostel.service.StudentService;
import com.hostel.serveimp.StudentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");

        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Invalid roll number.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        try {
            boolean deleted = studentService.deleteStudent(rollNumber);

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
