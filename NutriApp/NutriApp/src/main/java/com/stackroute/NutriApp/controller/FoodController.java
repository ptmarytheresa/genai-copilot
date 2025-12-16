package com.stackroute.NutriApp.controller;

import com.stackroute.NutriApp.model.FoodItem;
import com.stackroute.NutriApp.service.FoodService;
import com.stackroute.NutriApp.exception.IdAlreadyExistException;
import com.stackroute.NutriApp.exception.IdNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
public class FoodController {

    private final FoodService foodService;

    @Autowired
    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping
    public ResponseEntity<FoodItem> addFoodItem(@RequestBody FoodItem foodItem) throws IdAlreadyExistException {
        FoodItem createdFoodItem = foodService.addFoodItem(foodItem);
        return new ResponseEntity<>(createdFoodItem, HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> updateFoodItem(@PathVariable int id, @RequestBody FoodItem foodItem) throws IdNotFoundException {
        foodItem.setItemId(id);
        FoodItem updatedFoodItem = foodService.updateFoodItem(foodItem);
        return new ResponseEntity<>(updatedFoodItem, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodItem(@PathVariable int id) throws IdNotFoundException {
        foodService.deleteFoodItem(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getFoodItemById(@PathVariable int id) throws IdNotFoundException {
        FoodItem foodItem = foodService.getFoodItemById(id);
        return new ResponseEntity<>(foodItem, HttpStatus.OK);
    }

    @GetMapping("/name/{itemName}")
    public ResponseEntity<List<FoodItem>> getFoodItemsByName(@PathVariable String itemName) {
        List<FoodItem> foodItems = foodService.getFoodItemsByName(itemName);
        return new ResponseEntity<>(foodItems, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoodItems() {
        List<FoodItem> foodItems = foodService.getAllFoodItems();
        return new ResponseEntity<>(foodItems, HttpStatus.OK);
    }
}