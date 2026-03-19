package com.examly.service;

import com.examly.entity.Complaint;
import com.examly.exception.ComplaintNotFoundException;
import com.examly.util.DbConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAOImpl implements ComplaintDAO {

    @Override
    public boolean addComplaint(Complaint complaint) {
        String sql = "INSERT INTO complaints (customer_id, department_id, title, description, priority, status, filed_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, complaint.getCustomerId());
            pstmt.setInt(2, complaint.getDepartmentId());
            pstmt.setString(3, complaint.getTitle());
            pstmt.setString(4, complaint.getDescription());
            pstmt.setString(5, complaint.getPriority());
            pstmt.setString(6, complaint.getStatus());
            pstmt.setDate(7, new java.sql.Date(complaint.getFiledDate().getTime()));

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Complaint> getAllComplaints() {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT * FROM complaints";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                complaints.add(extractComplaintFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return complaints;
    }

    @Override
    public List<Complaint> getComplaintsByCustomer(int customerId) {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT * FROM complaints WHERE customer_id = ?";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    complaints.add(extractComplaintFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return complaints;
    }

    @Override
    public boolean updateComplaintStatus(int complaintId, String status) throws ComplaintNotFoundException {
        if (getComplaintById(complaintId) == null) {
            throw new ComplaintNotFoundException("Complaint with ID " + complaintId + " not found.");
        }

        String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);
            pstmt.setInt(2, complaintId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Complaint getComplaintById(int complaintId) throws ComplaintNotFoundException {
        String sql = "SELECT * FROM complaints WHERE complaint_id = ?";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, complaintId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractComplaintFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        throw new ComplaintNotFoundException("Complaint with ID " + complaintId + " not found.");
    }

    private Complaint extractComplaintFromResultSet(ResultSet rs) throws SQLException {
        Complaint complaint = new Complaint();
        complaint.setComplaintId(rs.getInt("complaint_id"));
        complaint.setCustomerId(rs.getInt("customer_id"));
        complaint.setDepartmentId(rs.getInt("department_id"));
        complaint.setTitle(rs.getString("title"));
        complaint.setDescription(rs.getString("description"));
        complaint.setPriority(rs.getString("priority"));
        complaint.setStatus(rs.getString("status"));
        complaint.setFiledDate(rs.getDate("filed_date"));
        return complaint;
    }
}
