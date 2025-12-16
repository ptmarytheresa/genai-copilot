package com.stackroute.NutriApp.service;
// import the relevant packages
import com.stackroute.NutriApp.exception.IdAlreadyExistException;

import com.stackroute.NutriApp.exception.IdNotFoundException;
import com.stackroute.NutriApp.model.FoodItem;
import java.util.List;

public interface FoodService {

    // give method signatures for addFoodItem, updateFoodItem, deleteFoodItem, getFoodItemById, getFoodItemsByName throw exceptions
    //wherever applicable
    FoodItem addFoodItem(FoodItem foodItem) throws IdAlreadyExistException;
    FoodItem updateFoodItem(FoodItem foodItem) throws IdNotFoundException;
    boolean deleteFoodItem(int id) throws IdNotFoundException;
    FoodItem getFoodItemById(int id) throws IdNotFoundException;
    List<FoodItem> getFoodItemsByName(String itemName);

    List<FoodItem> getAllFoodItems();

}
