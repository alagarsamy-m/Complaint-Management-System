package com.examly.service;

import com.examly.entity.Resolution;
import com.examly.exception.ComplaintNotFoundException;
import com.examly.util.DbConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResolutionDAOImpl implements ResolutionDAO {
    
    private ComplaintDAO complaintDAO;
    
    public ResolutionDAOImpl() {
        this.complaintDAO = new ComplaintDAOImpl();
    }

    @Override
    public boolean addResolution(Resolution resolution) {
        String sql = "INSERT INTO resolutions (complaint_id, agent_id, resolution_details, resolved_date, resolution_status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, resolution.getComplaintId());
            pstmt.setInt(2, resolution.getAgentId());
            pstmt.setString(3, resolution.getResolutionDetails());
            pstmt.setDate(4, new java.sql.Date(resolution.getResolvedDate().getTime()));
            pstmt.setString(5, resolution.getResolutionStatus());

            int rowsAffected = pstmt.executeUpdate();
            
            // Automatically update complaint status to 'Resolved'
            if (rowsAffected > 0) {
                try {
                    complaintDAO.updateComplaintStatus(resolution.getComplaintId(), "Resolved");
                } catch (ComplaintNotFoundException e) {
                    System.out.println("Could not update complaint status: " + e.getMessage());
                }
            }
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Resolution> getResolutionsByComplaint(int complaintId) {
        List<Resolution> resolutions = new ArrayList<>();
        String sql = "SELECT * FROM resolutions WHERE complaint_id = ?";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, complaintId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Resolution resolution = new Resolution();
                    resolution.setResolutionId(rs.getInt("resolution_id"));
                    resolution.setComplaintId(rs.getInt("complaint_id"));
                    resolution.setAgentId(rs.getInt("agent_id"));
                    resolution.setResolutionDetails(rs.getString("resolution_details"));
                    resolution.setResolvedDate(rs.getDate("resolved_date"));
                    resolution.setResolutionStatus(rs.getString("resolution_status"));
                    resolutions.add(resolution);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resolutions;
    }
}
