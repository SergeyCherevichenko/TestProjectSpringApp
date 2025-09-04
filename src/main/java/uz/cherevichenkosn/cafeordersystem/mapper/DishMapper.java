package uz.cherevichenkosn.cafeordersystem.mapper;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Dish;

import java.util.List;

public class DishMapper {

    public static Dish toEntity(DishAddRequest request) {
        return new Dish(
                request.nameDish(),
                request.pathImage(),
                request.cost(),
                request.count()
        );
    }

    public static DishResponse toResponse(Dish dish) {
        return new DishResponse(
                dish.getId(),
                dish.getNameDish(),
                dish.getPathImage(),
                dish.getCost(),
                dish.getCount()
        );

    }
    public static Dish toEntity(DishUpdateRequest request) {
        Dish dish = new Dish();
        dish.setNameDish(request.nameDish());
        dish.setPathImage(request.pathImage());
        dish.setCost(request.cost());
        dish.setCount(request.count());
        return dish;
    }
    public static List<DishResponse> toResponseList(List<Dish> dishes) {
        return dishes.stream()
                .map(DishMapper::toResponse)
                .toList();
    }

}
