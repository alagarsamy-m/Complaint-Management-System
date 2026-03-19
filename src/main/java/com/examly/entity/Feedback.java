package com.examly.entity;

import java.util.Date;

public class Feedback {
    private int feedbackId;
    private int complaintId;
    private int customerId;
    private int rating;
    private String comments;
    private Date feedbackDate;

    public Feedback() {
        this.feedbackDate = new Date();
    }

    public Feedback(int complaintId, int customerId, int rating, String comments, Date feedbackDate) {
        this.complaintId = complaintId;
        this.customerId = customerId;
        this.rating = rating;
        this.comments = comments;
        this.feedbackDate = feedbackDate;
    }

    public Feedback(int feedbackId, int complaintId, int customerId, int rating, String comments, Date feedbackDate) {
        this.feedbackId = feedbackId;
        this.complaintId = complaintId;
        this.customerId = customerId;
        this.rating = rating;
        this.comments = comments;
        this.feedbackDate = feedbackDate;
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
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

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Date getFeedbackDate() {
        return feedbackDate;
    }

    public void setFeedbackDate(Date feedbackDate) {
        this.feedbackDate = feedbackDate;
    }
}
