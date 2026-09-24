package com.klef.soa.sdp.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ResultRequest {

    @NotNull(message = "Election ID is required")
    @Positive(message = "Election ID must be greater than 0")
    private Long electionId;

    @NotNull(message = "Candidate ID is required")
    @Positive(message = "Candidate ID must be greater than 0")
    private Long candidateId;

    @NotNull(message = "Vote count is required")
    @Positive(message = "Vote count must be greater than 0")
    private Integer voteCount;
}