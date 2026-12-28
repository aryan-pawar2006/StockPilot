package org.example.stockpilot.entity;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.EntityGraph;


import java.time.LocalDateTime;

//this s class which will represent the entity or items that we will manage :
@Entity
public class ItemEntity {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       Integer id;
       String name;
       Double price;
       LocalDateTime loadedDate;
       Double quantity;
       //@ManyToOne(fetch = FetchType.EAGER) insted of making all the Items entity eagrly loading what we can do :
       @ManyToOne(fetch = FetchType.LAZY)
       @JoinColumn( name = "company_id")
       ItemCompany company;

    public Double getQuantity() {
        return quantity;
    }

    public LocalDateTime getLoadedDate() {
        return loadedDate;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ItemCompany getCompany() {
        return company;
    }

    public Double getPrice() {
        return price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name1) {
        name = name1;
    }

    public void setPrice(Double price) {
       this.price = price;
    }

    public void setLoadedDate(LocalDateTime loadedDate) {
        this.loadedDate = loadedDate;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setCompany(ItemCompany company) {
        this.company = company;
    }
}
