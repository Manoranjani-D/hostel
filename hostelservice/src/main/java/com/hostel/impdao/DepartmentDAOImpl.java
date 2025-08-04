package com.hostel.impdao;

import com.hostel.dao.DepartmentDAO;
import java.sql.*;
import java.util.*;

public class DepartmentDAOImpl implements DepartmentDAO {
    private Connection conn;

    public DepartmentDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<String> getAllDepartments() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT department_name FROM department_options ORDER BY department_name";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("department_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
