package uz.cherevichenkosn.cafeordersystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.cherevichenkosn.cafeordersystem.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByClientId(Long clientId);


}
