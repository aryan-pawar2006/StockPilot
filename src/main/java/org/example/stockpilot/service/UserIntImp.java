package org.example.stockpilot.service;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.exception.ItemDoesNotFound;
import org.example.stockpilot.repository.entityRepository;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ResourceBundle;

@Service
public class UserIntImp implements UserInt{
    entityRepository repository;

    public UserIntImp(entityRepository repository) {
        this.repository = repository;
    }

    @Override
    public ResponseEntity<ItemResponseDTO> getItemByName(String name) {
        ItemEntity newitem=repository.getItemByName(name);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> getItemById(Integer itemId) {
        ItemEntity  newitem= repository.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("item  does not found !"));


        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

}
