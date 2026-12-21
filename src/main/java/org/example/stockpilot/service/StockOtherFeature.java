package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;

import java.util.List;

public interface StockOtherFeature {
    List<ItemEntity> validetItemStock();//this method is going to used for which  items  stock going to finished :
    ItemEntity maxSellItem();
    Double getItemAvailableStock(Integer itemId);
}
