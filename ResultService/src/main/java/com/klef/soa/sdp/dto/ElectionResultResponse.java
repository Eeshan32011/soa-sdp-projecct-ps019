package com.klef.soa.sdp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElectionResultResponse {

    private Long electionId;

    private Long totalVotes;

    private List<Long> leadingCandidateIds;

    private boolean tie;

    private String status;

    private List<CandidateResult> results;
}