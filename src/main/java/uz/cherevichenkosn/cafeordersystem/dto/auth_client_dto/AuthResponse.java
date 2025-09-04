package uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto;

public record AuthResponse(
        String token,
        AuthClientResponse user
) {}

