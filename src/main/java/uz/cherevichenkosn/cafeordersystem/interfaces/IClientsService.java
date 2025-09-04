package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;

import java.util.List;

public interface IClientsService {
    ClientAdminResponse addClient(ClientAddRequest request);
    Long findIdByUsername(String username);
    ClientResponse updateClientInfo(Long clientId, ClientUpdateRequest request);
    List<ClientAdminResponse> getAllClients();
    ClientAdminResponse getClientById(Long id);
    void deleteClient(Long id);
    ClientAdminResponse updateClientByAdmin(Long id, ClientUpdateRequest request);
    AuthClientResponse getAuthClientById(Long clientId);
}
