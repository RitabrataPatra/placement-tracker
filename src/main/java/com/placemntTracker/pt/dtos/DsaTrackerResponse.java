package com.placemntTracker.pt.dtos;

import com.placemntTracker.pt.Enums.Difficulty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public class DsaTrackerResponse {
    String problemName;
    String topic;
    Difficulty difficulty;
    int revisionCount;
    String platformLink;
    String notes;
}
