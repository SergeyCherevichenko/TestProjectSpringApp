package uz.cherevichenkosn.cafeordersystem.mapper;

import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_admin_dto.ClientAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Client;

import java.util.List;

public class ClientMapper {

    // ====== обычные пользователи ======
    public static Client toEntity(ClientAddRequest request) {
        Client client = new Client();
        client.setName(request.name());
        client.setPhoneNumber(request.phoneNumber());
        client.setEmail(request.email());
        client.setPassword(request.password());
        return client;
    }

    public static Client toEntity(ClientUpdateRequest request) {
        Client client = new Client();
        client.setName(request.name());
        client.setPhoneNumber(request.phoneNumber());
        client.setEmail(request.email());
        client.setPassword(request.password());
        return client;
    }

    public static ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getName(),
                client.getPhoneNumber(),
                client.getEmail()
        );
    }

    public static List<ClientResponse> toResponseList(List<Client> clients) {
        return clients.stream()
                .map(ClientMapper::toResponse)
                .toList();
    }

    // ====== для админа ======
    public static Client toEntity(ClientAdminAddRequest request) {
        Client client = new Client();
        client.setName(request.name());
        client.setPhoneNumber(request.phoneNumber());
        client.setEmail(request.email());
        client.setPassword(request.password());
        return client;
    }

    public static ClientAdminResponse toAdminResponse(Client client) {
        return new ClientAdminResponse(
                client.getId(),
                client.getName(),
                client.getPhoneNumber(),
                client.getEmail()
        );
    }

    public static List<ClientAdminResponse> toAdminResponseList(List<Client> clients) {
        return clients.stream()
                .map(ClientMapper::toAdminResponse)
                .toList();
    }
}
