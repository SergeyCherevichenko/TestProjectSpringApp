package uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto;

import uz.cherevichenkosn.cafeordersystem.entity.Status;

public record OrderStatusUpdateRequest(
        Status status
) {
}
