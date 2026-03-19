package com.examly.service;

import com.examly.entity.Agent;
import com.examly.util.DbConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgentDAOImpl implements AgentDAO {

    @Override
    public boolean addAgent(Agent agent) {
        String sql = "INSERT INTO agents (name, email, phone_number, department, specialization) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, agent.getName());
            pstmt.setString(2, agent.getEmail());
            pstmt.setString(3, agent.getPhoneNumber());
            pstmt.setString(4, agent.getDepartment());
            pstmt.setString(5, agent.getSpecialization());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Agent> getAllAgents() {
        List<Agent> agents = new ArrayList<>();
        String sql = "SELECT * FROM agents";
        try (Connection conn = DbConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Agent agent = new Agent();
                agent.setAgentId(rs.getInt("agent_id"));
                agent.setName(rs.getString("name"));
                agent.setEmail(rs.getString("email"));
                agent.setPhoneNumber(rs.getString("phone_number"));
                agent.setDepartment(rs.getString("department"));
                agent.setSpecialization(rs.getString("specialization"));
                agents.add(agent);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return agents;
    }
}
