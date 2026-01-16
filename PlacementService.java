package com.placement.service;

import com.placement.model.Student;
import com.placement.model.Company;

public class PlacementService {

    
    public boolean isEligible(Student student, Company company) {
        return student.getCgpa() >= company.getMinCgpa();
    }
}