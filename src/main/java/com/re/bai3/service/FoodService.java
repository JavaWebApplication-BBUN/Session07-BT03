package com.re.bai3.service;

import com.re.bai3.model.Food;
import com.re.bai3.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {
    private final FoodRepository foodRepository;

    @Autowired
    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public List<Food> getAllFoods(){
        return foodRepository.findAllFoods();
    }

    public void addFood(Food food) {
        foodRepository.addFood(food);
    }
}
