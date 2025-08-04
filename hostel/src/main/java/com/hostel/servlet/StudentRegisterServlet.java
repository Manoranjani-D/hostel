package com.hostel.servlet;

import com.hostel.dao.StudentDAO;
import com.hostel.model.*;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/StudentRegisterServlet")
public class StudentRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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
            StudentDAO dao = new StudentDAO();
            boolean success = dao.registerStudent(student);

            // Reload dropdown data
            try (Connection conn = DBConnection.getConnection()) {
                request.setAttribute("departments", getDepartments(conn));
                request.setAttribute("years", getYears(conn));
                request.setAttribute("hostels", getHostels(conn));
                request.setAttribute("foods", getFoodPreferences(conn));
            }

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

            try (Connection conn = DBConnection.getConnection()) {
                request.setAttribute("departments", getDepartments(conn));
                request.setAttribute("years", getYears(conn));
                request.setAttribute("hostels", getHostels(conn));
                request.setAttribute("foods", getFoodPreferences(conn));
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            request.getRequestDispatcher("students.jsp").forward(request, response);
        }
    }

    private List<DepartmentOption> getDepartments(Connection conn) throws Exception {
        List<DepartmentOption> list = new ArrayList<>();
        String query = "SELECT department_id, department_name FROM department_options";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DepartmentOption d = new DepartmentOption();
                d.setDepartmentId(rs.getInt("department_id"));
                d.setDepartmentName(rs.getString("department_name"));
                list.add(d);
            }
        }
        return list;
    }

    private List<YearOption> getYears(Connection conn) throws Exception {
        List<YearOption> list = new ArrayList<>();
        String query = "SELECT year_id, year_label FROM year_options";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                YearOption y = new YearOption();
                y.setYearId(rs.getInt("year_id"));
                y.setYearLabel(rs.getString("year_label"));
                list.add(y);
            }
        }
        return list;
    }

    private List<HostelOption> getHostels(Connection conn) throws Exception {
        List<HostelOption> list = new ArrayList<>();
        String query = "SELECT hostel_id, hostel_name FROM hostel_options";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                HostelOption h = new HostelOption();
                h.setHostelId(rs.getInt("hostel_id"));
                h.setHostelName(rs.getString("hostel_name"));
                list.add(h);
            }
        }
        return list;
    }

    private List<FoodPreference> getFoodPreferences(Connection conn) throws Exception {
        List<FoodPreference> list = new ArrayList<>();
        String query = "SELECT food_id, food_type FROM food_preferences";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                FoodPreference f = new FoodPreference();
                f.setFoodId(rs.getInt("food_id"));
                f.setFoodType(rs.getString("food_type"));
                list.add(f);
            }
        }
        return list;
    }
}
