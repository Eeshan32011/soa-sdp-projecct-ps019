package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.ResultRequest;
import com.klef.soa.sdp.dto.ResultResponse;
import com.klef.soa.sdp.entity.Result;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.ResultRepo;

@Service
public class ResultServiceImpl implements ResultService {

    @Autowired
    private ResultRepo repo;

    @Override
    public ResultResponse saveResult(ResultRequest request) {

        Result result = Result.builder()
                .electionId(request.getElectionId())
                .candidateId(request.getCandidateId())
                .voteCount(request.getVoteCount())
                .build();

        Result savedResult = repo.save(result);

        return mapToResponse(savedResult);
    }

    @Override
    public List<ResultResponse> getAll() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ResultResponse getById(Long id) {

        Result result = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Result not found with id: " + id));

        return mapToResponse(result);
    }

    @Override
    public ResultResponse updateResult(Long id, ResultRequest request) {

        Result result = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Result not found with id: " + id));

        result.setElectionId(request.getElectionId());
        result.setCandidateId(request.getCandidateId());
        result.setVoteCount(request.getVoteCount());

        Result updatedResult = repo.save(result);

        return mapToResponse(updatedResult);
    }

    @Override
    public String deleteResult(Long id) {

        Result result = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Result not found with id: " + id));

        repo.delete(result);

        return "Result with id: " + id + " deleted successfully";
    }

    private ResultResponse mapToResponse(Result result) {

        return ResultResponse.builder()
                .id(result.getId())
                .electionId(result.getElectionId())
                .candidateId(result.getCandidateId())
                .voteCount(result.getVoteCount())
                .build();
    }
}