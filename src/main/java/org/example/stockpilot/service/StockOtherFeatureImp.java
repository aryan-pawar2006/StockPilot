package org.example.stockpilot.service;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.repository.entityRepository;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StockOtherFeatureImp implements StockOtherFeature{
    entityRepository repository;

    public StockOtherFeatureImp(entityRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ItemEntity> validetItemStock() {
        List<ItemEntity> itemsList=repository.findAll();
        List<ItemEntity> resList=new ArrayList<>();
        for (ItemEntity item:itemsList)
        {
            if (item.getQuantity()<10)
            {
                resList.add(item);
            }
        }
        return resList;
    }

    @Override
    public ItemEntity maxSellItem() {
        List<ItemEntity> itemsList=repository.findAll();
        ItemEntity maxSellItem=new ItemEntity();
        for (ItemEntity item:itemsList)
        {
            if (item.getQuantity()> maxSellItem().getQuantity())
            {
                maxSellItem.setId(item.getId());
                maxSellItem.setQuantity(item.getQuantity());
                maxSellItem.setPrice(item.getPrice());
                maxSellItem.setName(item.getName());
                maxSellItem.setLoadedDate(item.getLoadedDate());
            }

        }
        return maxSellItem;
    }

    @Override
    public Double getItemAvailableStock(Integer itemId) {
        ItemEntity item=repository.findById(itemId)
                .orElseThrow(()->new RuntimeException("item does not found !"));

        return item.getQuantity();
    }
}
