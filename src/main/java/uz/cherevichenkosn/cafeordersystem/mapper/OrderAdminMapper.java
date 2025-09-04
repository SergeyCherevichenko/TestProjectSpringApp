package uz.cherevichenkosn.cafeordersystem.mapper;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Order;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderAdminResponse;
import java.util.List;
import java.util.stream.Collectors;

public class OrderAdminMapper {
    public static OrderAdminResponse toAdminResponse(Order order) {
        List<DishResponse> dishes = order.getOrderDishes().stream()
                .map(dish -> new DishResponse(
                        dish.getId(),
                        dish.getNameDish(),
                        dish.getPathImage(),
                        dish.getCost(),
                        1
                ))
                .collect(Collectors.toList());

        int sum = dishes.stream()
                .mapToInt(d -> d.cost() * d.count())
                .sum();

        return new OrderAdminResponse(
                order.getId(),
                order.getClient().getId(),
                order.getClient().getName(),
                order.getClient().getPhoneNumber(),
                dishes,
                sum,
                order.getStatus(),
                order.getAddOrder(),
                order.getAddSystem(),
                order.getChangeOrderStatus()
        );
    }
}

