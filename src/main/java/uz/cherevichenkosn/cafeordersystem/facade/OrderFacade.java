package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderService;
import uz.cherevichenkosn.cafeordersystem.mapper.OrderMapper;
import uz.cherevichenkosn.cafeordersystem.mapper.OrderAdminMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderFacade {

    private final IOrderService orderService;

    // клиентские операции
    public OrderResponse createOrder(OrderCreateRequest request, Long clientId) {
        var order = orderService.createOrder(clientId);
        return OrderMapper.toResponse(order);
    }

    public OrderResponse addDishToOrder(OrderAddDishRequest request) {
        var order = orderService.addDishToOrder(request.orderId(), request.dishId(), request.count());
        return OrderMapper.toResponse(order);
    }

    public OrderResponse removeDishFromOrder(OrderRemoveDishRequest request) {
        var order = orderService.removeDishFromOrder(request.orderId(), request.dishId());
        return OrderMapper.toResponse(order);
    }

    public List<OrderResponse> getClientOrders(Long clientId) {
        return orderService.getClientOrders(clientId).stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    // админские операции
    public List<OrderAdminResponse> getAllOrders() {
        return orderService.getAllOrders().stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    public List<OrderAdminResponse> getOrdersByStatus(Status status) {
        return orderService.getOrdersByStatus(status).stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    public List<OrderAdminResponse> getOrdersByClient(Long clientId) {
        return orderService.getOrdersByClient(clientId).stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    public OrderAdminResponse updateOrderStatus(Long orderId, Status status) {
        var order = orderService.updateOrderStatus(orderId, status);
        return OrderAdminMapper.toAdminResponse(order);
    }

    public void deleteOrder(Long orderId) {
        orderService.deleteOrder(orderId);
    }

    public void deleteOrder(Long orderId, Long clientId) {
        orderService.deleteOrder(orderId, clientId);
    }
}
