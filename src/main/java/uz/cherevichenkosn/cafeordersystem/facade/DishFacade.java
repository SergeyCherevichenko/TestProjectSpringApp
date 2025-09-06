package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.entity.Dish;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishService;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishFacade;
import uz.cherevichenkosn.cafeordersystem.mapper.DishMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DishFacade implements IDishFacade {

    private final IDishService dishService;

    @Override
    public DishResponse addDish(DishAddRequest request) {
        Dish dish = DishMapper.toEntity(request);
        Dish saved = dishService.addDish(dish);
        return DishMapper.toResponse(saved);
    }

    @Override
    public DishResponse updateDish(Long id, DishUpdateRequest request) {
        Dish dish = DishMapper.toEntity(request);
        Dish updated = dishService.updateDish(id, dish);
        return DishMapper.toResponse(updated);
    }

    @Override
    public void deleteDish(Long id) {
        dishService.deleteDish(id);
    }

    @Override
    public void removeDishByName(String name) {
        dishService.removeDishByName(name);
    }

    @Override
    public DishResponse findDishById(Long id) {
        return DishMapper.toResponse(dishService.findDishById(id));
    }

    @Override
    public DishResponse findDishByName(String name) {
        return DishMapper.toResponse(dishService.findDishByName(name));
    }

    @Override
    public List<DishResponse> getAllDishes() {
        return DishMapper.toResponseList(dishService.getAllDishes());
    }

    @Override
    public List<DishResponse> sortDishByName() {
        return DishMapper.toResponseList(dishService.sortDishByName());
    }

    @Override
    public List<DishResponse> sortDishByCost() {
        return DishMapper.toResponseList(dishService.sortDishByCost());
    }

    @Override
    public List<DishResponse> sortDishByAddToMenuDateTime() {
        return DishMapper.toResponseList(dishService.sortDishByAddToMenuDateTime());
    }

    @Override
    public DishResponse removeDishById(Long id) {
        Dish dish = dishService.findDishById(id);
        DishResponse response = DishMapper.toResponse(dish);
        dishService.deleteDish(id);
        return response;
    }
}
