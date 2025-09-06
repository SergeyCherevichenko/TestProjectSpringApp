package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.*;

import java.util.List;

public interface IDishFacade {
    DishResponse addDish(DishAddRequest request);
    DishResponse updateDish(Long id, DishUpdateRequest request);
    void deleteDish(Long id);
    void removeDishByName(String name);
    DishResponse findDishById(Long id);
    DishResponse findDishByName(String name);
    List<DishResponse> getAllDishes();
    List<DishResponse> sortDishByName();
    List<DishResponse> sortDishByCost();
    List<DishResponse> sortDishByAddToMenuDateTime();
    DishResponse removeDishById(Long id);
}
