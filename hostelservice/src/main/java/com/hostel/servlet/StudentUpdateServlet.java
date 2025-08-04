package com.hostel.servlet;

import com.hostel.model.Student;
import com.hostel.service.StudentService;
import com.hostel.serveimp.StudentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/StudentUpdateServlet")
public class StudentUpdateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String rollNumber = request.getParameter("roll_number");
            String checkInStr = request.getParameter("check_in");
            String checkOutStr = request.getParameter("check_out");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
            Timestamp checkIn = null;
            Timestamp checkOut = null;

            if (checkInStr != null && !checkInStr.trim().isEmpty()) {
                checkIn = Timestamp.valueOf(LocalDateTime.parse(checkInStr, formatter));
            }

            if (checkOutStr != null && !checkOutStr.trim().isEmpty()) {
                checkOut = Timestamp.valueOf(LocalDateTime.parse(checkOutStr, formatter));
            }

            boolean updated = studentService.updateCheckInAndCheckOut(rollNumber, checkIn, checkOut);

            if (updated) {
                Student updatedStudent = studentService.getStudentByRollNumber(rollNumber);
                request.setAttribute("student", updatedStudent);
                request.setAttribute("success", "Update successful.");
            } else {
                request.setAttribute("error", "Update failed.");
            }

            request.getRequestDispatcher("UpdateStudent.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Update error: " + e.getMessage());
            request.getRequestDispatcher("UpdateStudent.jsp").forward(request, response);
        }
    }
}
