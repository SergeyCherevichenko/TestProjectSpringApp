package uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto;

public record AuthClientRequest(
        String name,
        String phoneNumber,
        String email,
        String password
) {
}
