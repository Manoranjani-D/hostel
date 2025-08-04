package com.hostel.serveimp;

import com.hostel.service.DepartmentService;
import com.hostel.dao.DepartmentDAO;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentDAO departmentDAO;

    public DepartmentServiceImpl(DepartmentDAO departmentDAO) {
        this.departmentDAO = departmentDAO;
    }

    @Override
    public List<String> getAllDepartments() {
        return departmentDAO.getAllDepartments();
    }
}
