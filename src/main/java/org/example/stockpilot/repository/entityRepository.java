package org.example.stockpilot.repository;

import org.example.stockpilot.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface entityRepository extends JpaRepository<ItemEntity,Integer> {
    ItemEntity getItemByName(String name);
}
