package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Vote;

public interface VoteService {

    Vote saveVote(Vote vote);

    Vote getById(Long id);

    List<Vote> getAll();

    Vote updateVote(Vote vote);

    String deleteVote(Long id);
}