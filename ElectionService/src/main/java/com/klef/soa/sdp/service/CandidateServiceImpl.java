package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.CandidateRequest;
import com.klef.soa.sdp.dto.CandidateResponse;
import com.klef.soa.sdp.entity.Candidate;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.CandidateRepo;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepo repo;

    @Override
    public CandidateResponse saveCandidate(CandidateRequest request) {

        Candidate candidate = Candidate.builder()
                .candidateName(request.getCandidateName())
                .partyName(request.getPartyName())
                .electionId(request.getElectionId())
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
            Long id,
            CandidateRequest request) {

        Candidate candidate = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id: " + id));

        candidate.setCandidateName(request.getCandidateName());
        candidate.setPartyName(request.getPartyName());
        candidate.setElectionId(request.getElectionId());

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
                .candidateName(candidate.getCandidateName())
                .partyName(candidate.getPartyName())
                .electionId(candidate.getElectionId())
                .build();
    }
}