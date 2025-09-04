package uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto;

import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Status;

import java.time.LocalDateTime;
import java.util.List;

public record OrderAdminResponse(
        Long id,
        Long clientId,
        String clientName,
        String clientPhone,
        List<DishResponse> dishes,
        int sum,
        Status status,
        LocalDateTime addOrder,
        LocalDateTime addSystem,
        LocalDateTime changeOrderStatus

) {
}
