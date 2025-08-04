package com.hostel.serveimp;

import com.hostel.dao.StudentDAO;
import com.hostel.impdao.StudentDAOImpl;
import com.hostel.model.*;
import com.hostel.service.StudentService;
import com.hostel.util.DBConnection;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentDAO studentDAO;

    public StudentServiceImpl() {
        this.studentDAO = new StudentDAOImpl();
    }

    @Override
    public boolean registerStudent(Student student) {
        return studentDAO.registerStudent(student);
    }

    @Override
    public Student getStudentByRollNumber(String rollNumber) {
        return studentDAO.getStudentByRollNumber(rollNumber);
    }

    @Override
    public boolean updateStudent(Student student) {
        return studentDAO.updateStudent(student);
    }

    @Override
    public boolean updateCheckInAndCheckOut(String rollNumber, Timestamp checkIn, Timestamp checkOut) {
        return studentDAO.updateCheckInAndCheckOut(rollNumber, checkIn, checkOut);
    }

    @Override
    public boolean deleteStudent(String rollNumber) {
        return studentDAO.deleteStudent(rollNumber);
    }

    @Override
    public List<DepartmentOption> getDepartments() throws Exception {
        try (Connection conn = DBConnection.getConnection()) {
            return studentDAO.getDepartments(conn);
        }
    }

    @Override
    public List<YearOption> getYears() throws Exception {
        try (Connection conn = DBConnection.getConnection()) {
            return studentDAO.getYears(conn);
        }
    }

    @Override
    public List<HostelOption> getHostels() throws Exception {
        try (Connection conn = DBConnection.getConnection()) {
            return studentDAO.getHostels(conn);
        }
    }

    @Override
    public List<FoodPreference> getFoodPreferences() throws Exception {
        try (Connection conn = DBConnection.getConnection()) {
            return studentDAO.getFoodPreferences(conn);
        }
    }
}
