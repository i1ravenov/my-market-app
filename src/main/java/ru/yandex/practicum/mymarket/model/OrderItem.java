package ru.yandex.practicum.mymarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "item_id")
    private Long itemId;

    private String title;
    private Long price;
    private Integer count;

    public Long getId()       { return id; }
    public Order getOrder()   { return order; }
    public Long getItemId()   { return itemId; }
    public String getTitle()  { return title; }
    public Long getPrice()    { return price; }
    public Integer getCount() { return count; }

    public void setId(Long id)           { this.id = id; }
    public void setOrder(Order order)    { this.order = order; }
    public void setItemId(Long itemId)   { this.itemId = itemId; }
    public void setTitle(String title)   { this.title = title; }
    public void setPrice(Long price)     { this.price = price; }
    public void setCount(Integer count)  { this.count = count; }
}
