package uz.cherevichenkosn.cafeordersystem.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderFacade;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderService;
import uz.cherevichenkosn.cafeordersystem.mapper.OrderMapper;
import uz.cherevichenkosn.cafeordersystem.mapper.OrderAdminMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderFacade implements IOrderFacade {

    private final IOrderService orderService;

    @Override
    public OrderResponse createOrder(OrderCreateRequest request, Long clientId) {
        var order = orderService.createOrder(clientId);
        return OrderMapper.toResponse(order);
    }

    @Override
    public OrderResponse addDishToOrder(OrderAddDishRequest request) {
        var order = orderService.addDishToOrder(request.orderId(), request.dishId(), request.count());
        return OrderMapper.toResponse(order);
    }

    @Override
    public OrderResponse removeDishFromOrder(OrderRemoveDishRequest request) {
        var order = orderService.removeDishFromOrder(request.orderId(), request.dishId());
        return OrderMapper.toResponse(order);
    }

    @Override
    public List<OrderResponse> getClientOrders(Long clientId) {
        return orderService.getClientOrders(clientId).stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    @Override
    public List<OrderAdminResponse> getAllOrders() {
        return orderService.getAllOrders().stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    @Override
    public List<OrderAdminResponse> getOrdersByStatus(Status status) {
        return orderService.getOrdersByStatus(status).stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    @Override
    public List<OrderAdminResponse> getOrdersByClient(Long clientId) {
        return orderService.getOrdersByClient(clientId).stream()
                .map(OrderAdminMapper::toAdminResponse)
                .toList();
    }

    @Override
    public OrderAdminResponse updateOrderStatus(Long orderId, Status status) {
        var order = orderService.updateOrderStatus(orderId, status);
        return OrderAdminMapper.toAdminResponse(order);
    }

    @Override
    public void deleteOrder(Long orderId) {
        orderService.deleteOrder(orderId);
    }

    @Override
    public void deleteOrder(Long orderId, Long clientId) {
        orderService.deleteOrder(orderId, clientId);
    }
}
