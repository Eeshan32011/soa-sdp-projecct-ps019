package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;

public interface VoteService {

    VotingResponse saveVote(VotingRequest request);

    VotingResponse getById(Long id);

    List<VotingResponse> getAll();

    VotingResponse updateVote(Long id, VotingRequest request);

    String deleteVote(Long id);
}