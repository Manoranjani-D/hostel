package com.hostel.serveimp;

import com.hostel.service.HostelService;
import com.hostel.dao.HostelDAO;

import java.util.List;

public class HostelServiceImpl implements HostelService {

    private final HostelDAO hostelDAO;

    public HostelServiceImpl(HostelDAO hostelDAO) {
        this.hostelDAO = hostelDAO;
    }

    @Override
    public List<String> getAllHostelNames() {
        return hostelDAO.getAllHostelNames();
    }
}
