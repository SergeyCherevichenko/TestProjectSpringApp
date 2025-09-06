package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.entity.Client;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientFacade;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientsService;
import uz.cherevichenkosn.cafeordersystem.mapper.ClientMapper;
import uz.cherevichenkosn.cafeordersystem.securityconfig.JwtTokenProvider;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientFacade implements IClientFacade {

    private final IClientsService clientsService;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public ClientResponse updateClientInfo(Long clientId, ClientUpdateRequest request) {
        Client entity = ClientMapper.toEntity(request);
        Client updated = clientsService.updateClient(clientId, entity);
        return ClientMapper.toResponse(updated);
    }

    @Override
    public List<ClientAdminResponse> getAllClients() {
        return clientsService.getAllClients().stream()
                .map(ClientMapper::toAdminResponse)
                .toList();
    }

    @Override
    public ClientAdminResponse getClientById(Long id) {
        return ClientMapper.toAdminResponse(clientsService.getClientById(id));
    }

    @Override
    public ClientAdminResponse addClient(ClientAddRequest request) {
        Client entity = ClientMapper.toEntity(request);
        Client saved = clientsService.addClient(entity);
        return ClientMapper.toAdminResponse(saved);
    }

    @Override
    public ClientAdminResponse updateClientByAdmin(Long id, ClientUpdateRequest request) {
        Client entity = ClientMapper.toEntity(request);
        Client updated = clientsService.updateClient(id, entity);
        return ClientMapper.toAdminResponse(updated);
    }

    @Override
    public void deleteClient(Long id) {
        clientsService.deleteClient(id);
    }

    @Override
    public Long findIdByUsername(String username) {
        return clientsService.findIdByUsername(username);
    }

    @Override
    public String generateNewToken(Long clientId) {
        Client client = clientsService.getAuthClientById(clientId);
        AuthClientResponse dto = new AuthClientResponse(
                client.getId(),
                client.getName(),
                client.getPhoneNumber(),
                client.getEmail(),
                client.isAdmin()
        );
        return jwtTokenProvider.generateToken(dto.id(), dto.email(), dto.admin());
    }
}
