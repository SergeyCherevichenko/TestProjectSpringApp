package uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto;

public record ClientAdminResponse(
        Long id,
        String name,
        String phoneNumber,
        String email

) {
}
