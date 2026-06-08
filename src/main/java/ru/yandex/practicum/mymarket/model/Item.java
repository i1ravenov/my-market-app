package ru.yandex.practicum.mymarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "img_path")
    private String imgPath;

    private Long price;

    public Long getId()          { return id; }
    public String getTitle()     { return title; }
    public String getDescription(){ return description; }
    public String getImgPath()   { return imgPath; }
    public Long getPrice()       { return price; }

    public void setId(Long id)                { this.id = id; }
    public void setTitle(String title)        { this.title = title; }
    public void setDescription(String d)      { this.description = d; }
    public void setImgPath(String imgPath)    { this.imgPath = imgPath; }
    public void setPrice(Long price)          { this.price = price; }
}
