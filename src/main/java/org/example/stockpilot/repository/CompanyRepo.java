package org.example.stockpilot.repository;

import org.example.stockpilot.entity.ItemCompany;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepo extends JpaRepository<ItemCompany,Integer> {
}
