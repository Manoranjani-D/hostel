package com.hostel.servlet;

import com.hostel.dao.*;
import com.hostel.impdao.*;
import com.hostel.model.Visitor;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/ViewVisitorsServlet")
public class ViewVisitorsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "view";
        request.setAttribute("action", action);

        try (Connection conn = DBConnection.getConnection()) {

            // ✅ Use implementation classes
            DepartmentDAO departmentDAO = new DepartmentDAOImpl(conn);
            YearDAO yearDAO = new YearDAOImpl(conn);
            HostelDAO hostelDAO = new HostelDAOImpl(conn);
            VisitorDAO visitorDAO = new VisitorDAOImpl(conn);

            // ✅ Load dynamic dropdowns
            List<String> departments = departmentDAO.getAllDepartments();
            List<String> years = yearDAO.getAllYears();
            List<String> hostels = hostelDAO.getAllHostelNames();

            request.setAttribute("departments", departments);
            request.setAttribute("years", years);
            request.setAttribute("hostels", hostels);

            if ("view".equals(action)) {
                // ✅ View all visitors
                List<Visitor> visitors = visitorDAO.getAllVisitors();
                request.setAttribute("visitorList", visitors);

            } else if ("add".equals(action)) {
                // ✅ Load student list for visitor registration
                String sql = "SELECT roll_number, full_name FROM students";
                try (PreparedStatement ps = conn.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {

                    List<Map<String, String>> studentList = new ArrayList<>();
                    while (rs.next()) {
                        Map<String, String> student = new HashMap<>();
                        student.put("roll", rs.getString("roll_number"));
                        student.put("name", rs.getString("full_name"));
                        studentList.add(student);
                    }
                    request.setAttribute("studentList", studentList);
                }

                // ✅ Handle success message shown once after redirect
                String successMessage = null;
                if ("1".equals(request.getParameter("success"))) {
                    successMessage = (String) request.getSession().getAttribute("successMessage");
                    request.getSession().removeAttribute("successMessage");
                    request.setAttribute("successMessage", successMessage);
                }

            } else {
                // ✅ Handle filters/search from form submission
                String department = request.getParameter("department");
                String year = request.getParameter("year");
                String hostel = request.getParameter("hostel");
                String fromDate = request.getParameter("fromDate");
                String toDate = request.getParameter("toDate");
                String studentName = request.getParameter("studentName");
                String visitorName = request.getParameter("visitorName");
                String roomNumber = request.getParameter("roomNumber");

                List<Visitor> filteredVisitors = visitorDAO.filterVisitors(
                        department, year, hostel,
                        fromDate, toDate,
                        studentName, visitorName, roomNumber
                );

                request.setAttribute("visitorList", filteredVisitors);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // ✅ Forward to JSP
        request.getRequestDispatcher("visitors.jsp").forward(request, response);
    }
}
