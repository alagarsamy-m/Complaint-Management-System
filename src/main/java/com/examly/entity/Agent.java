package com.examly.entity;

public class Agent {
    private int agentId;
    private String name;
    private String email;
    private String phoneNumber;
    private String department;
    private String specialization;

    public Agent() {
    }

    public Agent(String name, String email, String phoneNumber, String department, String specialization) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.specialization = specialization;
    }

    public Agent(int agentId, String name, String email, String phoneNumber, String department, String specialization) {
        this.agentId = agentId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.specialization = specialization;
    }

    public int getAgentId() {
        return agentId;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Agent ID: " + agentId + " | Name: " + name + " | Department: " + department + " | Specialization: " + specialization;
    }
}
