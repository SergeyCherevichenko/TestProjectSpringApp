package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderStatusUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderFacade;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
@RequiredArgsConstructor
public class AdminOrderController {

    private final IOrderFacade orderFacade;

    @GetMapping
    public List<OrderAdminResponse> getAllOrders() {
        return orderFacade.getAllOrders();
    }

    @GetMapping("/status/{status}")
    public List<OrderAdminResponse> getOrdersByStatus(@PathVariable Status status) {
        return orderFacade.getOrdersByStatus(status);
    }

    @GetMapping("/client/{clientId}")
    public List<OrderAdminResponse> getOrdersByClient(@PathVariable Long clientId) {
        return orderFacade.getOrdersByClient(clientId);
    }

    @PutMapping("/{orderId}/status")
    public OrderAdminResponse updateOrderStatus(
            @PathVariable Long orderId,
            @RequestBody OrderStatusUpdateRequest request
    ) {
        return orderFacade.updateOrderStatus(orderId, request.status());
    }

    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable Long orderId) {
        orderFacade.deleteOrder(orderId);
    }
}
