package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientFacade;

import java.util.List;

@RestController
@RequestMapping("/api/admin/clients")
@RequiredArgsConstructor
public class AdminClientController {

    private final IClientFacade clientFacade;

    @PostMapping
    public ClientAdminResponse addClient(@RequestBody ClientAddRequest request) {
        return clientFacade.addClient(request);
    }

    @GetMapping
    public List<ClientAdminResponse> getAllClients() {
        return clientFacade.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientAdminResponse getClient(@PathVariable Long id) {
        return clientFacade.getClientById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientFacade.deleteClient(id);
    }

    @PutMapping("/{id}")
    public ClientAdminResponse updateClient(
            @PathVariable Long id,
            @RequestBody ClientUpdateRequest request
    ) {
        return clientFacade.updateClientByAdmin(id, request);
    }
}
