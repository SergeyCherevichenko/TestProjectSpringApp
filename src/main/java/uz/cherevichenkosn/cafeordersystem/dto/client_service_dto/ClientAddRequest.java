package uz.cherevichenkosn.cafeordersystem.dto.client_service_dto;

    public record ClientAddRequest(
            String name,
            String phoneNumber,
            String email,
            String password
    ) {}
