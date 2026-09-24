package com.klef.soa.sdp.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VotingResponse {

    private Long id;
    private Long voterId;
    private Long electionId;
    private Long candidateId;
    private LocalDateTime votedAt;
}