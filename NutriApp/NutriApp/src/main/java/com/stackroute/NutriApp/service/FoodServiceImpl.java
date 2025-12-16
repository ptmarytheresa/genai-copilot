package com.stackroute.NutriApp.service;

import com.stackroute.NutriApp.repo.FoodRepository;
import com.stackroute.NutriApp.exception.IdAlreadyExistException;
import com.stackroute.NutriApp.exception.IdNotFoundException;
import com.stackroute.NutriApp.model.FoodItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    // Constructor injection for better testability
    public FoodServiceImpl(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public FoodItem addFoodItem(FoodItem foodItem) throws IdAlreadyExistException {
        validateFoodItemIdDoesNotExist(foodItem.getItemId());
        return foodRepository.save(foodItem);
    }

    @Override
    public FoodItem updateFoodItem(FoodItem foodItem) throws IdNotFoundException {
        validateFoodItemIdExists(foodItem.getItemId());
        return foodRepository.save(foodItem);
    }

    @Override
    public boolean deleteFoodItem(int id) throws IdNotFoundException {
        validateFoodItemIdExists(id);
        foodRepository.deleteById(id);
        return true;
    }

    @Override
    public FoodItem getFoodItemById(int id) throws IdNotFoundException {
        return foodRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Food item with id " + id + " not found"));
    }

    @Override
    public List<FoodItem> getFoodItemsByName(String itemName) {
        return foodRepository.findByItemName(itemName);
    }

    @Override
    public List<FoodItem> getAllFoodItems() {
        return foodRepository.findAll();
    }

    // Private helper methods for modularity
    private void validateFoodItemIdExists(int id) throws IdNotFoundException {
        if (!foodRepository.existsById(id)) {
            throw new IdNotFoundException("Food item with id " + id + " not found");
        }
    }

    private void validateFoodItemIdDoesNotExist(int id) throws IdAlreadyExistException {
        if (foodRepository.existsById(id)) {
            throw new IdAlreadyExistException("Food item with id " + id + " already exists");
        }
    }


}