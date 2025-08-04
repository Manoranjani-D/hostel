package com.hostel.serveimp;

import com.hostel.service.FoodService;
import com.hostel.dao.FoodDAO;
import com.hostel.model.FoodPreference;

import java.util.List;

public class FoodServiceImpl implements FoodService {

    private final FoodDAO foodDAO;

    public FoodServiceImpl(FoodDAO foodDAO) {
        this.foodDAO = foodDAO;
    }

    @Override
    public List<FoodPreference> getAllFoodPreferences() {
        return foodDAO.getAllFoodPreferences();
    }
}
