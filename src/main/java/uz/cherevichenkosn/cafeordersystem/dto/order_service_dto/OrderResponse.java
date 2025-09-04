package uz.cherevichenkosn.cafeordersystem.dto.order_service_dto;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Status;

import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        Long clientId,
        List<DishResponse> dishes,
        int sum,
        Status status,
        LocalDateTime addOrder,
        LocalDateTime addSystem,
        LocalDateTime changeOrderStatus
) {
}

