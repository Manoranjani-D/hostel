package com.hostel.serveimp;

import com.hostel.dao.StudentFilterDAO;
import com.hostel.impdao.StudentFilterDAOImpl;
import com.hostel.model.Student;
import com.hostel.service.StudentFilterService;

import java.util.List;

public class StudentFilterServiceImpl implements StudentFilterService {

    private final StudentFilterDAO studentFilterDAO;

    public StudentFilterServiceImpl() {
        this.studentFilterDAO = new StudentFilterDAOImpl();
    }

    @Override
    public List<Student> getFilteredStudents(
            String departmentId,
            String yearId,
            String hostelId,
            String foodId,
            String checkIn,
            String roomNumber,
            String searchTerm
    ) {
        return studentFilterDAO.getFilteredStudents(
            departmentId, yearId, hostelId, foodId, checkIn, roomNumber, searchTerm
        );
    }
}
