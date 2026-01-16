package com.placement;

import com.placement.model.Student;
import com.placement.model.Company;
import com.placement.service.PlacementService;

public class Main {

    public static void main(String[] args) {

        Student student = new Student(1, "Priya", 8.2, "CSE");
        Company company = new Company(101, "Google", 7.5);

        PlacementService service = new PlacementService();

        if (service.isEligible(student, company)) {
            System.out.println("✅ Student is ELIGIBLE for placement in " + company.getCompanyName());
        } else {
            System.out.println("❌ Student is NOT eligible for placement in " + company.getCompanyName());
        }
    }
}
