package com.example.example.service;

import com.example.example.model.InterestProjection;
import com.example.example.model.SavingsRecord;
import com.example.example.repository.SavingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class SavingsServiceImpl implements SavingsService {

    private final SavingsRepository repository;

    private static final Map<String, Double> SAVINGS_RATES = Map.of(
            "Savings-Deluxe", 0.15,
            "Savings-Regular", 0.10
    );

    @Autowired
    public SavingsServiceImpl(SavingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<SavingsRecord> getAllRecords() {
        return repository.findAll();
    }

    @Override
    public SavingsRecord getRecordById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public boolean addRecord(SavingsRecord record) {

        // 🚫 NO AUTO-INCREMENT — customerNumber MUST be provided
        if (record.getCustomerNumber() == null) {
            throw new IllegalArgumentException("Customer number must not be empty.");
        }

        // 🚫 Prevent duplicates
        if (repository.existsById(record.getCustomerNumber())) {
            throw new IllegalArgumentException("Customer number already exists.");
        }

        repository.save(record);
        return true;
    }

    @Override
    @Transactional
    public void updateRecord(SavingsRecord record) {

        if (!repository.existsById(record.getCustomerNumber())) {
            throw new IllegalArgumentException("Record not found for ID: " + record.getCustomerNumber());
        }

        repository.save(record);
    }

    @Override
    @Transactional
    public void deleteRecord(Long id) {

        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Record not found for ID: " + id);
        }

        repository.deleteById(id);
    }

    @Override
    public List<InterestProjection> calculateProjectedInvestment(SavingsRecord record) {

        double rate = SAVINGS_RATES.getOrDefault(record.getSavingsType(), 0.05);
        double amount = record.getCustomerDeposit();
        int years = record.getNumberOfYears();

        List<InterestProjection> projections = new ArrayList<>();

        for (int i = 1; i <= years; i++) {

            double interest = amount * rate;
            double endBalance = amount + interest;

            projections.add(new InterestProjection(i, amount, interest, endBalance));

            amount = endBalance;
        }

        return projections;
    }
}
