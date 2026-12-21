package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.repository.entityRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OwnerIntImp implements OwnerInt{
    entityRepository repo;

    public OwnerIntImp(entityRepository repo) {
        this.repo = repo;
    }

    @Override
    public ItemEntity addItem(ItemEntity item) {
       repo.save(item);
       return item;
    }

    @Override
    public ItemEntity addStock(Integer itemId, Double stock) {
        ItemEntity item=repo.findById(itemId)
                        .orElseThrow(()->new RuntimeException("item doeas not found !"));
        item.setQuantity(item.getQuantity()+stock);
        return item;
    }

    @Override
    public ItemEntity removeStock(Integer itemId, Double stock) {
        ItemEntity item=repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item doesn't found !"));

        item.setQuantity(item.getQuantity()-stock);
        return item;
    }

    @Override
    public ItemEntity deleteItem(Integer itemId) {
        ItemEntity item=repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("iten does not found!"));

        repo.deleteById(itemId);
        return item;
    }

    @Override
    public ItemEntity getItem(Integer itemId) {
        return repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item does not found!"));

    }

    @Override
    public List<ItemEntity> getAllItems() {
        return repo.findAll();
    }

    @Override
    public ItemEntity updateItemPrice(Integer itemId, Double price) {
        ItemEntity item =repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item does not found !"));

        item.setPrice(price);
        return item;
    }
}
