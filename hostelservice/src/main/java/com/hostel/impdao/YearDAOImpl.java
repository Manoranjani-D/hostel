package com.hostel.impdao;
import com.hostel.dao.YearDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class YearDAOImpl implements YearDAO {
    private Connection conn;

    public YearDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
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
