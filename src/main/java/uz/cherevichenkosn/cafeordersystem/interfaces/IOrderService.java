package uz.cherevichenkosn.cafeordersystem.interfaces;

import uz.cherevichenkosn.cafeordersystem.entity.Order;
import uz.cherevichenkosn.cafeordersystem.entity.Status;

import java.util.List;

public interface IOrderService {
    Order createOrder(Long clientId);
    Order addDishToOrder(Long orderId, Long dishId, int count);
    Order removeDishFromOrder(Long orderId, Long dishId);
    List<Order> getClientOrders(Long clientId);
    List<Order> getAllOrders();
    List<Order> getOrdersByStatus(Status status);
    List<Order> getOrdersByClient(Long clientId);
    Order updateOrderStatus(Long orderId, Status status);
    void deleteOrder(Long orderId);
    void deleteOrder(Long orderId, Long clientId);
}
