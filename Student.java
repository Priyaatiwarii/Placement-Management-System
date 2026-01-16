package com.placement.model;

public class Student {

    private int id;
    private String name;
    private double cgpa;
    private String branch;

    
    public Student(int id, String name, double cgpa, String branch) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.branch = branch;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCgpa() {
        return cgpa;
    }

    public String getBranch() {
        return branch;
    }
}