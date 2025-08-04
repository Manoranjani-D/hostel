package com.hostel.service;

import com.hostel.model.*;

import java.sql.Timestamp;
import java.util.List;

public interface StudentService {
    boolean registerStudent(Student student);
    Student getStudentByRollNumber(String rollNumber);
    boolean updateStudent(Student student);
    boolean updateCheckInAndCheckOut(String rollNumber, Timestamp checkIn, Timestamp checkOut);
    boolean deleteStudent(String rollNumber);

    List<DepartmentOption> getDepartments() throws Exception;
    List<YearOption> getYears() throws Exception;
    List<HostelOption> getHostels() throws Exception;
    List<FoodPreference> getFoodPreferences() throws Exception;
}
