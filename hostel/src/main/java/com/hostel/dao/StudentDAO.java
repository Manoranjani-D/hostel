package com.hostel.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.hostel.model.*;
import com.hostel.util.DBConnection;

public class StudentDAO {

    // ✅ Register a new student
    public boolean registerStudent(Student student) {
        String query = "INSERT INTO students (full_name, roll_number, gender, department_id, year_id, contact_number, email, hostel_id, room_number, check_in, guardian_name, guardian_contact, food_id) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getRollNumber());
            ps.setString(3, student.getGender());
            ps.setInt(4, student.getDepartmentId());
            ps.setInt(5, student.getYearId());
            ps.setString(6, student.getContact());
            ps.setString(7, student.getEmail());
            ps.setInt(8, student.getHostelId());
            ps.setString(9, student.getRoomNumber());
            ps.setTimestamp(10, student.getCheckIn());
            ps.setString(11, student.getGuardianName());
            ps.setString(12, student.getGuardianContact());
            ps.setInt(13, student.getFoodId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    

    // ✅ Get student by roll number
    public Student getStudentByRollNumber(String rollNumber) {
        Student s = null;

        String query = "SELECT s.*, d.department_name, y.year_label, h.hostel_name, f.food_type " +
                       "FROM students s " +
                       "JOIN department_options d ON s.department_id = d.department_id " +
                       "JOIN year_options y ON s.year_id = y.year_id " +
                       "JOIN hostel_options h ON s.hostel_id = h.hostel_id " +
                       "JOIN food_preferences f ON s.food_id = f.food_id " +
                       "WHERE s.roll_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, rollNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Student();
                s.setRollNumber(rs.getString("roll_number"));
                s.setFullName(rs.getString("full_name"));
                s.setGender(rs.getString("gender"));
                s.setDepartmentId(rs.getInt("department_id"));
                s.setDepartment(rs.getString("department_name"));
                s.setYearId(rs.getInt("year_id"));
                s.setYear(rs.getString("year_label"));
                s.setContact(rs.getString("contact_number"));
                s.setEmail(rs.getString("email"));
                s.setHostelId(rs.getInt("hostel_id"));
                s.setHostel(rs.getString("hostel_name"));
                s.setRoomNumber(rs.getString("room_number"));
                s.setCheckIn(rs.getTimestamp("check_in"));
                s.setCheckOut(rs.getTimestamp("check_out"));
                s.setGuardianName(rs.getString("guardian_name"));
                s.setGuardianContact(rs.getString("guardian_contact"));
                s.setFoodId(rs.getInt("food_id"));
                s.setFood(rs.getString("food_type"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    // ✅ Update student
    public boolean updateStudent(Student student) {
        String query = "UPDATE students SET full_name = ?, gender = ?, department_id = ?, year_id = ?, contact_number = ?, email = ?, hostel_id = ?, room_number = ?, guardian_name = ?, guardian_contact = ?, food_id = ?, check_in = ? WHERE roll_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getGender());
            ps.setInt(3, student.getDepartmentId());
            ps.setInt(4, student.getYearId());
            ps.setString(5, student.getContact());
            ps.setString(6, student.getEmail());
            ps.setInt(7, student.getHostelId());
            ps.setString(8, student.getRoomNumber());
            ps.setString(9, student.getGuardianName());
            ps.setString(10, student.getGuardianContact());
            ps.setInt(11, student.getFoodId());
            ps.setTimestamp(12, student.getCheckIn());
            ps.setString(13, student.getRollNumber());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();  // Log full error in console
        }

        return false;
    }

    public boolean updateCheckInAndCheckOut(String rollNumber, Timestamp checkIn, Timestamp checkOut) {
        String query = "UPDATE students SET check_in = ?, check_out = ? WHERE roll_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setTimestamp(1, checkIn);
            ps.setTimestamp(2, checkOut);
            ps.setString(3, rollNumber);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✅ Delete student
    public boolean deleteStudent(String rollNumber) {
        String sql = "DELETE FROM students WHERE roll_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNumber);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Department dropdown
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

    // ✅ Year dropdown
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

    // ✅ Hostel dropdown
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

    // ✅ Food dropdown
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
