package com.hostel.dao;

import java.sql.*;
import java.util.*;

public class HostelDAO {
    private Connection conn;

    public HostelDAO(Connection conn) {
        this.conn = conn;
    }

    public List<String> getAllHostelNames() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT hostel_name FROM hostel_options ORDER BY hostel_name";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("hostel_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
