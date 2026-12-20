package org.example.stockpilot.controller;

import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.service.StockIntImp;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stockPilot")
public class StockController {
    StockIntImp stockIntImp;


    public StockController(StockIntImp stockIntImp) {
        this.stockIntImp = stockIntImp;
    }

    @PostMapping("/addItem")
    public ItemEntity addItem(@RequestBody ItemEntity item)
    {
        System.out.println("received Item:"+item.getName());
        System.out.println("received rate:"+item.getRate());
        System.out.println("received Price:"+item.getPrice());
        return stockIntImp.addItem(item);
    }

    @DeleteMapping("/delete/{id}")
    public ItemEntity deleteItem(@PathVariable Integer id)
    {
        return stockIntImp.deleteItem(id);
    }

    //@athvariable woud be help to read the value from the path:
    //@RequestBody accept the JSON formate of the data :
    @PutMapping("/updateItem/{preItemId}")
    public ItemEntity updateItem(@PathVariable Integer preItemId,@RequestBody ItemEntity item)
    {
        return stockIntImp.updateItem(preItemId, item);
    }

    @GetMapping("/getItem/{id}")
    public ItemEntity getItem(@PathVariable Integer id)
    {
        return stockIntImp.getItem(id);
    }
}
