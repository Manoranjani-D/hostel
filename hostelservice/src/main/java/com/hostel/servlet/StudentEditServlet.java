package com.hostel.servlet;

import com.hostel.model.*;
import com.hostel.service.StudentService;
import com.hostel.serveimp.StudentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/StudentEditServlet")
public class StudentEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final StudentService studentService = new StudentServiceImpl();

    // 👉 Load the Edit form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");
        if (rollNumber == null || rollNumber.isEmpty()) {
            response.sendRedirect("ViewStudentsServlet?error=missingRoll");
            return;
        }

        try {
            Student student = studentService.getStudentByRollNumber(rollNumber);

            if (student == null) {
                response.sendRedirect("ViewStudentsServlet?error=notfound");
                return;
            }

            // Set dropdown data from service
            List<DepartmentOption> departments = studentService.getDepartments();
            List<YearOption> years = studentService.getYears();
            List<HostelOption> hostels = studentService.getHostels();
            List<FoodPreference> foods = studentService.getFoodPreferences();

            request.setAttribute("student", student);
            request.setAttribute("departments", departments);
            request.setAttribute("years", years);
            request.setAttribute("hostels", hostels);
            request.setAttribute("foods", foods);

            request.getRequestDispatcher("EditStudent.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewStudentsServlet?error=db");
        }
    }

    // 👉 Handle form update
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String rollNumber = request.getParameter("roll_number");

            Student student = new Student();
            student.setRollNumber(rollNumber);
            student.setFullName(request.getParameter("full_name"));
            student.setGender(request.getParameter("gender"));
            student.setDepartmentId(Integer.parseInt(request.getParameter("department")));
            student.setYearId(Integer.parseInt(request.getParameter("year")));
            student.setContact(request.getParameter("contact"));
            student.setEmail(request.getParameter("email"));
            student.setHostelId(Integer.parseInt(request.getParameter("hostel")));
            student.setRoomNumber(request.getParameter("room_number"));
            student.setGuardianName(request.getParameter("guardian_name"));
            student.setGuardianContact(request.getParameter("guardian_contact"));
            student.setFoodId(Integer.parseInt(request.getParameter("food")));

            String checkInParam = request.getParameter("check_in");
            if (checkInParam != null && !checkInParam.isEmpty()) {
                student.setCheckIn(Timestamp.valueOf(LocalDateTime.parse(checkInParam)));
            }

            boolean updated = studentService.updateStudent(student);

            if (updated) {
                response.sendRedirect("ViewStudentsServlet?success=updated");
            } else {
                response.sendRedirect("ViewStudentsServlet?error=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewStudentsServlet?error=exception");
        }
    }
}
