package com.klef.soa.sdp.dto;

public record VoteCountResponse(
        Long candidateId,
        Long voteCount
) {
}