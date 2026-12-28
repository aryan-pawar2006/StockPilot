package org.example.stockpilot.dto;

import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.stockpilot.entity.ItemCompany;

import java.time.LocalDateTime;

public class ItemRequestDTO {
    @NotBlank(message = "name cannot be blank!")
    String name;
    @NotNull(message = "price cannot be null")
    @Positive
    Double price;
    @NotNull(message = "date cannot be null")
    LocalDateTime loadedDate;
    @NotNull(message = "Quantity cannot be null")
    @Positive
    Double quantity;
    ItemCompany company;

    //create the getter:

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public LocalDateTime getLoadedDate() {
        return loadedDate;
    }

    public Double getQuantity() {
        return quantity;
    }

    public ItemCompany getCompany() {
        return company;
    }

    //create the setter:


    public void setName(String name) {
        this.name = name;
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
