package com.hostel.dao;

import com.hostel.model.Student;
import com.hostel.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentFilterDAO {

    public List<Student> getFilteredStudents(
            String departmentId,
            String yearId,
            String hostelId,
            String foodId,
            String checkIn,
            String roomNumber,
            String searchTerm
    ) {
        List<Student> students = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT s.full_name, s.roll_number, s.gender, s.contact_number, s.email, " +
            "s.room_number, s.guardian_name, s.guardian_contact, s.check_in, s.check_out, " +
            "d.department_name, y.year_label, h.hostel_name, f.food_type " +
            "FROM students s " +
            "JOIN department_options d ON s.department_id = d.department_id " +
            "JOIN year_options y ON s.year_id = y.year_id " +
            "JOIN hostel_options h ON s.hostel_id = h.hostel_id " +
            "JOIN food_preferences f ON s.food_id = f.food_id " +
            "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        // ✅ Apply dropdown filters
        if (departmentId != null && !departmentId.isEmpty()) {
            sql.append(" AND s.department_id = ?");
            params.add(Integer.parseInt(departmentId));
        }

        if (yearId != null && !yearId.isEmpty()) {
            sql.append(" AND s.year_id = ?");
            params.add(Integer.parseInt(yearId));
        }

        if (hostelId != null && !hostelId.isEmpty()) {
            sql.append(" AND s.hostel_id = ?");
            params.add(Integer.parseInt(hostelId));
        }

        if (foodId != null && !foodId.isEmpty()) {
            sql.append(" AND s.food_id = ?");
            params.add(Integer.parseInt(foodId));
        }

        if (checkIn != null && !checkIn.isEmpty()) {
            sql.append(" AND TO_CHAR(s.check_in, 'YYYY-MM-DD') = ?");
            params.add(checkIn);
        }

        // ✅ FIXED: Room number filter now uses ILIKE for partial match
        if (roomNumber != null && !roomNumber.trim().isEmpty()) {
            sql.append(" AND s.room_number ILIKE ?");
            params.add("%" + roomNumber.trim() + "%");
        }

        // ✅ Search by student name (partial match, case-insensitive)
        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            sql.append(" AND s.full_name ILIKE ?");
            params.add("%" + searchTerm.trim() + "%");
        }

        // ✅ Execute the query
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setFullName(rs.getString("full_name"));
                s.setRollNumber(rs.getString("roll_number"));
                s.setGender(rs.getString("gender"));
                s.setContact(rs.getString("contact_number"));
                s.setEmail(rs.getString("email"));
                s.setRoomNumber(rs.getString("room_number"));
                s.setGuardianName(rs.getString("guardian_name"));
                s.setGuardianContact(rs.getString("guardian_contact"));
                s.setCheckIn(rs.getTimestamp("check_in"));
                s.setCheckOut(rs.getTimestamp("check_out"));
                s.setDepartment(rs.getString("department_name"));
                s.setYear(rs.getString("year_label"));
                s.setHostel(rs.getString("hostel_name"));
                s.setFood(rs.getString("food_type"));
                students.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
}
