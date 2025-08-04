package com.hostel.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.hostel.model.Visitor;
import com.hostel.service.VisitorService;
import com.hostel.serveimp.VisitorServiceImpl;
import com.hostel.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/VisitorRegisterServlet")
public class VisitorRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final VisitorService visitorService = new VisitorServiceImpl();

    // ✅ Load visitor registration form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try (Connection conn = DBConnection.getConnection()) {
            List<Map<String, String>> studentList = fetchStudentList(conn);
            request.setAttribute("studentList", studentList);
            request.setAttribute("action", "add");
            request.getRequestDispatcher("visitors.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading visitor form.");
        }
    }

    // ✅ Handle form submission
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String roll = request.getParameter("roll");
            String visitorName = request.getParameter("visitorName");
            String visitorContact = request.getParameter("visitorContact");
            String visitPurpose = request.getParameter("visitPurpose");
            Date visitDate = Date.valueOf(request.getParameter("visitDate"));

            String entryTimeParam = request.getParameter("entryTime");
            Time entryTime = (entryTimeParam != null && !entryTimeParam.isEmpty())
                    ? Time.valueOf(entryTimeParam + ":00") : null;

            try (Connection conn = DBConnection.getConnection()) {
                int studentId = getStudentIdByRoll(conn, roll);
                if (studentId == 0) {
                    throw new Exception("Invalid roll number. Student not found.");
                }

                Visitor visitor = new Visitor();
                visitor.setStudentId(studentId);
                visitor.setVisitorName(visitorName);
                visitor.setVisitorContact(visitorContact);
                visitor.setVisitPurpose(visitPurpose);
                visitor.setVisitDate(visitDate);
                visitor.setEntryTime(entryTime);
                visitor.setExitTime(null); // initially null

                boolean success = visitorService.insertVisitor(visitor);

                // reload student list
                List<Map<String, String>> studentList = fetchStudentList(conn);
                request.setAttribute("studentList", studentList);
                request.setAttribute("action", "add");

                if (success) {
                    request.setAttribute("successMessage", "Visitor registered successfully!");
                } else {
                    request.setAttribute("errorMessage", "Failed to register visitor.");
                }

                request.getRequestDispatcher("visitors.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            try (Connection conn = DBConnection.getConnection()) {
                List<Map<String, String>> studentList = fetchStudentList(conn);
                request.setAttribute("studentList", studentList);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("action", "add");
            request.getRequestDispatcher("visitors.jsp").forward(request, response);
        }
    }

    // ✅ Get student_id by roll number
    private int getStudentIdByRoll(Connection conn, String roll) throws Exception {
        String sql = "SELECT student_id FROM students WHERE roll_number = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roll);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("student_id");
            }
        }
        return 0;
    }

    // ✅ Load all students for the dropdown
    private List<Map<String, String>> fetchStudentList(Connection conn) throws Exception {
        String sql = "SELECT roll_number, full_name FROM students";
        List<Map<String, String>> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, String> student = new HashMap<>();
                student.put("roll", rs.getString("roll_number"));
                student.put("name", rs.getString("full_name"));
                list.add(student);
            }
        }
        return list;
    }
}
