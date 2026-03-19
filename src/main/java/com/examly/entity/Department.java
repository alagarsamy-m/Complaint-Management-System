package com.examly.entity;

public class Department {
    private int departmentId;
    private String name;
    private String description;
    private String headName;
    private String contactEmail;

    public Department() {
    }

    public Department(String name, String description, String headName, String contactEmail) {
        this.name = name;
        this.description = description;
        this.headName = headName;
        this.contactEmail = contactEmail;
    }

    public Department(int departmentId, String name, String description, String headName, String contactEmail) {
        this.departmentId = departmentId;
        this.name = name;
        this.description = description;
        this.headName = headName;
        this.contactEmail = contactEmail;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    @Override
    public String toString() {
        return "Department ID: " + departmentId + " | Name: " + name + " | Head: " + headName + " | Contact: " + contactEmail;
    }
}
