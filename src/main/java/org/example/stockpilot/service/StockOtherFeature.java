package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;

import java.util.List;

public interface StockOtherFeature {
    List<ItemResponseDTO> validetItemStock();//this method is going to used for which  items  stock going to finished :
    ItemResponseDTO maxSellItem();
    Double getItemAvailableStock(Integer itemId);
}
