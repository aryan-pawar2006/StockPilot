package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.exception.ItemDoesNotFound;
import org.example.stockpilot.repository.entityRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<ItemResponseDTO>> validetItemStock() {
        List<ItemResponseDTO> res=new ArrayList<>();
        List<ItemEntity> itemsList=repository.findAll();
        List<ItemEntity> resList=new ArrayList<>();
        for (ItemEntity item:itemsList)
        {
            if (item.getQuantity()<10)
            {
                resList.add(item);
            }
        }

        for (ItemEntity newitem:resList)
        {
            ItemResponseDTO responseDTO =new ItemResponseDTO();
            responseDTO.setId(newitem.getId());
            responseDTO.setName(newitem .getName());
            responseDTO.setLoadedDate(newitem.getLoadedDate());
            responseDTO.setPrice(newitem.getPrice());
            responseDTO.setQuantity(newitem.getQuantity());

            res.add(responseDTO);
        }
        if (res.isEmpty())
        {
          throw new RuntimeException("Item with the inValid stock does not found !");
        }
        else
        {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(res);
        }
    }

    @Override
    public ResponseEntity<ItemResponseDTO> maxSellItem() {
        List<ItemEntity> itemsList=repository.findAll();
        ItemEntity maxSellItem=new ItemEntity();
        for (ItemEntity item:itemsList)
        {
            if ((maxSellItem.getQuantity()==null) || item.getQuantity()> maxSellItem.getQuantity())
            {
                maxSellItem.setId(item.getId());
                maxSellItem.setQuantity(item.getQuantity());
                maxSellItem.setPrice(item.getPrice());
                maxSellItem.setName(item.getName());
                maxSellItem.setLoadedDate(item.getLoadedDate());
            }

        }

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(maxSellItem.getId());
        responseDTO.setName(maxSellItem .getName());
        responseDTO.setLoadedDate(maxSellItem.getLoadedDate());
        responseDTO.setPrice(maxSellItem.getPrice());
        responseDTO.setQuantity(maxSellItem.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<Double> getItemAvailableStock(Integer itemId) {
        ItemEntity item=repository.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("item does not found !"));

        return ResponseEntity.status(HttpStatus.CREATED).body(item.getQuantity());
    }
}
