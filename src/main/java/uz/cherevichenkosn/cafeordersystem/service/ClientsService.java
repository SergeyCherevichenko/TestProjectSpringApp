package uz.cherevichenkosn.cafeordersystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import uz.cherevichenkosn.cafeordersystem.entity.Client;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientsService;
import uz.cherevichenkosn.cafeordersystem.repository.ClientRepository;
import uz.cherevichenkosn.cafeordersystem.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientsService implements IClientsService {

    private final ClientRepository clientRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public Client addClient(Client client) {
        if (clientRepository.existsByPhoneNumber(client.getPhoneNumber())) {
            throw new IllegalArgumentException("Клиент с таким телефоном уже существует");
        }
        client.setPassword(passwordEncoder.encode(client.getPassword()));
        return clientRepository.save(client);
    }

    @Override
    public Client updateClient(Long id, Client newData) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));

        if (newData.getName() != null) client.setName(newData.getName());
        if (newData.getPhoneNumber() != null) client.setPhoneNumber(newData.getPhoneNumber());
        if (newData.getEmail() != null) client.setEmail(newData.getEmail());
        if (newData.getPassword() != null) {
            client.setPassword(passwordEncoder.encode(newData.getPassword()));
        }

        return clientRepository.save(client);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
    }

    @Override
    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Клиент не найден");
        }
        clientRepository.deleteById(id);
    }

    @Override
    public Long findIdByUsername(String username) {
        return clientRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"))
                .getId();
    }

    @Override
    public Client getAuthClientById(Long clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));
    }
}
