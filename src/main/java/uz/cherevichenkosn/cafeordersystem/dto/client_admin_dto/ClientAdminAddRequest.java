package uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto;

public record ClientAdminAddRequest(
        String name,
        String phoneNumber,
        String email,
        String password

) {
}
