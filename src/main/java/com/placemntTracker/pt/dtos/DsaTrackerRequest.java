package com.placemntTracker.pt.dtos;

import com.placemntTracker.pt.Enums.Difficulty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.bind.DefaultValue;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DsaTrackerRequest {

    @NotNull
    String problemName;
    @NotNull
    String topic;
    @NotNull
    Difficulty difficulty;

    @NotNull
    int revisionCount;

    String platformLink;


    String notes;
}
