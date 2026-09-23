package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Voter;

public interface VoterService {

    Voter saveVoter(Voter voter);

    Voter getById(Long id);

    List<Voter> getAll();

    Voter updateVoter(Voter voter);

    String deleteVoter(Long id);
}