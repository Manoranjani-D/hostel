package com.hostel.service;

import com.hostel.model.Visitor;
import java.util.List;

public interface VisitorService {
    List<Visitor> getAllVisitors();

    List<Visitor> filterVisitors(
        String department, String year, String hostel,
        String fromDate, String toDate,
        String studentName, String visitorName, String roomNumber
    );

    boolean insertVisitor(Visitor visitor);
}
