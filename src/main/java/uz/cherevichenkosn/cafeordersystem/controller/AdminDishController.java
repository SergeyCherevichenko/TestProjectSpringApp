package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishAddRequest;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishFacade;

import java.util.List;

@RestController
@RequestMapping("/api/admin/dishes")
@RequiredArgsConstructor
public class AdminDishController {

    private final IDishFacade dishFacade;

    @PostMapping
    public DishResponse addDish(@RequestBody DishAddRequest request) {
        return dishFacade.addDish(request);
    }

    @PutMapping("/{id}")
    public DishResponse updateDish(
            @PathVariable Long id,
            @RequestBody DishUpdateRequest request
    ) {
        return dishFacade.updateDish(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteDish(@PathVariable Long id) {
        dishFacade.deleteDish(id);
    }

    @GetMapping
    public List<DishResponse> getAllDishes() {
        return dishFacade.getAllDishes();
    }
}
