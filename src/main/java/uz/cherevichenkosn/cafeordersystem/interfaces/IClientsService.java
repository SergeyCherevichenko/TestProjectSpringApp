package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.entity.Client;

import java.util.List;

public interface IClientsService {
    Client addClient(Client client);
    Client updateClient(Long id, Client client);
    List<Client> getAllClients();
    Client getClientById(Long id);
    void deleteClient(Long id);
    Long findIdByUsername(String username);
    Client getAuthClientById(Long clientId);
}
