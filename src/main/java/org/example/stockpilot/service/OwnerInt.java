package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;
import org.hibernate.id.IntegralDataTypeHolder;

import java.util.List;

//here add the all the method that will get accede by owner/admin of application stock manager:
public interface OwnerInt {
    ItemEntity addItem(ItemEntity item);
    ItemEntity addStock(Integer itemId,Double stock);
    ItemEntity removeStock(Integer itemId,Double stock);
    ItemEntity deleteItem(Integer itemId);
    ItemEntity getItem(Integer itemId);
    List<ItemEntity> getAllItems();
    ItemEntity updateItemPrice(Integer itemId,Double price);

}
