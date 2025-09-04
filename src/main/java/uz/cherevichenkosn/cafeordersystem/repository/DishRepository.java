package uz.cherevichenkosn.cafeordersystem.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import uz.cherevichenkosn.cafeordersystem.entity.Dish;
import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {
    Dish findDishById(Long id);
    Dish findDishByName(String name);
    @Modifying
    @Transactional
    void deleteDishByName(String name);
    void deleteDishById(Long id);

    // Для сортировки
    List<Dish> findAllByOrderByNameAsc();
    List<Dish> findAllByOrderByCostAsc();
    List<Dish> findAllByOrderByAddToMenuAsc();
}
