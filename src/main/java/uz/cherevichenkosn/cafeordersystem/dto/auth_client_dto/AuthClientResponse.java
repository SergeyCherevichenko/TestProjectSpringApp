package uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto;

public record AuthClientResponse(
        Long id,
        String name,
        String phoneNumber,
        String email,
        boolean admin
) {
}
