package com.hostel.servlet;

import com.hostel.model.*;
import com.hostel.service.StudentService;
import com.hostel.serveimp.StudentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/StudentRegisterServlet")
public class StudentRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get form data
            String fullName = request.getParameter("full_name");
            String rollNumber = request.getParameter("roll_number");
            String gender = request.getParameter("gender");
            int departmentId = Integer.parseInt(request.getParameter("department_id"));
            int yearId = Integer.parseInt(request.getParameter("year_id"));
            String contact = request.getParameter("contact_number");
            String email = request.getParameter("email");
            int hostelId = Integer.parseInt(request.getParameter("hostel_id"));
            String roomNumber = request.getParameter("room_number");
            String checkInParam = request.getParameter("check_in");
            String guardianName = request.getParameter("guardian_name");
            String guardianContact = request.getParameter("guardian_contact");
            int foodId = Integer.parseInt(request.getParameter("food_id"));

            // Format check-in timestamp
            String formattedCheckIn = checkInParam.replace("T", " ") + ":00";
            Timestamp checkIn = Timestamp.valueOf(formattedCheckIn);

            // Create Student object
            Student student = new Student();
            student.setFullName(fullName);
            student.setRollNumber(rollNumber);
            student.setGender(gender);
            student.setDepartmentId(departmentId);
            student.setYearId(yearId);
            student.setContact(contact);
            student.setEmail(email);
            student.setHostelId(hostelId);
            student.setRoomNumber(roomNumber);
            student.setCheckIn(checkIn);
            student.setGuardianName(guardianName);
            student.setGuardianContact(guardianContact);
            student.setFoodId(foodId);

            // Register the student
            boolean success = studentService.registerStudent(student);

            // Reload dropdown data
            request.setAttribute("departments", studentService.getDepartments());
            request.setAttribute("years", studentService.getYears());
            request.setAttribute("hostels", studentService.getHostels());
            request.setAttribute("foods", studentService.getFoodPreferences());
            request.setAttribute("action", "add");

            if (success) {
                request.setAttribute("success", "Student registered successfully");
            } else {
                request.setAttribute("error", "Registration failed");
                request.setAttribute("formData", student);
            }

            request.getRequestDispatcher("students.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Exception occurred: " + e.getMessage());
            request.setAttribute("action", "add");
            try {
                request.setAttribute("departments", studentService.getDepartments());
                request.setAttribute("years", studentService.getYears());
                request.setAttribute("hostels", studentService.getHostels());
                request.setAttribute("foods", studentService.getFoodPreferences());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            request.getRequestDispatcher("students.jsp").forward(request, response);
        }
    }
}