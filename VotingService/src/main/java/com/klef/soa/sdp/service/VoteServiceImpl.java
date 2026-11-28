package com.klef.soa.sdp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;
import com.klef.soa.sdp.entity.Vote;
import com.klef.soa.sdp.exception.DuplicateVoteException;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.VoteRepo;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepo repo;

    @Override
    public VotingResponse saveVote(VotingRequest request) {

        boolean alreadyVoted =
                repo.existsByVoterIdAndElectionId(
                        request.getVoterId(),
                        request.getElectionId()
                );

        if (alreadyVoted) {
            throw new DuplicateVoteException(
                "You have already voted in this election."
            );
        }

        Vote vote = Vote.builder()
                .voterId(request.getVoterId())
                .electionId(request.getElectionId())
                .candidateId(request.getCandidateId())
                .votedAt(LocalDateTime.now())
                .build();

        try {

            Vote savedVote = repo.saveAndFlush(vote);

            return mapToResponse(savedVote);

        } catch (DataIntegrityViolationException ex) {

            Throwable cause = ex;

            while (cause != null) {

                if (cause instanceof ConstraintViolationException) {

                    ConstraintViolationException violation =
                        (ConstraintViolationException) cause;

                    if ("uk_voter_election".equalsIgnoreCase(
                            violation.getConstraintName())) {

                        throw new DuplicateVoteException(
                            "You have already voted in this election."
                        );
                    }
                }

                cause = cause.getCause();
            }

            throw ex;
        }
    }

    @Override
    public List<VotingResponse> getAll() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VotingResponse getById(Long id) {

        Vote vote = repo.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Vote not found with id: " + id
                    )
                );

        return mapToResponse(vote);
    }

    @Override
    public VotingResponse updateVote(
            Long id, VotingRequest request) {

        throw new IllegalArgumentException(
            "Submitted votes cannot be modified."
        );
    }

    @Override
    public String deleteVote(Long id) {

        throw new IllegalArgumentException(
            "Submitted votes cannot be deleted."
        );
    }

    private VotingResponse mapToResponse(Vote vote) {

        return VotingResponse.builder()
                .id(vote.getId())
                .voterId(vote.getVoterId())
                .electionId(vote.getElectionId())
                .candidateId(vote.getCandidateId())
                .votedAt(vote.getVotedAt())
                .build();
    }
}