package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;

import java.util.List;

//here we goon be add the methods for the user :
public interface UserInt {
    ItemResponseDTO getItemByName(String name);
    ItemResponseDTO getItemById(Integer itemId);
}
