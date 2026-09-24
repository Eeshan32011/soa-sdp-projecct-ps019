package com.klef.soa.sdp.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class VotingRequest {

    @NotNull(message = "Voter ID is required")
    @Positive(message = "Voter ID must be greater than 0")
    private Long voterId;

    @NotNull(message = "Election ID is required")
    @Positive(message = "Election ID must be greater than 0")
    private Long electionId;

    @NotNull(message = "Candidate ID is required")
    @Positive(message = "Candidate ID must be greater than 0")
    private Long candidateId;
}