package com.example.example.service;

import com.example.example.model.InterestProjection;
import com.example.example.model.SavingsRecord;
import java.util.List;

public interface SavingsService {
    List<SavingsRecord> getAllRecords();
    SavingsRecord getRecordById(Long id);
    boolean addRecord(SavingsRecord record);
    void updateRecord(SavingsRecord record);
    void deleteRecord(Long id);
    List<InterestProjection> calculateProjectedInvestment(SavingsRecord record);
}