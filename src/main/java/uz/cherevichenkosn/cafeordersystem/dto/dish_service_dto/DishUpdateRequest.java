package uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto;



    public record DishUpdateRequest(
            String nameDish,
            String pathImage,
            Integer cost,
            Integer count
    ) {}


