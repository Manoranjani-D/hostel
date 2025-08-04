package com.hostel.dao;

import com.hostel.model.*;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

public interface StudentDAO {
    boolean registerStudent(Student student);
    Student getStudentByRollNumber(String rollNumber);
    boolean updateStudent(Student student);
    boolean updateCheckInAndCheckOut(String rollNumber, Timestamp checkIn, Timestamp checkOut);
    boolean deleteStudent(String rollNumber);

    List<DepartmentOption> getDepartments(Connection conn) throws Exception;
    List<YearOption> getYears(Connection conn) throws Exception;
    List<HostelOption> getHostels(Connection conn) throws Exception;
    List<FoodPreference> getFoodPreferences(Connection conn) throws Exception;
}
