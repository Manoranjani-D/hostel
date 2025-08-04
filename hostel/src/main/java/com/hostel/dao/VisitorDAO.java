package com.hostel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.hostel.model.Visitor;

public class VisitorDAO {
    private Connection conn;

    public VisitorDAO(Connection conn) {
        this.conn = conn;
    } 
    public List<Visitor> filterVisitors(String department, String year, String hostel,
            String fromDate, String toDate,
            String studentName, String visitorName, String roomNumber) {

        List<Visitor> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT v.*, s.roll_number, s.full_name, " +
            "d.department_name AS department, " +
            "y.year_label AS year, " +
            "h.hostel_name AS hostel, " +
            "s.room_number " +
            "FROM visitors v " +
            "JOIN students s ON v.student_id = s.student_id " +
            "JOIN department_options d ON s.department_id = d.department_id " +
            "JOIN year_options y ON s.year_id = y.year_id " +
            "LEFT JOIN hostel_options h ON s.hostel_id = h.hostel_id " +
            "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (department != null && !department.isEmpty()) {
            sql.append(" AND d.department_name = ?");
            params.add(department);
        }

        if (year != null && !year.isEmpty()) {
            sql.append(" AND y.year_label = ?");
            params.add(year);
        }

        if (hostel != null && !hostel.isEmpty()) {
            sql.append(" AND h.hostel_name = ?");
            params.add(hostel);
        }

        if (fromDate != null && !fromDate.isEmpty()) {
            sql.append(" AND v.visit_date >= ?");
            params.add(Date.valueOf(fromDate));
        }

        if (toDate != null && !toDate.isEmpty()) {
            sql.append(" AND v.visit_date <= ?");
            params.add(Date.valueOf(toDate));
        }

        if (studentName != null && !studentName.isEmpty()) {
            sql.append(" AND s.full_name ILIKE ?");
            params.add("%" + studentName + "%");
        }

        if (visitorName != null && !visitorName.isEmpty()) {
            sql.append(" AND v.visitor_name ILIKE ?");
            params.add("%" + visitorName + "%");
        }

        if (roomNumber != null && !roomNumber.isEmpty()) {
            sql.append(" AND s.room_number ILIKE ?");
            params.add("%" + roomNumber + "%");
        }

        sql.append(" ORDER BY v.visit_date DESC");

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Visitor v = new Visitor();
                    v.setVisitorId(rs.getInt("visitor_id"));
                    v.setStudentId(rs.getInt("student_id"));
                    v.setStudentRollNumber(rs.getString("roll_number"));
                    v.setStudentName(rs.getString("full_name"));
                    v.setVisitorName(rs.getString("visitor_name"));
                    v.setVisitorContact(rs.getString("visitor_contact")); // ✅ contact
                    v.setVisitPurpose(rs.getString("visit_purpose"));
                    v.setVisitDate(rs.getDate("visit_date"));
                    v.setEntryTime(rs.getTime("entry_time"));
                    v.setExitTime(rs.getTime("exit_time"));
                    list.add(v);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // ✅ Insert visitor including visitor_contact
    public boolean insertVisitor(Visitor visitor) {
        String sql = "INSERT INTO visitors (student_id, visitor_name, visitor_contact, visit_date, visit_purpose, entry_time, exit_time) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, visitor.getStudentId());
            ps.setString(2, visitor.getVisitorName());
            ps.setString(3, visitor.getVisitorContact()); // ✅ contact
            ps.setDate(4, visitor.getVisitDate());
            ps.setString(5, visitor.getVisitPurpose());
            ps.setTime(6, visitor.getEntryTime());
            ps.setTime(7, visitor.getExitTime()); // could be null

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✅ Retrieve all visitors with joined student info and visitor_contact
    public List<Visitor> getAllVisitors() {
        List<Visitor> list = new ArrayList<>();
        String sql = "SELECT v.*, s.roll_number, s.full_name " +
                     "FROM visitors v " +
                     "JOIN students s ON v.student_id = s.student_id";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Visitor v = new Visitor();
                v.setVisitorId(rs.getInt("visitor_id"));
                v.setStudentId(rs.getInt("student_id"));
                v.setStudentRollNumber(rs.getString("roll_number"));
                v.setStudentName(rs.getString("full_name"));
                v.setVisitorName(rs.getString("visitor_name"));
                v.setVisitorContact(rs.getString("visitor_contact")); // ✅ contact
                v.setVisitPurpose(rs.getString("visit_purpose"));
                v.setVisitDate(rs.getDate("visit_date"));
                v.setEntryTime(rs.getTime("entry_time"));
                v.setExitTime(rs.getTime("exit_time"));
                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
