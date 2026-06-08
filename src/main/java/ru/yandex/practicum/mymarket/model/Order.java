package ru.yandex.practicum.mymarket.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "total_sum")
    private Long totalSum;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public Long getId()                { return id; }
    public Long getTotalSum()          { return totalSum; }
    public List<OrderItem> getItems()  { return items; }

    public void setId(Long id)              { this.id = id; }
    public void setTotalSum(Long totalSum)  { this.totalSum = totalSum; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}
