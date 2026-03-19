package com.examly.service;

import com.examly.entity.Feedback;
import com.examly.entity.Resolution;
import com.examly.util.DbConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class FeedbackDAOImpl implements FeedbackDAO {

    private ResolutionDAO resolutionDAO;
    
    public FeedbackDAOImpl() {
        this.resolutionDAO = new ResolutionDAOImpl();
    }

    @Override
    public boolean addFeedback(Feedback feedback) {
        // Feedback can only be submitted after a complaint has a resolution
        List<Resolution> resolutions = resolutionDAO.getResolutionsByComplaint(feedback.getComplaintId());
        if (resolutions == null || resolutions.isEmpty()) {
            System.out.println("Cannot add feedback: Complaint has no resolution yet.");
            return false;
        }

        String sql = "INSERT INTO feedback (complaint_id, customer_id, rating, comments, feedback_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, feedback.getComplaintId());
            pstmt.setInt(2, feedback.getCustomerId());
            pstmt.setInt(3, feedback.getRating());
            pstmt.setString(4, feedback.getComments());
            pstmt.setDate(5, new java.sql.Date(feedback.getFeedbackDate().getTime()));

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
