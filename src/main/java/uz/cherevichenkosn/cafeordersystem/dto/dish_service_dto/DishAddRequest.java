package uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto;

public record DishAddRequest(
        String nameDish,
        String pathImage,
        int cost,
        int count
) {
}
