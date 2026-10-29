package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.VoterClient;
import com.klef.soa.sdp.dto.CandidateRequest;
import com.klef.soa.sdp.dto.CandidateResponse;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.entity.Candidate;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.CandidateRepo;
import com.klef.soa.sdp.repository.ElectionRepo;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepo repo;

    @Autowired
    private ElectionRepo electionRepo;

    @Autowired
    private VoterClient voterClient;

    @Override
    public CandidateResponse saveCandidate(CandidateRequest request) {

        // Check whether the election exists
        electionRepo.findById(request.getElectionId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Election not found with ID: "
                                        + request.getElectionId()));

        // Prevent duplicate candidacy in the same election
        if (repo.existsByVoterIdAndElectionId(
                request.getVoterId(), request.getElectionId())) {

            throw new IllegalArgumentException(
                    "This voter already has a candidacy for this election");
        }

        // Retrieve voter details from VoterService
        VoterResponse voter =
                voterClient.getVoterById(request.getVoterId());

        if (voter == null || voter.getId() == null
                || voter.getName() == null
                || voter.getName().isBlank()) {

            throw new IllegalArgumentException(
                    "Valid voter details could not be retrieved");
        }

        // Create a pending candidate nomination
        Candidate candidate = Candidate.builder()
                .voterId(voter.getId())
                .candidateName(voter.getName())
                .partyName(request.getPartyName())
                .electionId(request.getElectionId())
                .status("PENDING")
                .build();

        Candidate savedCandidate = repo.save(candidate);

        return mapToResponse(savedCandidate);
    }

    @Override
    public CandidateResponse getCandidateById(Long id) {

        Candidate candidate = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id: " + id));

        return mapToResponse(candidate);
    }

    @Override
    public List<CandidateResponse> getAllCandidates() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CandidateResponse updateCandidate(
            Long id, CandidateRequest request) {

        Candidate candidate = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id: " + id));

        // Keep voter ID, candidate name and election ID unchanged
        candidate.setPartyName(request.getPartyName());

        Candidate updatedCandidate = repo.save(candidate);

        return mapToResponse(updatedCandidate);
    }

    @Override
    public String deleteCandidate(Long id) {

        Candidate candidate = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id: " + id));

        repo.delete(candidate);

        return "Candidate with ID: " + id + " deleted successfully";
    }

    private CandidateResponse mapToResponse(Candidate candidate) {

        return CandidateResponse.builder()
                .id(candidate.getId())
                .voterId(candidate.getVoterId())
                .candidateName(candidate.getCandidateName())
                .partyName(candidate.getPartyName())
                .electionId(candidate.getElectionId())
                .status(candidate.getStatus())
                .build();
    }
}