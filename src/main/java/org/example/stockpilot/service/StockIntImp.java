package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.repository.entityRepository;
import org.springframework.stereotype.Service;

@Service
public class StockIntImp implements Stockint{
    entityRepository repository;

    public StockIntImp(entityRepository repository) {
        this.repository = repository;
    }

    @Override
    public ItemEntity addItem(ItemEntity entity) {
       repository.save(entity);
       return entity;
    }

    @Override
    public ItemEntity deleteItem(Integer id) {
        //extract the item :
        ItemEntity item=repository.findById(id)
                .orElseThrow(()->new RuntimeException("entity does not found !"));

        repository.deleteById(id);
        return item;
    }

    @Override
    public ItemEntity updateItem(Integer preItem, ItemEntity itemEntity) {
        ItemEntity item=repository.findById(preItem)
                .orElseThrow(()->new RuntimeException("item does not found!"));

        item.setName(itemEntity.getName());
        item.setPrice(itemEntity.getPrice());
        item.setRate(itemEntity.getRate());
        repository.save(item);

        return item;
    }

    @Override
    public ItemEntity getItem(Integer id) {
        return repository.findById(id)
                .orElseThrow(()->new RuntimeException("item  does not found !"));
    }
}
