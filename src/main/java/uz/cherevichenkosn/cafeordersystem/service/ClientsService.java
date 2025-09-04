package uz.cherevichenkosn.cafeordersystem.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Client;
import uz.cherevichenkosn.cafeordersystem.mapper.ClientMapper;
import uz.cherevichenkosn.cafeordersystem.repository.ClientRepository;
import uz.cherevichenkosn.cafeordersystem.repository.OrderRepository;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientsService;

import java.util.List;

@Service
public class ClientsService implements IClientsService {

    private final ClientRepository clientRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ClientsService(ClientRepository clientRepository, OrderRepository orderRepository) {
        this.clientRepository = clientRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public ClientAdminResponse addClient(ClientAddRequest request) {
        if (clientRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new IllegalArgumentException("Клиент с таким телефоном уже существует");
        }
        String encodedPassword = passwordEncoder.encode(request.password());
        Client client = ClientMapper.toEntity(request, encodedPassword);
        Client saved = clientRepository.save(client);
        return ClientMapper.toAdminResponse(saved);
    }

    @Override
    public Long findIdByUsername(String username) {
        Client client = clientRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
        return client.getId();
    }

    @Override
    public ClientResponse updateClientInfo(Long clientId, ClientUpdateRequest request) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));

        if (request.name() != null) client.setName(request.name());
        if (request.phoneNumber() != null) client.setPhoneNumber(request.phoneNumber());
        if (request.email() != null) client.setEmail(request.email());
        if (request.password() != null) client.setPassword(passwordEncoder.encode(request.password()));

        Client updated = clientRepository.save(client);
        return ClientMapper.toResponse(updated);
    }

    @Override
    public List<ClientAdminResponse> getAllClients() {
        return ClientMapper.toAdminResponseList(clientRepository.findAll());
    }

    @Override
    public ClientAdminResponse getClientById(Long id) {
        var client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
        return ClientMapper.toAdminResponse(client);
    }

    @Override
    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Клиент не найден");
        }
        clientRepository.deleteById(id);
    }

    @Override
    public ClientAdminResponse updateClientByAdmin(Long id, ClientUpdateRequest request) {
        var client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));

        client.setName(request.name());
        client.setPhoneNumber(request.phoneNumber());
        client.setEmail(request.email());

        if (request.password() != null && !request.password().isBlank()) {
            client.setPassword(passwordEncoder.encode(request.password()));
        }

        var saved = clientRepository.save(client);
        return ClientMapper.toAdminResponse(saved);
    }

    @Override
    public AuthClientResponse getAuthClientById(Long clientId) {
        var client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
        return new AuthClientResponse(
                client.getId(),
                client.getName(),
                client.getPhoneNumber(),
                client.getEmail(),
                client.isAdmin()
        );
    }
}
