package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;

public interface Stockint {
    public ItemEntity addItem(ItemEntity entity);
    public ItemEntity deleteItem(Integer id);
    public ItemEntity updateItem(Integer preItem,ItemEntity itemEntity);
    public ItemEntity getItem(Integer id);
}
