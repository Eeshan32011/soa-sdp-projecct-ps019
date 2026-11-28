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

    // Register candidate
    @Override
    public CandidateResponse saveCandidate(
            CandidateRequest request) {

        electionRepo.findById(request.getElectionId())
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Election not found with ID: "
                        + request.getElectionId()
                    )
                );

        if (repo.existsByVoterIdAndElectionId(
                request.getVoterId(),
                request.getElectionId())) {

            throw new IllegalArgumentException(
                "This voter already has a candidacy for this election"
            );
        }

        VoterResponse voter =
                voterClient.getVoterById(request.getVoterId());

        if (voter == null ||
                voter.getId() == null ||
                voter.getName() == null ||
                voter.getName().isBlank()) {

            throw new IllegalArgumentException(
                "Valid voter details could not be retrieved"
            );
        }

        Candidate candidate = Candidate.builder()
                .voterId(voter.getId())
                .candidateName(voter.getName())
                .partyName(request.getPartyName())
                .electionId(request.getElectionId())
                .status("PENDING")
                .build();

        return mapToResponse(repo.save(candidate));
    }

    // Get candidate by ID
    @Override
    public CandidateResponse getCandidateById(Long id) {

        return mapToResponse(findCandidate(id));
    }

    // Get all candidates
    @Override
    public List<CandidateResponse> getAllCandidates() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Update candidate
    @Override
    public CandidateResponse updateCandidate(
            Long id, CandidateRequest request) {

        Candidate candidate = findCandidate(id);

        candidate.setPartyName(request.getPartyName());

        return mapToResponse(repo.save(candidate));
    }

    // Delete candidate
    @Override
    public String deleteCandidate(Long id) {

        Candidate candidate = findCandidate(id);

        repo.delete(candidate);

        return "Candidate with ID: " + id
                + " deleted successfully";
    }

    // Approve candidate
    @Override
    public CandidateResponse approveCandidate(Long id) {

        Candidate candidate = findCandidate(id);

        validatePendingStatus(candidate);

        candidate.setStatus("APPROVED");

        return mapToResponse(repo.save(candidate));
    }

    // Reject candidate
    @Override
    public CandidateResponse rejectCandidate(Long id) {

        Candidate candidate = findCandidate(id);

        validatePendingStatus(candidate);

        candidate.setStatus("REJECTED");

        return mapToResponse(repo.save(candidate));
    }

    // Reusable candidate search
    private Candidate findCandidate(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Candidate not found with id: " + id
                    )
                );
    }

    // Validate candidate status
    private void validatePendingStatus(Candidate candidate) {

        if (!"PENDING".equals(candidate.getStatus())) {

            throw new IllegalArgumentException(
                "Only pending candidates can be approved or rejected."
            );
        }
    }

    // Convert entity to DTO
    private CandidateResponse mapToResponse(
            Candidate candidate) {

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