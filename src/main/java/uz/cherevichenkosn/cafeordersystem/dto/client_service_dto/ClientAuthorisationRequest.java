package uz.cherevichenkosn.cafeordersystem.dto.client_service_dto;

public record ClientAuthorisationRequest(
        String email,
        String password
) {
}
