package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StockOtherFeature {
    ResponseEntity<List<ItemResponseDTO>> validetItemStock();//this method is going to used for which  items  stock going to finished :
    ResponseEntity<ItemResponseDTO> maxSellItem();
    ResponseEntity<Double> getItemAvailableStock(Integer itemId);
}
