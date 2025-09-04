package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientsService;
import uz.cherevichenkosn.cafeordersystem.securityconfig.JwtTokenProvider;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientFacade {

    private final IClientsService clientsService;
    private final JwtTokenProvider jwtTokenProvider;

    // пользовательские операции
    public ClientResponse updateClientInfo(Long clientId, ClientUpdateRequest request) {
        return clientsService.updateClientInfo(clientId, request);
    }

    // админские операции
    public List<ClientAdminResponse> getAllClients() {
        return clientsService.getAllClients();
    }

    public ClientAdminResponse getClientById(Long id) {
        return clientsService.getClientById(id);
    }

    public ClientAdminResponse addClient(ClientAddRequest request) {
        return clientsService.addClient(request);
    }

    public ClientAdminResponse updateClientByAdmin(Long id, ClientUpdateRequest request) {
        return clientsService.updateClientByAdmin(id, request);
    }

    public void deleteClient(Long id) {
        clientsService.deleteClient(id);
    }

    public Long findIdByUsername(String username) {
        return clientsService.findIdByUsername(username);
    }

    public String generateNewToken(Long clientId) {
        AuthClientResponse clientDto = clientsService.getAuthClientById(clientId);
        return jwtTokenProvider.generateToken(clientDto.id(), clientDto.email(), clientDto.admin());
    }
}
