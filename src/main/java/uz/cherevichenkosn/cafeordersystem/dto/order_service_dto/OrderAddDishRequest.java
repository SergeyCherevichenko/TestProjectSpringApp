package uz.cherevichenkosn.cafeordersystem.dto.order_service_dto;

public record OrderAddDishRequest(
        Long orderId,
        Long dishId,
        int count
) {
}
