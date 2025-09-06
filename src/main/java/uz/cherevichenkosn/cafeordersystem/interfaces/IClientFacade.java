package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.*;

import java.util.List;

public interface IClientFacade {

    // пользовательские операции
    ClientResponse updateClientInfo(Long clientId, ClientUpdateRequest request);

    // админские операции
    List<ClientAdminResponse> getAllClients();
    ClientAdminResponse getClientById(Long id);
    ClientAdminResponse addClient(ClientAddRequest request);
    ClientAdminResponse updateClientByAdmin(Long id, ClientUpdateRequest request);
    void deleteClient(Long id);

    Long findIdByUsername(String username);
    String generateNewToken(Long clientId);
}
