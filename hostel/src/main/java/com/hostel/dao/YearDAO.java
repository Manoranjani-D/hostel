package com.hostel.dao;

import java.sql.*;
import java.util.*;

public class YearDAO {
    private Connection conn;

    public YearDAO(Connection conn) {
        this.conn = conn;
    }

    public List<String> getAllYears() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT year_label FROM year_options ORDER BY year_id";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("year_label"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
