package uz.cherevichenkosn.cafeordersystem.service;
import org.springframework.stereotype.Service;
import uz.cherevichenkosn.cafeordersystem.entity.Dish;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishService;
import uz.cherevichenkosn.cafeordersystem.repository.DishRepository;

import java.util.List;

@Service
public class DishService implements IDishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @Override
    public Dish addDish(Dish dish) {
        if (dishRepository.findDishByName(dish.getNameDish()) != null) {
            throw new IllegalArgumentException("Блюдо с таким именем уже существует");
        }
        return dishRepository.save(dish);
    }

    @Override
    public Dish updateDish(Long id, Dish dish) {
        Dish existing = dishRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Блюдо не найдено"));

        if (dish.getNameDish() != null && !dish.getNameDish().isBlank())
            existing.setNameDish(dish.getNameDish());
        if (dish.getPathImage() != null && !dish.getPathImage().isBlank())
            existing.setPathImage(dish.getPathImage());
            existing.setCost(dish.getCost());
            existing.setCount(dish.getCount());

        return dishRepository.save(existing);
    }

    @Override
    public void deleteDish(Long id) {
        if (!dishRepository.existsById(id))
            throw new IllegalArgumentException("Блюдо не найдено");
        dishRepository.deleteById(id);
    }

    @Override
    public void removeDishByName(String name) {
        dishRepository.deleteDishByName(name);
    }

    @Override
    public Dish findDishById(Long id) {
        return dishRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Блюдо не найдено"));
    }

    @Override
    public Dish findDishByName(String name) {
        Dish dish = dishRepository.findDishByName(name);
        if (dish == null) throw new IllegalArgumentException("Блюдо не найдено");
        return dish;
    }

    @Override
    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    @Override
    public List<Dish> sortDishByName() {
        return dishRepository.findAllByOrderByNameAsc();
    }

    @Override
    public List<Dish> sortDishByCost() {
        return dishRepository.findAllByOrderByCostAsc();
    }

    @Override
    public List<Dish> sortDishByAddToMenuDateTime() {
        return dishRepository.findAllByOrderByAddToMenuAsc();
    }

}
