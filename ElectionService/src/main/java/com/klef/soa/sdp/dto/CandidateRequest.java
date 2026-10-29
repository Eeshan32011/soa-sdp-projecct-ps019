
package com.klef.soa.sdp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CandidateRequest {

    @NotNull(message = "Voter ID is required")
    private Long voterId;

    @NotBlank(message = "Party name is required")
    private String partyName;

    @NotNull(message = "Election ID is required")
    private Long electionId;
}
