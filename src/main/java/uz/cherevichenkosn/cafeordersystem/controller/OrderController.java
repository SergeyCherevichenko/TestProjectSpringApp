package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.interfaces.IClientFacade;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderFacade;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final IOrderFacade orderFacade;
    private final IClientFacade clientFacade; // для поиска clientId по email

    private Long getClientIdFromAuth(Authentication authentication) {
        String email = authentication.getName();
        return clientFacade.findIdByUsername(email);
    }

    @PostMapping("/create")
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody OrderCreateRequest request,
            Authentication authentication
    ) {
        Long clientId = getClientIdFromAuth(authentication);
        return ResponseEntity.ok(orderFacade.createOrder(request, clientId));
    }

    @PostMapping("/add-dish")
    public ResponseEntity<OrderResponse> addDish(
            @RequestBody OrderAddDishRequest request
    ) {
        return ResponseEntity.ok(orderFacade.addDishToOrder(request));
    }

    @PostMapping("/remove-dish")
    public ResponseEntity<OrderResponse> removeDish(
            @RequestBody OrderRemoveDishRequest request
    ) {
        return ResponseEntity.ok(orderFacade.removeDishFromOrder(request));
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable Long orderId,
            Authentication authentication
    ) {
        Long clientId = getClientIdFromAuth(authentication);
        orderFacade.deleteOrder(orderId, clientId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders(Authentication authentication) {
        Long clientId = getClientIdFromAuth(authentication);
        return ResponseEntity.ok(orderFacade.getClientOrders(clientId));
    }
}
