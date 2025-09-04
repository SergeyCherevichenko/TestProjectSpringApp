package uz.cherevichenkosn.cafeordersystem.mapper;

import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientRequest;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.entity.Client;

public class AuthMapper {

    public static Client toEntity(AuthClientRequest request, String encodedPassword) {
        Client client = new Client();
        client.setName(request.name());
        client.setPhoneNumber(request.phoneNumber());
        client.setEmail(request.email());
        client.setPassword(encodedPassword);
        return client;
    }


    public static AuthClientResponse toResponse(Client client) {
        return new AuthClientResponse(
                client.getId(),
                client.getName(),
                client.getPhoneNumber(),
                client.getEmail(),
                client.isAdmin()
        );

    }

    public static AuthResponse toResponseWithToken(String token,AuthClientResponse authClientResponse){
        return new AuthResponse(
                token,
                authClientResponse
        );
    }
}
