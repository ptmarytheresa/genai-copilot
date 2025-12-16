package com.stackroute.NutriApp.repo;

import com.stackroute.NutriApp.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodRepository extends JpaRepository<FoodItem, Integer> {
    // finder method based on itemname field of model class, return a list of fooditems
    List<FoodItem> findByItemName(String itemName);
}
