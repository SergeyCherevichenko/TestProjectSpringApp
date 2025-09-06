package uz.cherevichenkosn.cafeordersystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import uz.cherevichenkosn.cafeordersystem.interfaces.IDishFacade;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
@RequiredArgsConstructor
public class DishController {

    private final IDishFacade dishFacade;

    @GetMapping("/{id}")
    public ResponseEntity<DishResponse> getDishById(@PathVariable Long id) {
        return ResponseEntity.ok(dishFacade.findDishById(id));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<DishResponse> getDishByName(@PathVariable String name) {
        return ResponseEntity.ok(dishFacade.findDishByName(name));
    }

    @GetMapping("/all")
    public ResponseEntity<List<DishResponse>> getAllDishes() {
        return ResponseEntity.ok(dishFacade.getAllDishes());
    }
}
