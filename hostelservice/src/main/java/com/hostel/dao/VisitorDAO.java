package com.hostel.dao;

import com.hostel.model.Visitor;
import java.util.List;

public interface VisitorDAO {
    List<Visitor> getAllVisitors();
    List<Visitor> filterVisitors(String department, String year, String hostel,
                                 String fromDate, String toDate,
                                 String studentName, String visitorName, String roomNumber);
    boolean insertVisitor(Visitor visitor);
}
