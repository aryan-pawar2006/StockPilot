package org.example.stockpilot.controller;

import org.example.stockpilot.dto.CompanyRequestDTO;
import org.example.stockpilot.dto.CompanyResponseDTO;
import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.service.OwnerIntImp;
import org.example.stockpilot.service.StockOtherFeature;
import org.example.stockpilot.service.UserIntImp;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ItemResponseDTO> addItem(@RequestBody ItemRequestDTO item)
    {
        return owner.addItem(item);
    }

    @PutMapping("/addStock/{itemId}/{stock}")
    public ResponseEntity<ItemResponseDTO> addStock(@PathVariable Integer itemId, @PathVariable Double stock)
    {
        return owner.addStock(itemId,stock);
    }

    @PutMapping("/removingStock/{itemId}/{stock}")
    public ResponseEntity<ItemResponseDTO> updateItem(@PathVariable Integer itemId,@PathVariable Double stock)
    {
        return owner.removeStock(itemId, stock);
    }

    @DeleteMapping("/deleteItem/{itemId}")
    public ResponseEntity<ItemResponseDTO> deleteItem(@PathVariable Integer itemId)
    {
        return owner.deleteItem(itemId);
    }

    @GetMapping("/getItem/{itemId}")
    public ResponseEntity<ItemResponseDTO> getItem(@PathVariable Integer itemId)
    {
        return owner.getItem(itemId);
    }

    @GetMapping("/getAllItems")
    public ResponseEntity<List<ItemResponseDTO>> getAllItems(  @RequestParam(required = false, defaultValue = "0") int page,
                                               @RequestParam(required = false, defaultValue = "5") int size,
                                               @RequestParam(required = false,defaultValue = "id") String sortBy,
                                               @RequestParam(required = false,defaultValue = "ASC") String sortByOrder,
                                               @RequestParam(required = false,defaultValue = "null")String search)
    {

        //just like the pagination will have we have the interface of the sorting  as well :
        Sort sort=null;
        if (sortByOrder.equalsIgnoreCase("ASC"))
        {
            sort=Sort.by(sortBy).ascending();
        }
        else
        {
            sort=Sort.by(sortBy).descending();
        }
        return owner.getAllItems(page,size,sort,search);
    }

    @PutMapping("/updateItemPrice/{itemId}/{price}")
    public ResponseEntity<ItemResponseDTO> updatePrice(@PathVariable Integer itemId,@PathVariable Double price)
    {
        return owner.updateItemPrice(itemId, price);
    }

    //create all the APi's for the User Interface:

    @GetMapping("/getByName/{name}")
    public ResponseEntity<ItemResponseDTO> getByName(@PathVariable String name)
    {
        return userIntImp.getItemByName(name);
    }

    @GetMapping("/getById/{itemId}")
    public ResponseEntity<ItemResponseDTO> getById(@PathVariable Integer itemId)
    {
        return userIntImp.getItemById(itemId);
    }

    //create the rest APi's for the Other Features of the Stock Implementation:
    @PutMapping("/validateStock")
    public ResponseEntity<List<ItemResponseDTO>> validateStock()
    {
        return stockIntImp.validetItemStock();
    }

    @PostMapping("maxselledItem")
    public ResponseEntity<ItemResponseDTO> maxSelledItem()
    {
        return  stockIntImp.maxSellItem();
    }

    @GetMapping("/getStock/{itemId}")
    public ResponseEntity<Double> getStock(@PathVariable Integer itemId)
    {
        return stockIntImp.getItemAvailableStock(itemId);
    }

    @GetMapping("/getItemByPrice")
    ResponseEntity<List<ItemResponseDTO>> getByPrice(@RequestParam(required = false,defaultValue = "1") int pageNo,
                                     @RequestParam(required = false,defaultValue = "10")int pageSize,
                                     @RequestParam(required = false,defaultValue = "price")String sortBy,
                                     @RequestParam(required = false,defaultValue = "ASC")String direction,
                                     @RequestParam(required = false,defaultValue = "null")  Double search)
    {
        Sort sort=null;

        if (direction.equalsIgnoreCase("ASC"))
        {
            sort=Sort.by(sortBy).ascending();
        }
        else
        {
            sort=Sort.by(sortBy).descending();

        }

        return owner.findByPrice(pageNo,pageSize,sort,search);
    }

    @PostMapping("/addCompany")
    public  ResponseEntity<CompanyResponseDTO> addCompany(@RequestBody CompanyRequestDTO company)
    {
        return owner.addCompany(company);
    }

}
