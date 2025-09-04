package uz.cherevichenkosn.cafeordersystem.mapper;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Order;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.OrderCreateRequest;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.OrderResponse;
import java.util.List;
import java.util.stream.Collectors;

public  class OrderMapper {


    public static Order toEntity(OrderCreateRequest req) {
        Order order = new Order();
        order.setStatus(Status.NEW_ORDER);
        return order;
    }


    public static OrderResponse toResponse(Order order) {
        List<DishResponse> dishes = order.getOrderDishes().stream()
                .map(dish -> new DishResponse(
                        dish.getId(),
                        dish.getNameDish(),
                        dish.getPathImage(),
                        dish.getCost(),
                        1   // сейчас у тебя ManyToMany, значит count всегда 1
                ))
                .collect(Collectors.toList());

        int sum = dishes.stream()
                .mapToInt(d -> d.cost() * d.count())
                .sum();

        return new OrderResponse(
                order.getId(),
                order.getClient().getId(),
                dishes,
                sum,
                order.getStatus(),
                order.getAddOrder(),
                order.getAddSystem(),
                order.getChangeOrderStatus()
        );
    }
}
