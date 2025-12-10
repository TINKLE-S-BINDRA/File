package com.example.example.repository;

import org.springframework.data.jpa.repository.Query;
import com.example.example.model.SavingsRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavingsRepository extends JpaRepository<SavingsRecord, Long> {
    @Query("SELECT MAX(s.customerNumber) FROM SavingsRecord s")
    Long findMaxCustomerNumber();
}