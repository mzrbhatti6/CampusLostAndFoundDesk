package com.ucp.lostfound.model;

public class Claimant {
    private final String fullName;
    private final String rollNumber;

    public Claimant(String fullName, String rollNumber) {
        this.fullName = fullName;
        this.rollNumber = rollNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRollNumber() {
        return rollNumber;
    }
}