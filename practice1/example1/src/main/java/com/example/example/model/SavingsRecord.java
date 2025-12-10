package com.example.example.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import javax.validation.constraints.*;

@Entity
public class SavingsRecord {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull(message = "Customer number is required")
    private Long customerNumber;  // Manually assigned customer number

    @NotNull
    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotNull(message = "Deposit is required")
    @Positive(message = "Deposit must be positive")
    private Double customerDeposit;

    @NotNull(message = "Number of years is required")
    @Min(value = 1, message = "Number of years must be at least 1")
    private Integer numberOfYears;

    @NotBlank(message = "Savings type is required")
    private String savingsType;

    // Default constructor (required for JPA)
    public SavingsRecord() {}

    // Constructor to initialize values (without setting customerNumber)
    public SavingsRecord(Long customerNumber, String customerName, Double customerDeposit, Integer numberOfYears, String savingsType) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerDeposit = customerDeposit;
        this.numberOfYears = numberOfYears;
        this.savingsType = savingsType;
    }

    // Getters and Setters
    public Long getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(Long customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getCustomerDeposit() {
        return customerDeposit;
    }

    public void setCustomerDeposit(Double customerDeposit) {
        this.customerDeposit = customerDeposit;
    }

    public Integer getNumberOfYears() {
        return numberOfYears;
    }

    public void setNumberOfYears(Integer numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public String getSavingsType() {
        return savingsType;
    }

    public void setSavingsType(String savingsType) {
        this.savingsType = savingsType;
    }
}