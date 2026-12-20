package org.example.stockpilot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.NotFound;

//this s class which will represent the entity or items that we will manage :
@Entity
public class ItemEntity {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       Integer Id;
       @NotBlank
       String Name;
       @NotNull
       Double Rate;
       @NotNull
       Double Price;


    public Integer getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public Double getRate() {
        return Rate;
    }

    public Double getPrice() {
        return Price;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setRate(Double rate) {
        Rate = rate;
    }

    public void setPrice(Double price) {
        Price = price;
    }
}
