package org.example.stockpilot.dto;

import org.example.stockpilot.entity.ItemCompany;

import java.time.LocalDateTime;

public class ItemResponseDTO {
  Integer id;
  String name;
  Double price;
  LocalDateTime loadedDate;
  Double quantity;
  ItemCompany company;


  //create the getter:

  public Integer getId() {
    return id;
  }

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

  public void setId(Integer id) {
    this.id = id;
  }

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
