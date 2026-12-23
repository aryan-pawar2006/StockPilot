package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.repository.entityRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class OwnerIntImp implements OwnerInt{
    entityRepository repo;

    public OwnerIntImp(entityRepository repo) {
        this.repo = repo;
    }

    @Override
    public ItemResponseDTO addItem(ItemRequestDTO item) {
        ItemEntity newiItem=new ItemEntity();
        newiItem.setName(item.getName());
        newiItem.setLoadedDate(item.getLoadedDate());
        newiItem.setPrice(item.getPrice());
        newiItem.setQuantity(item.getQuantity());

        repo.save(newiItem);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newiItem.getId());
        responseDTO.setName(newiItem .getName());
        responseDTO.setLoadedDate(newiItem.getLoadedDate());
        responseDTO.setPrice(newiItem.getPrice());
        responseDTO.setQuantity(newiItem.getQuantity());
       return responseDTO;
    }

    @Override
    public ItemResponseDTO addStock(Integer itemId, Double stock) {
        ItemEntity newitem=repo.findById(itemId)
                        .orElseThrow(()->new RuntimeException("item doeas not found !"));
        newitem.setQuantity(newitem.getQuantity()+stock);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return responseDTO;
    }

    @Override
    public ItemResponseDTO removeStock(Integer itemId, Double stock) {
        ItemEntity newitem=repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item doesn't found !"));

        newitem.setQuantity(newitem.getQuantity()-stock);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());
        return responseDTO;
    }

    @Override
    public ItemResponseDTO deleteItem(Integer itemId) {
        ItemEntity newitem=repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("iten does not found!"));

        repo.deleteById(itemId);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());
        return responseDTO;
    }

    @Override
    public ItemResponseDTO getItem(Integer itemId) {
        ItemEntity newitem= repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item does not found!"));

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return responseDTO;
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {
        List<ItemResponseDTO> res = new ArrayList<>();
        for (ItemEntity newitem:repo.findAll()) {
            ItemResponseDTO responseDTO =new ItemResponseDTO();
            responseDTO.setId(newitem.getId());
            responseDTO.setName(newitem .getName());
            responseDTO.setLoadedDate(newitem.getLoadedDate());
            responseDTO.setPrice(newitem.getPrice());
            responseDTO.setQuantity(newitem.getQuantity());

            res.add(responseDTO);
        }
        return res;
    }

    @Override
    public ItemResponseDTO updateItemPrice(Integer itemId, Double price) {
        ItemEntity newitem =repo.findById(itemId)
                .orElseThrow(()->new RuntimeException("item does not found !"));

        newitem.setPrice(price);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return responseDTO;
    }
}
