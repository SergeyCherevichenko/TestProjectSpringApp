package uz.cherevichenkosn.cafeordersystem.dto.client_service_dto;

import java.util.List;

public record PrintInfoAllClientsResponse(
        List<ClientResponse> clients
) {}
