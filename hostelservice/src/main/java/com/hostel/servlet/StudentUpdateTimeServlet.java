package com.hostel.servlet;

import java.io.IOException;

import com.hostel.model.Student;
import com.hostel.service.StudentService;
import com.hostel.serveimp.StudentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentUpdateTimeServlet")
public class StudentUpdateTimeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");

        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            response.sendRedirect("students.jsp");
            return;
        }

        try {
            Student student = studentService.getStudentByRollNumber(rollNumber);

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
