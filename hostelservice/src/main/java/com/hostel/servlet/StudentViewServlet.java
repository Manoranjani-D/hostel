package com.hostel.servlet;

import com.hostel.model.*;
import com.hostel.service.StudentFilterService;
import com.hostel.serveimp.StudentFilterServiceImpl;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/ViewStudentsServlet")
public class StudentViewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String success = request.getParameter("success");
        String error = request.getParameter("error");

        try (Connection conn = DBConnection.getConnection()) {

            // ✅ Step 1: Extract filters from request
            String departmentId = request.getParameter("department_id");
            String yearId = request.getParameter("year_id");
            String hostelId = request.getParameter("hostel_id");
            String foodId = request.getParameter("food_id");
            String checkIn = request.getParameter("checkIn"); // not yet in UI, but supported in filter
            String roomNumber = request.getParameter("room_number");
            String searchTerm = request.getParameter("searchTerm");

            // ✅ Step 2: Get filtered students using service
            StudentFilterService studentFilterService = new StudentFilterServiceImpl();
            List<Student> students = studentFilterService.getFilteredStudents(
                    departmentId, yearId, hostelId, foodId, checkIn, roomNumber, searchTerm
            );
            request.setAttribute("students", students);

            // ✅ Step 3: Load dropdowns for filters
            request.setAttribute("departments", getDepartments(conn));
            request.setAttribute("years", getYears(conn));
            request.setAttribute("hostels", getHostels(conn));
            request.setAttribute("foods", getFoodPreferences(conn));

            // ✅ Step 4: Show success messages
            if ("added".equals(success)) {
                request.setAttribute("success", "Student added successfully!");
            } else if ("updated".equals(success)) {
                request.setAttribute("success", "Student updated successfully!");
            } else if ("deleted".equals(success)) {
                request.setAttribute("success", "Student deleted successfully!");
            }

            // ✅ Step 5: Handle error
            if (error != null) {
                request.setAttribute("error", "Something went wrong. Please try again.");
            }

            // ✅ Step 6: Forward to JSP
            request.getRequestDispatcher("students.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Internal server error: " + e.getMessage());
            request.getRequestDispatcher("students.jsp").forward(request, response);
        }
    }

    // ✅ Helper Methods for Dropdowns

    public List<DepartmentOption> getDepartments(Connection conn) throws Exception {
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

    public List<YearOption> getYears(Connection conn) throws Exception {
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

    public List<HostelOption> getHostels(Connection conn) throws Exception {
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

    public List<FoodPreference> getFoodPreferences(Connection conn) throws Exception {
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
