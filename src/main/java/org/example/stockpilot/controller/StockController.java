package org.example.stockpilot.controller;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.service.OwnerIntImp;
import org.example.stockpilot.service.StockOtherFeature;
import org.example.stockpilot.service.UserIntImp;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stockPilot")
public class StockController {
    OwnerIntImp owner;
    StockOtherFeature stockIntImp;
    UserIntImp userIntImp;


    public StockController(OwnerIntImp owner, StockOtherFeature stockIntImp, UserIntImp userIntImp) {
        this.owner = owner;
        this.stockIntImp = stockIntImp;
        this.userIntImp = userIntImp;
    }


    //implement all the  owner methods:
    @PostMapping("/addItem")
    public ItemEntity addItem(@RequestBody ItemEntity item)
    {
        return owner.addItem(item);
    }

    @PostMapping("/addStock/{itemId}/{stock}")
    public ItemEntity addStock(@PathVariable Integer itemId,@PathVariable Double stock)
    {
        return owner.addStock(itemId,stock);
    }

    @PutMapping("/removingStock/{itemId}/{stock}")
    public ItemEntity updateItem(@PathVariable Integer itemId,@PathVariable Double stock)
    {
        return owner.removeStock(itemId, stock);
    }

    @DeleteMapping("/deleteItem/{itemId}")
    public ItemEntity deleteItem(@PathVariable Integer itemId)
    {
        return owner.deleteItem(itemId);
    }

    @GetMapping("/getItem/{itemId}")
    public ItemEntity getItem(@PathVariable Integer itemId)
    {
        return owner.getItem(itemId);
    }

    @GetMapping("/getAllItems")
    public List<ItemEntity> getAllItems()
    {
        return owner.getAllItems();
    }

    @PutMapping("/updateItemPrice/{itemId}/{price}")
    public ItemEntity updatePrice(@PathVariable Integer itemId,@PathVariable Double price)
    {
        return owner.updateItemPrice(itemId, price);
    }

    //create all the APi's for the User Interface:

    @GetMapping("/getByName/{name}")
    public ItemEntity getByName(@PathVariable String name)
    {
        return userIntImp.getItemByName(name);
    }

    @GetMapping("/getById/{itemId}")
    public ItemEntity getById(@PathVariable Integer itemId)
    {
        return userIntImp.getItemById(itemId);
    }

    @GetMapping("/getAllItems")
    public List<ItemEntity> getAllStockOfItems()
    {
        return userIntImp.getAllItems();
    }

    //create the rest APi's for the Other Features of the Stock Implementation:
    @PutMapping("/validateStock")
    public List<ItemEntity> validateStock()
    {
        return stockIntImp.validetItemStock();
    }

    @PostMapping("maxselledItem")
    public ItemEntity maxSelledItem()
    {
        return  stockIntImp.maxSellItem();
    }

    @GetMapping("/getStock/{itemId}")
    public Double getStock(@PathVariable Integer itemId)
    {
        return stockIntImp.getItemAvailableStock(itemId);
    }
}
