package uz.cherevichenkosn.cafeordersystem.dto.order_service_dto;

public record OrderRemoveDishRequest(
        Long orderId,
        Long dishId
) {
}
