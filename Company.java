package com.placement.model;

public class Company {

    private int companyId;
    private String companyName;
    private double minCgpa;

    
    public Company(int companyId, String companyName, double minCgpa) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.minCgpa = minCgpa;
    }

    
    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getMinCgpa() {
        return minCgpa;
    }
}