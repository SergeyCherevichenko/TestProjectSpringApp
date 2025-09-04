package uz.cherevichenkosn.cafeordersystem.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientRequest;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthClientResponse;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.client_service_dto.ClientAuthorisationRequest;
import uz.cherevichenkosn.cafeordersystem.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/add")
    public ResponseEntity<AuthClientResponse> addClient(@RequestBody AuthClientRequest request) {
        AuthClientResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")

    public ResponseEntity<AuthResponse> login(@RequestBody ClientAuthorisationRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

}
