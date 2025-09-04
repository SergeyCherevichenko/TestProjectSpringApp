package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.entity.Dish;

import java.util.List;

public interface IDishService {
    Dish addDish(Dish dish);
    Dish updateDish(Long id, Dish dish);
    void deleteDish(Long id);
    void removeDishByName(String name);
    Dish findDishById(Long id);
    Dish findDishByName(String name);
    List<Dish> getAllDishes();
    List<Dish> sortDishByName();
    List<Dish> sortDishByCost();
    List<Dish> sortDishByAddToMenuDateTime();
}

