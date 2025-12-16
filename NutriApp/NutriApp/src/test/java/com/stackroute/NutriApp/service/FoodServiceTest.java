package com.stackroute.NutriApp.service;
// import the necessary packages
import com.stackroute.NutriApp.exception.IdAlreadyExistException;
import com.stackroute.NutriApp.model.FoodItem;
import com.stackroute.NutriApp.repo.FoodRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FoodServiceTest {
    //need success and failure test cases
// for service class FoodService, use mockito
// to mock the repository layer
// builiding unit test cases for addFoodItem, getAllFoodItems

    @Mock
    private FoodRepository foodRepository;

    @InjectMocks
    private FoodServiceImpl foodService;

    private FoodItem foodItem1;
    private FoodItem foodItem2;
    private List<FoodItem> foodItemList;
    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        foodItem1 = new FoodItem(1, "Apple", "Fruit", 52);
        foodItem2 = new FoodItem(2, "Banana", "Fruit", 89);
        foodItemList = Arrays.asList(foodItem1, foodItem2);
    }

    @Test
    public void testAddFoodItemSuccess() throws IdAlreadyExistException {
        when(foodRepository.existsById(foodItem1.getItemId())).thenReturn(false);
        when(foodRepository.save(foodItem1)).thenReturn(foodItem1);

        FoodItem result = foodService.addFoodItem(foodItem1);
        assertEquals(foodItem1, result);
        verify(foodRepository, times(1)).save(foodItem1);
    }
    @Test
    public void testAddFoodItemFailure_IdAlreadyExistException() {
        when(foodRepository.existsById(foodItem1.getItemId())).thenReturn(true);

        assertThrows(IdAlreadyExistException.class, () -> {
            foodService.addFoodItem(foodItem1);
        });
        verify(foodRepository, never()).save(any(FoodItem.class));
    }
    @Test
    public void testGetAllFoodItemsSuccess() {
        when(foodRepository.findAll()).thenReturn(foodItemList);

        List<FoodItem> result = foodService.getAllFoodItems();
        assertEquals(foodItemList, result);
        verify(foodRepository, times(1)).findAll();
    }


}
