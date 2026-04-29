package com.re.bai3.repository;

import com.re.bai3.model.Food;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FoodRepository {
    private final List<Food> foods;

    public FoodRepository() {
        this.foods = new ArrayList<>();
    }

    public List<Food> findAllFoods(){
        return foods;
    }

    public void addFood(Food food) {
        foods.add(food);
    }
}
