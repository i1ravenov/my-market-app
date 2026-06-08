package ru.yandex.practicum.mymarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @Column(name = "item_id")
    private Long itemId;

    private Integer count;

    public CartItem() {}

    public CartItem(Long itemId, Integer count) {
        this.itemId = itemId;
        this.count = count;
    }

    public Long getItemId()      { return itemId; }
    public Integer getCount()    { return count; }

    public void setItemId(Long itemId) { this.itemId = itemId; }
    public void setCount(Integer count){ this.count = count; }
}
