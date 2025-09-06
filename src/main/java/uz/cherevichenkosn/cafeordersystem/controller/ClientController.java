package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientFacade;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientFacade clientFacade;

    @PutMapping("/me")
    public ResponseEntity<ClientResponse> updateMyInfo(
            @RequestBody ClientUpdateRequest request,
            Authentication authentication
    ) {
        String username = authentication.getName();
        Long clientId = clientFacade.findIdByUsername(username);
        ClientResponse response = clientFacade.updateClientInfo(clientId, request);
        String newToken = clientFacade.generateNewToken(clientId);

        return ResponseEntity.ok()
                .header("Authorization", "Bearer " + newToken)
                .body(response);
    }
}
