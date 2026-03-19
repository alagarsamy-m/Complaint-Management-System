package com.examly.service;

import com.examly.entity.Complaint;
import com.examly.exception.ComplaintNotFoundException;
import java.util.List;

public interface ComplaintDAO {
    boolean addComplaint(Complaint complaint);
    List<Complaint> getAllComplaints();
    List<Complaint> getComplaintsByCustomer(int customerId);
    boolean updateComplaintStatus(int complaintId, String status) throws ComplaintNotFoundException;
    Complaint getComplaintById(int complaintId) throws ComplaintNotFoundException;
}
