package com.hostel.serveimp;

import com.hostel.service.YearService;
import com.hostel.dao.YearDAO;

import java.util.List;

public class YearServiceImpl implements YearService {

    private final YearDAO yearDAO;

    public YearServiceImpl(YearDAO yearDAO) {
        this.yearDAO = yearDAO;
    }

    @Override
    public List<String> getAllYears() {
        return yearDAO.getAllYears();
    }
}
