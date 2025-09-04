package uz.cherevichenkosn.cafeordersystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.cherevichenkosn.cafeordersystem.entity.Order;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import uz.cherevichenkosn.cafeordersystem.repository.ClientRepository;
import uz.cherevichenkosn.cafeordersystem.repository.DishRepository;
import uz.cherevichenkosn.cafeordersystem.repository.OrderRepository;
import uz.cherevichenkosn.cafeordersystem.interfaces.IOrderService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final DishRepository dishRepository;

    @Override
    public Order createOrder(Long clientId) {
        var client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клиент не найден"));

        var order = new Order();
        order.setClient(client);
        order.setStatus(Status.NEW_ORDER);

        return orderRepository.save(order);
    }

    @Override
    public Order addDishToOrder(Long orderId, Long dishId, int count) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));

        if (order.getStatus() != Status.NEW_ORDER) {
            throw new RuntimeException("Нельзя добавлять блюда в заказ со статусом " + order.getStatus());
        }

        var dish = dishRepository.findById(dishId)
                .orElseThrow(() -> new RuntimeException("Блюдо не найдено"));

        for (int i = 0; i < Math.max(0, count); i++) {
            order.addDishInOrder(dish);
        }

        return orderRepository.save(order);
    }

    @Override
    public Order removeDishFromOrder(Long orderId, Long dishId) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));

        if (order.getStatus() != Status.NEW_ORDER) {
            throw new RuntimeException("Нельзя удалять блюда из заказа со статусом " + order.getStatus());
        }

        var dishToRemove = order.getOrderDishes().stream()
                .filter(d -> d.getId().equals(dishId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Блюдо не найдено в заказе"));

        order.getOrderDishes().remove(dishToRemove);
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getClientOrders(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getOrdersByStatus(Status status) {
        return orderRepository.findAll().stream()
                .filter(order -> order.getStatus() == status)
                .toList();
    }

    @Override
    public List<Order> getOrdersByClient(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }

    @Override
    public Order updateOrderStatus(Long orderId, Status newStatus) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    @Override
    public void deleteOrder(Long orderId) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        if (order.getStatus() != Status.NEW_ORDER) {
            throw new RuntimeException("Удалять можно только заказы в статусе NEW_ORDER");
        }
        orderRepository.delete(order);
    }

    @Override
    public void deleteOrder(Long orderId, Long clientId) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));

        if (!order.getClient().getId().equals(clientId)) {
            throw new RuntimeException("Нет доступа к заказу другого клиента");
        }

        if (order.getStatus() != Status.NEW_ORDER) {
            throw new RuntimeException("Удалять можно только заказы в статусе NEW_ORDER");
        }

        orderRepository.delete(order);
    }
}
