package org.example.stockpilot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

//this s class which will represent the entity or items that we will manage :
@Entity
public class ItemEntity {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       Integer Id;
       String name;
       Double Price;
       LocalDateTime LoadedDate;
       Double Quantity;

    public Double getQuantity() {
        return Quantity;
    }

    public LocalDateTime getLoadedDate() {
        return LoadedDate;
    }

    public Integer getId() {
        return Id;
    }

    public String getName() {
        return name;
    }


    public Double getPrice() {
        return Price;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void setName(String name1) {
        name = name1;
    }

    public void setPrice(Double price) {
        Price = price;
    }

    public void setLoadedDate(LocalDateTime loadedDate) {
        LoadedDate = loadedDate;
    }

    public void setQuantity(Double quantity) {
        Quantity = quantity;
    }
}
