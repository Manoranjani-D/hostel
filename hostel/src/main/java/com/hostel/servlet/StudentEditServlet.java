package com.hostel.servlet;

import com.hostel.dao.StudentDAO;
import com.hostel.model.*;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/StudentEditServlet")
public class StudentEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 👉 To load the form (edit page)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rollNumber = request.getParameter("roll_number");
        if (rollNumber == null || rollNumber.isEmpty()) {
            response.sendRedirect("ViewStudentsServlet?error=missingRoll");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            StudentDAO studentDAO = new StudentDAO();
            Student student = studentDAO.getStudentByRollNumber(rollNumber);

            if (student == null) {
                response.sendRedirect("ViewStudentsServlet?error=notfound");
                return;
            }

            // Set dropdown data
            List<DepartmentOption> departments = studentDAO.getDepartments(conn);
            List<YearOption> years = studentDAO.getYears(conn);
            List<HostelOption> hostels = studentDAO.getHostels(conn);
            List<FoodPreference> foods = studentDAO.getFoodPreferences(conn);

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

    // 👉 To handle form submission (update)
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

            // Perform update
            StudentDAO studentDAO = new StudentDAO();
            boolean updated = studentDAO.updateStudent(student);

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
