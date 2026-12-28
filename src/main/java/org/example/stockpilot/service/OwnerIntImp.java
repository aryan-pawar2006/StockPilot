package org.example.stockpilot.service;

import org.example.stockpilot.dto.CompanyRequestDTO;
import org.example.stockpilot.dto.CompanyResponseDTO;
import org.example.stockpilot.dto.ItemRequestDTO;
import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemCompany;
import org.example.stockpilot.entity.ItemEntity;
import org.example.stockpilot.exception.ItemDoesNotFound;
import org.example.stockpilot.repository.CompanyRepo;
import org.example.stockpilot.repository.entityRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import tools.jackson.databind.ser.std.DelegatingSerializer;

import java.util.ArrayList;
import java.util.List;
@Service
public class OwnerIntImp implements OwnerInt{
    entityRepository repo;
    CompanyRepo companyRepo;

    public OwnerIntImp(entityRepository repo,CompanyRepo companyRepo) {
        this.repo = repo;
        this.companyRepo=companyRepo;
    }

    @Override
    public ResponseEntity<ItemResponseDTO> addItem(ItemRequestDTO item) {
        ItemEntity newItem=new ItemEntity();
        newItem.setName(item.getName());

        System.out.println("Company object: " + item.getCompany());
        ItemCompany company = companyRepo.findById(
                item.getCompany().getId()
        ).orElseThrow(() -> new RuntimeException("Company not found"));

        newItem.setCompany(company);
        newItem.setCompany(item.getCompany());
        newItem.setPrice(item.getPrice());
        newItem.setQuantity(item.getQuantity());
        newItem.setLoadedDate(item.getLoadedDate());

        repo.save(newItem);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newItem.getId());
        responseDTO.setName(newItem.getName());
        responseDTO.setLoadedDate(newItem.getLoadedDate());
        responseDTO.setPrice(newItem.getPrice());
        responseDTO.setQuantity(newItem.getQuantity());
        responseDTO.setCompany(newItem.getCompany());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<CompanyResponseDTO> addCompany(CompanyRequestDTO company) {
        ItemCompany company1=new ItemCompany();

        company1.setId(company.getId());
        company1.setName(company.getName());

        CompanyResponseDTO response=new CompanyResponseDTO();

        companyRepo.save(company1);
        response.setId(company1.getId());
        response.setName(company1.getName());

        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> addStock(Integer itemId, Double stock) {
        ItemEntity newitem=repo.findById(itemId)
                        .orElseThrow(()->new ItemDoesNotFound("item doeas not found !"));
        newitem.setQuantity(newitem.getQuantity()+stock);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> removeStock(Integer itemId, Double stock) {
        ItemEntity newitem=repo.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("item doesn't found !"));

        newitem.setQuantity(newitem.getQuantity()-stock);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> deleteItem(Integer itemId) {
        ItemEntity newitem=repo.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("iten does not found!"));

        repo.deleteById(itemId);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    //@EntityGraph(attributePaths = {"company"})//here company will also get eargly loded :
    public ResponseEntity<ItemResponseDTO> getItem(Integer itemId) {
        ItemEntity newitem= repo.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("item does not found!"));
        System.out.println("query for the Item Entity got executed !");
        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());
        responseDTO.setCompany(newitem.getCompany());

        System.out.println("query for company gor executed!");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<List<ItemResponseDTO>> getAllItems(Integer page,Integer size,Sort sort,String search) {
        //its actually representing the query in jpa like :select * from item_Entity Limit 5 offset 0:
        Pageable pageable= PageRequest.of(page,size,sort);//here we are creating the pageable interface object :
        if (search==null)
        {
            List<ItemEntity> items=repo.findAll(pageable).getContent();
        }
        else
        {
            List<ItemEntity> items=repo.findByName(search,pageable).getContent();
        }
        List<ItemEntity> items=repo.findAll(pageable).getContent();
        List<ItemResponseDTO> res = new ArrayList<>();
        for (ItemEntity newitem:items) {
            ItemResponseDTO responseDTO =new ItemResponseDTO();
            responseDTO.setId(newitem.getId());
            responseDTO.setName(newitem .getName());
            responseDTO.setLoadedDate(newitem.getLoadedDate());
            responseDTO.setPrice(newitem.getPrice());
            responseDTO.setQuantity(newitem.getQuantity());

            res.add(responseDTO);
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(res);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> updateItemPrice(Integer itemId, Double price) {
        ItemEntity newitem =repo.findById(itemId)
                .orElseThrow(()->new ItemDoesNotFound("item does not found !"));

        newitem.setPrice(price);

        ItemResponseDTO responseDTO =new ItemResponseDTO();
        responseDTO.setId(newitem.getId());
        responseDTO.setName(newitem .getName());
        responseDTO.setLoadedDate(newitem.getLoadedDate());
        responseDTO.setPrice(newitem.getPrice());
        responseDTO.setQuantity(newitem.getQuantity());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @Override
    public ResponseEntity<List<ItemResponseDTO>> findByPrice(Integer page_no, Integer page_size, Sort sort, Double search) {
        Pageable pageable=PageRequest.of(page_no,page_size,sort);
        List<ItemEntity> items=repo.findByPrice(search,pageable).getContent();
        List<ItemResponseDTO> res=new ArrayList<>();
        for (ItemEntity newitem: items)
        {
            ItemResponseDTO responseDTO =new ItemResponseDTO();
            responseDTO.setId(newitem.getId());
            responseDTO.setName(newitem .getName());
            responseDTO.setLoadedDate(newitem.getLoadedDate());
            responseDTO.setPrice(newitem.getPrice());
            responseDTO.setQuantity(newitem.getQuantity());

            res.add(responseDTO);
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(res);
    }


}
