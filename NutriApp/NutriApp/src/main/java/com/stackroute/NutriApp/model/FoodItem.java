package com.stackroute.NutriApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

// Model class for FoodItem
@Entity
public class FoodItem {
// need itemid , integer primarykey, itemname , description, calories
    // generate getters and setters and constructor with and without parameter
    // generate tostring method
    @Id
    private int itemId;
    private String itemName;
    private String description;
    private int calories;
    public FoodItem() {
    }
    public FoodItem(int itemId, String itemName, String description, int calories) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.calories = calories;
    }
    public int getItemId() {
        return itemId;
    }
    public void setItemId(int itemId) {
        this.itemId = itemId;
    }
    public String getItemName() {
        return itemName;
    }
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public int getCalories() {
        return calories;
    }
    public void setCalories(int calories) {
        this.calories = calories;
    }
    @Override
    public String toString() {
        return "FoodItem [itemId=" + itemId + ", itemName=" + itemName + ", description=" + description + ", calories="
                + calories + "]";
    }

}
