package com.example.example.model;


public class InterestProjection {
    private int year;
    private double startingAmount;
    private double interest;
    private double endBalance;

    // Constructor to initialize values
    public InterestProjection(int year, double startingAmount, double interest, double endBalance) {
        this.year = year;
        this.startingAmount = startingAmount;
        this.interest = interest;
        this.endBalance = endBalance;
    }

    // Getters
    public int getYear() {
        return year;
    }

    public double getStartingAmount() {
        return startingAmount;
    }

    public double getInterest() {
        return interest;
    }

    public double getEndBalance() {
        return endBalance;
    }
}