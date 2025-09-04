package uz.cherevichenkosn.cafeordersystem.dto.client_service_dto;

public record ClientResponse(
        Long id,
        String name,
        String phoneNumber,
        String email
) {
}
