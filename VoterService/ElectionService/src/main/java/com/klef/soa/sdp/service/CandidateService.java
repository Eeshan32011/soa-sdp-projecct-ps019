package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Candidate;

public interface CandidateService {

    // Saving Candidate
    Candidate saveCandidate(Candidate candidate);

    // Find Candidate By Id
    Candidate getById(Long id);

    // Get all candidates
    List<Candidate> getAll();

    // Update Candidate
    Candidate updateCandidate(Candidate candidate);

    // Delete Candidate
    String deleteCandidate(Long id);
}