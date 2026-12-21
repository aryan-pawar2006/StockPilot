package org.example.stockpilot.dto;

import java.time.LocalDateTime;

public class ItemResponseDTO {
  Integer Id;
  String Name;
  Double Price;
  LocalDateTime LoadedDate;
  Double Quantity;

  public Integer getId() {
    return Id;
  }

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

  public void setId(Integer id) {
    Id = id;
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
