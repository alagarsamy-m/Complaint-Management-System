package com.examly.entity;

import java.util.Date;

public class Resolution {
    private int resolutionId;
    private int complaintId;
    private int agentId;
    private String resolutionDetails;
    private Date resolvedDate;
    private String resolutionStatus;

    public Resolution() {
        this.resolvedDate = new Date();
    }

    public Resolution(int complaintId, int agentId, String resolutionDetails, Date resolvedDate, String resolutionStatus) {
        this.complaintId = complaintId;
        this.agentId = agentId;
        this.resolutionDetails = resolutionDetails;
        this.resolvedDate = resolvedDate;
        this.resolutionStatus = resolutionStatus;
    }

    public Resolution(int resolutionId, int complaintId, int agentId, String resolutionDetails, Date resolvedDate, String resolutionStatus) {
        this.resolutionId = resolutionId;
        this.complaintId = complaintId;
        this.agentId = agentId;
        this.resolutionDetails = resolutionDetails;
        this.resolvedDate = resolvedDate;
        this.resolutionStatus = resolutionStatus;
    }

    public int getResolutionId() {
        return resolutionId;
    }

    public void setResolutionId(int resolutionId) {
        this.resolutionId = resolutionId;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public int getAgentId() {
        return agentId;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }

    public String getResolutionDetails() {
        return resolutionDetails;
    }

    public void setResolutionDetails(String resolutionDetails) {
        this.resolutionDetails = resolutionDetails;
    }

    public Date getResolvedDate() {
        return resolvedDate;
    }

    public void setResolvedDate(Date resolvedDate) {
        this.resolvedDate = resolvedDate;
    }

    public String getResolutionStatus() {
        return resolutionStatus;
    }

    public void setResolutionStatus(String resolutionStatus) {
        this.resolutionStatus = resolutionStatus;
    }
}
