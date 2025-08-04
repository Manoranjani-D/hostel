package com.hostel.impdao;

import com.hostel.dao.FoodDAO;
import com.hostel.model.FoodPreference;
import com.hostel.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDAOImpl implements FoodDAO {

    @Override
    public List<FoodPreference> getAllFoodPreferences() {
        List<FoodPreference> list = new ArrayList<>();
        String sql = "SELECT * FROM food_preferences ORDER BY food_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FoodPreference fp = new FoodPreference();
                fp.setFoodId(rs.getInt("food_id"));
                fp.setFoodType(rs.getString("food_type"));
                list.add(fp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
