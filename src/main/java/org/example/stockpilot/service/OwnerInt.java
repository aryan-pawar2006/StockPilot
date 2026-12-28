package org.example.stockpilot.service;

import org.example.stockpilot.dto.CompanyRequestDTO;
import org.example.stockpilot.dto.CompanyResponseDTO;
import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;

import java.util.List;

//here add the all the method that will get accede by owner/admin of application stock manager:
public interface OwnerInt {
    ResponseEntity<ItemResponseDTO> addItem(ItemRequestDTO item);
    ResponseEntity<CompanyResponseDTO> addCompany(CompanyRequestDTO company);
    ResponseEntity<ItemResponseDTO> addStock(Integer itemId,Double stock);
    ResponseEntity<ItemResponseDTO> removeStock(Integer itemId,Double stock);
    ResponseEntity<ItemResponseDTO> deleteItem(Integer itemId);
    ResponseEntity<ItemResponseDTO> getItem(Integer itemId);
    ResponseEntity<List<ItemResponseDTO>> getAllItems(Integer page_No, Integer page_Size, Sort sort, String search);
    ResponseEntity<ItemResponseDTO> updateItemPrice(Integer itemId,Double price);
    ResponseEntity<List<ItemResponseDTO>> findByPrice(Integer page_no,Integer page_size,Sort sort,Double search);

}
