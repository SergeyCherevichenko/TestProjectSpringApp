package uz.cherevichenkosn.cafeordersystem.service;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientRequest;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAuthorisationRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Client;
import uz.cherevichenkosn.cafeordersystem.mapper.AuthMapper;
import uz.cherevichenkosn.cafeordersystem.repository.ClientRepository;
import uz.cherevichenkosn.cafeordersystem.securityconfig.JwtTokenProvider;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final ClientRepository clientRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthClientResponse register(AuthClientRequest request) {
        if (clientRepository.existsByEmail(request.email()) || clientRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new RuntimeException("Клиент с такими данными уже существует");
        }
        String encodedPassword = passwordEncoder.encode(request.password());
        Client client = AuthMapper.toEntity(request, encodedPassword);
        Client savedClient = clientRepository.save(client);
        return AuthMapper.toResponse(savedClient);

    }

    public AuthResponse login(ClientAuthorisationRequest request) {
        Optional<Client> clientOpt = clientRepository.findByEmail(request.email());

        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Клиент с таким email не найден");
        }

        Client client = clientOpt.get();

        if (!passwordEncoder.matches(request.password(), client.getPassword())) {
            throw new RuntimeException("Неверный пароль");
        }

        String token = jwtTokenProvider.generateToken(client.getId(), client.getEmail(), client.isAdmin());

        return AuthMapper.toResponseWithToken(token, AuthMapper.toResponse(client));
    }



}
