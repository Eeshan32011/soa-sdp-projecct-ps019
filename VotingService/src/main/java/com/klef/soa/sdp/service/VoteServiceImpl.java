package com.klef.soa.sdp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;
import com.klef.soa.sdp.entity.Vote;
import com.klef.soa.sdp.repository.VoteRepo;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepo repo;

    @Override
    public VotingResponse saveVote(VotingRequest request) {

        Vote vote = Vote.builder()
                .voterId(request.getVoterId())
                .electionId(request.getElectionId())
                .candidateId(request.getCandidateId())
                .votedAt(LocalDateTime.now())
                .build();

        Vote savedVote = repo.save(vote);

        return mapToResponse(savedVote);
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
                        new RuntimeException("Vote not found with id: " + id));

        return mapToResponse(vote);
    }

    @Override
    public VotingResponse updateVote(Long id, VotingRequest request) {

        Vote vote = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Vote not found with id: " + id));

        vote.setVoterId(request.getVoterId());
        vote.setElectionId(request.getElectionId());
        vote.setCandidateId(request.getCandidateId());

        Vote updatedVote = repo.save(vote);

        return mapToResponse(updatedVote);
    }

    @Override
    public String deleteVote(Long id) {

        Vote vote = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Vote not found with id: " + id));

        repo.delete(vote);

        return "Vote with id: " + id + " deleted successfully";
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