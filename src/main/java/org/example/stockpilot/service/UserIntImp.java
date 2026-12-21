package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.repository.entityRepository;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserIntImp implements UserInt{
    entityRepository repository;
    @Override
    public ItemEntity getItemByName(String name) {
        ItemEntity item=new ItemEntity();
        List<ItemEntity> allItems=repository.findAll();
        for (ItemEntity item1:allItems) {
            if (item.getName().equals(name)) {
                item.setId(item1.getId());
                item.setName(item1.getName());
                item.setQuantity(item1.getQuantity());
                item.setPrice(item1.getPrice());
                item.setLoadedDate(item1.getLoadedDate());
            }
        }
        return item;
    }

    @Override
    public ItemEntity getItemById(Integer itemId) {
        return repository.findById(itemId)
                .orElseThrow(()->new RuntimeException("item  does not found !"));
    }

    @Override
    public List<ItemEntity> getAllItems() {
        return repository.findAll();
    }
}
