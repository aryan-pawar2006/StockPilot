package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.hibernate.id.IntegralDataTypeHolder;

import java.util.List;

//here add the all the method that will get accede by owner/admin of application stock manager:
public interface OwnerInt {
    ItemResponseDTO addItem(ItemRequestDTO item);
    ItemResponseDTO addStock(Integer itemId,Double stock);
    ItemResponseDTO removeStock(Integer itemId,Double stock);
    ItemResponseDTO deleteItem(Integer itemId);
    ItemResponseDTO getItem(Integer itemId);
    List<ItemResponseDTO> getAllItems();
    ItemResponseDTO updateItemPrice(Integer itemId,Double price);

}
