package com.examly.entity;

import java.util.Date;

public class Complaint {
    private int complaintId;
    private int customerId;
    private int departmentId;
    private String title;
    private String description;
    private String priority;
    private String status;
    private Date filedDate;

    public Complaint() {
        this.filedDate = new Date();
    }

    public Complaint(int customerId, int departmentId, String title, String description, String priority, String status, Date filedDate) {
        this.customerId = customerId;
        this.departmentId = departmentId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.filedDate = filedDate;
    }

    public Complaint(int complaintId, int customerId, int departmentId, String title, String description, String priority, String status, Date filedDate) {
        this.complaintId = complaintId;
        this.customerId = customerId;
        this.departmentId = departmentId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.filedDate = filedDate;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getFiledDate() {
        return filedDate;
    }

    public void setFiledDate(Date filedDate) {
        this.filedDate = filedDate;
    }

    @Override
    public String toString() {
        return "Complaint ID: " + complaintId + " | Title: " + title + " | Status: " + status + " | Priority: " + priority;
    }
}
