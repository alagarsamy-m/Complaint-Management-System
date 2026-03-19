package com.examly.service;

import com.examly.entity.Agent;
import java.util.List;

public interface AgentDAO {
    boolean addAgent(Agent agent);
    List<Agent> getAllAgents();
}
