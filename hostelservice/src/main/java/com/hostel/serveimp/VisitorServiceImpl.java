package com.hostel.serveimp;

import com.hostel.dao.VisitorDAO;
import com.hostel.impdao.VisitorDAOImpl;
import com.hostel.model.Visitor;
import com.hostel.service.VisitorService;
import com.hostel.util.DBConnection;

import java.sql.Connection;
import java.util.Collections;
import java.util.List;

public class VisitorServiceImpl implements VisitorService {
    private final VisitorDAO visitorDAO;

    public VisitorServiceImpl() {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace(); // Log error or handle it appropriately
        }
        this.visitorDAO = new VisitorDAOImpl(conn);
    }

    @Override
    public List<Visitor> getAllVisitors() {
        if (visitorDAO == null) return Collections.emptyList();
        return visitorDAO.getAllVisitors();
    }

    @Override
    public List<Visitor> filterVisitors(String department, String year, String hostel,
                                        String fromDate, String toDate,
                                        String studentName, String visitorName, String roomNumber) {
        if (visitorDAO == null) return Collections.emptyList();
        return visitorDAO.filterVisitors(department, year, hostel, fromDate, toDate, studentName, visitorName, roomNumber);
    }

    @Override
    public boolean insertVisitor(Visitor visitor) {
        if (visitorDAO == null) return false;
        return visitorDAO.insertVisitor(visitor);
    }
}
