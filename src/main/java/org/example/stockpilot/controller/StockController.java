package org.example.stockpilot.controller;

import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.service.OwnerIntImp;
import org.example.stockpilot.service.StockOtherFeature;
import org.example.stockpilot.service.UserIntImp;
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
    public ItemResponseDTO addItem(@RequestBody ItemRequestDTO item)
    {
        return owner.addItem(item);
    }

    @PutMapping("/addStock/{itemId}/{stock}")
    public ItemResponseDTO addStock(@PathVariable Integer itemId,@PathVariable Double stock)
    {
        return owner.addStock(itemId,stock);
    }

    @PutMapping("/removingStock/{itemId}/{stock}")
    public ItemResponseDTO updateItem(@PathVariable Integer itemId,@PathVariable Double stock)
    {
        return owner.removeStock(itemId, stock);
    }

    @DeleteMapping("/deleteItem/{itemId}")
    public ItemResponseDTO deleteItem(@PathVariable Integer itemId)
    {
        return owner.deleteItem(itemId);
    }

    @GetMapping("/getItem/{itemId}")
    public ItemResponseDTO getItem(@PathVariable Integer itemId)
    {
        return owner.getItem(itemId);
    }

    @GetMapping("/getAllItems")
    public List<ItemResponseDTO> getAllItems()
    {
        return owner.getAllItems();
    }

    @PutMapping("/updateItemPrice/{itemId}/{price}")
    public ItemResponseDTO updatePrice(@PathVariable Integer itemId,@PathVariable Double price)
    {
        return owner.updateItemPrice(itemId, price);
    }

    //create all the APi's for the User Interface:

    @GetMapping("/getByName/{name}")
    public ItemResponseDTO getByName(@PathVariable String name)
    {
        return userIntImp.getItemByName(name);
    }

    @GetMapping("/getById/{itemId}")
    public ItemResponseDTO getById(@PathVariable Integer itemId)
    {
        return userIntImp.getItemById(itemId);
    }

    //create the rest APi's for the Other Features of the Stock Implementation:
    @PutMapping("/validateStock")
    public List<ItemResponseDTO> validateStock()
    {
        return stockIntImp.validetItemStock();
    }

    @PostMapping("maxselledItem")
    public ItemResponseDTO maxSelledItem()
    {
        return  stockIntImp.maxSellItem();
    }

    @GetMapping("/getStock/{itemId}")
    public Double getStock(@PathVariable Integer itemId)
    {
        return stockIntImp.getItemAvailableStock(itemId);
    }
}
