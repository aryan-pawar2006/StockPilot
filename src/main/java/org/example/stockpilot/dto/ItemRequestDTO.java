package org.example.stockpilot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class ItemRequestDTO {
    @NotBlank(message = "name cannot be blank!")
    String Name;
    @NotNull(message = "price cannot be null")
    @Positive
    Double Price;
    @NotNull(message = "date cannot be null")
    LocalDateTime LoadedDate;
    @NotNull(message = "Quantity cannot be null")
    @Positive
    Double Quantity;

    public String getName() {
        return Name;
    }

    public Double getPrice() {
        return Price;
    }

    public LocalDateTime getLoadedDate() {
        return LoadedDate;
    }

    public Double getQuantity() {
        return Quantity;
    }

    public void setName(String name) {
        Name = name;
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
