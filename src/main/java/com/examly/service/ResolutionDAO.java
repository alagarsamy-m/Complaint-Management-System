package com.examly.service;

import com.examly.entity.Resolution;
import java.util.List;

public interface ResolutionDAO {
    boolean addResolution(Resolution resolution);
    List<Resolution> getResolutionsByComplaint(int complaintId);
}
