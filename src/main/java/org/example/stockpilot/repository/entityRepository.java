package org.example.stockpilot.repository;

import org.example.stockpilot.dto.ItemResponseDTO;
import org.example.stockpilot.entity.ItemEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface entityRepository extends JpaRepository<ItemEntity, Integer> {

    ItemEntity getItemByName(String name);

    Page<ItemEntity> findByName(String name, Pageable pageable);
    Page<ItemEntity> findByPrice(Double price,Pageable pageable);
}