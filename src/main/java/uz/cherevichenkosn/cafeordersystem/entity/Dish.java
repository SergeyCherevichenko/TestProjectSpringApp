package uz.cherevichenkosn.cafeordersystem.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name ="dishes")
public class Dish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false,unique = true)
    private String pathImage;

    @Column(nullable = false)
    private int cost;

    @Column(nullable = false)
    private int count;

    @Column(nullable = false)
    private LocalDateTime addToMenu = LocalDateTime.now();

    @ManyToMany(mappedBy = "orderDishes")
    private List<Order> orders = new ArrayList<>();


    public void setPathImage(String pathImage) {
        this.pathImage = pathImage;
    }

    public Dish(String nameDish, String pathImage, int cost, int count) {
        this.name = nameDish;
        this.pathImage = pathImage;
        this.cost = cost;
        this.count = count;

    }


    public Dish() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long idDish) {
        this.id = idDish;
    }

    public String getNameDish() {
        return name;
    }

    public void setNameDish(String nameDish) {
        this.name = nameDish;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getPathImage() {
        return pathImage;
    }

    public LocalDateTime getAddToMenu() {
        return addToMenu;
    }



    @Override
    public String toString() {
        return String.format("Блюдо: %-15s | Цена: %d | Кол-во: %d | Добавлено: %s",
                name, cost, count, addToMenu.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
    }
}




