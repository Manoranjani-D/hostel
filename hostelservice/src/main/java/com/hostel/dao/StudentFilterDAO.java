package com.hostel.dao;

import com.hostel.model.Student;
import java.util.List;

public interface StudentFilterDAO {
    List<Student> getFilteredStudents(
        String departmentId,
        String yearId,
        String hostelId,
        String foodId,
        String checkIn,
        String roomNumber,
        String searchTerm
    );
}
