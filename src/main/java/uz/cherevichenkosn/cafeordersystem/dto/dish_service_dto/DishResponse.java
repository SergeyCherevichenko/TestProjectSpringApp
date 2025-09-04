package uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto;

public record DishResponse(
        Long id,
        String nameDish,
        String pathImage,
        int cost,
        int count
) {
}
