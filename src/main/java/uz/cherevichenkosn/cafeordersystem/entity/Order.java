package uz.cherevichenkosn.cafeordersystem.entity;


import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    public Client getClient() {
        return client;
    }

    public LocalDateTime getAddSystem() {
        return addSystem;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToMany
    @JoinTable(
            name = "order_dishes",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "dish_id")
    )
    private List<Dish> orderDishes = new ArrayList<>();

    @Column(nullable = false)
    private int sum; // можно убрать и сделать @Transient, если хочешь всегда актуальное значение

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(nullable = false)
    private LocalDateTime addOrder;

    @Column(nullable = false)
    private LocalDateTime addSystem;

    private LocalDateTime changeOrderStatus;

    public Order() {
        this.status = Status.NEW_ORDER;
    }

    @PrePersist
    public void prePersist() {
        this.addOrder = LocalDateTime.now();
        this.addSystem = LocalDateTime.now();
    }

    public void addDishInOrder(Dish dish) {
        this.orderDishes.add(dish);
        this.sum += dish.getCost(); // если решишь хранить
    }

    public List<Dish> getOrderDishes() {
        return orderDishes;
    }

    public Long getId() {
        return id;
    }

    public int getSum() {
        return sum;
        // или сделать @Transient и считать динамически
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getChangeOrderStatus() {
        return changeOrderStatus;
    }

    public boolean setStatus(Status status) {
        this.status = status;
        this.changeOrderStatus = LocalDateTime.now();
        return true;
    }

    public boolean setStatus(int index){
        if (index < 0 || index >= Status.values().length) return false;
        this.status = Status.values()[index];
        this.changeOrderStatus = LocalDateTime.now();
        return true;
    }

    public LocalDateTime getAddOrder() {
        return addOrder;
    }

    @Override
    public String toString() {
        return String.format("Заказ #%s | Статус: %s | Сумма: %d | Дата: %s",
                id,
                status.name(),
                sum,
                addOrder.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
    }


    public void setClient(Client client) {
        this.client = client;
    }
}
