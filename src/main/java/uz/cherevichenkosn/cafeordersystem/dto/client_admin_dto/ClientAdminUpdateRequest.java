package uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto;

public record ClientAdminUpdateRequest(
        String name,
        String phoneNumber,
        String email

) {
}
