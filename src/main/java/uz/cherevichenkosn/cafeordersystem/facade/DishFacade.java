package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Dish;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishService;
import uz.cherevichenkosn.cafeordersystem.mapper.DishMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DishFacade {

    private final IDishService dishService;

    public DishResponse addDish(DishAddRequest request) {
        Dish dish = DishMapper.toEntity(request);
        Dish saved = dishService.addDish(dish);
        return DishMapper.toResponse(saved);
    }

    public DishResponse updateDish(Long id, DishUpdateRequest request) {
        Dish dish = DishMapper.toEntity(request);
        Dish updated = dishService.updateDish(id, dish);
        return DishMapper.toResponse(updated);
    }

    public void deleteDish(Long id) {
        dishService.deleteDish(id);
    }

    public void removeDishByName(String name) {
        dishService.removeDishByName(name);
    }

    public DishResponse findDishById(Long id) {
        return DishMapper.toResponse(dishService.findDishById(id));
    }

    public DishResponse findDishByName(String name) {
        return DishMapper.toResponse(dishService.findDishByName(name));
    }

    public List<DishResponse> getAllDishes() {
        return DishMapper.toResponseList(dishService.getAllDishes());
    }

    public List<DishResponse> sortDishByName() {
        return DishMapper.toResponseList(dishService.sortDishByName());
    }

    public List<DishResponse> sortDishByCost() {
        return DishMapper.toResponseList(dishService.sortDishByCost());
    }

    public List<DishResponse> sortDishByAddToMenuDateTime() {
        return DishMapper.toResponseList(dishService.sortDishByAddToMenuDateTime());
    }
    public DishResponse removeDishById(Long id) {
        Dish dish = dishService.findDishById(id); // получаем сущность
        DishResponse response = DishMapper.toResponse(dish); // конвертируем в DTO
        dishService.deleteDish(id); // удаляем
        return response; // возвращаем DTO
    }


}
