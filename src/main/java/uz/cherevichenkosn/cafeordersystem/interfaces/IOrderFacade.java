package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderAdminResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.*;
import uz.cherevichenkosn.cafeordersystem.entity.Status;

import java.util.List;

public interface IOrderFacade {
    OrderResponse createOrder(OrderCreateRequest request, Long clientId);
    OrderResponse addDishToOrder(OrderAddDishRequest request);
    OrderResponse removeDishFromOrder(OrderRemoveDishRequest request);
    List<OrderResponse> getClientOrders(Long clientId);

    List<OrderAdminResponse> getAllOrders();
    List<OrderAdminResponse> getOrdersByStatus(Status status);
    List<OrderAdminResponse> getOrdersByClient(Long clientId);
    OrderAdminResponse updateOrderStatus(Long orderId, Status status);
    void deleteOrder(Long orderId);
    void deleteOrder(Long orderId, Long clientId);
}
