package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.http.ResponseEntity;

import java.util.List;

//here we goon be add the methods for the user :
public interface UserInt {
    ResponseEntity<ItemResponseDTO> getItemByName(String name);
    ResponseEntity<ItemResponseDTO> getItemById(Integer itemId);
}
