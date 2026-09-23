package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.ElectionRequest;
import com.klef.soa.sdp.dto.ElectionResponse;
import com.klef.soa.sdp.entity.Election;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.ElectionRepo;

@Service
public class ElectionServiceImpl implements ElectionService {

    @Autowired
    private ElectionRepo repo;

    @Override
    public ElectionResponse saveElection(ElectionRequest request) {

        Election election = Election.builder()
                .electionName(request.getElectionName())
                .description(request.getDescription())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        Election savedElection = repo.save(election);

        return mapToResponse(savedElection);
    }

    @Override
    public ElectionResponse getElectionById(Long id) {

        Election election = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Election not found with id: " + id));

        return mapToResponse(election);
    }

    @Override
    public List<ElectionResponse> getAllElections() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ElectionResponse updateElection(
            Long id,
            ElectionRequest request) {

        Election election = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Election not found with id: " + id));

        election.setElectionName(request.getElectionName());
        election.setDescription(request.getDescription());
        election.setStartTime(request.getStartTime());
        election.setEndTime(request.getEndTime());

        Election updatedElection = repo.save(election);

        return mapToResponse(updatedElection);
    }

    @Override
    public String deleteElection(Long id) {

        Election election = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Election not found with id: " + id));

        repo.delete(election);

        return "Election with ID: " + id + " deleted successfully";
    }

    private ElectionResponse mapToResponse(Election election) {

        return ElectionResponse.builder()
                .id(election.getId())
                .electionName(election.getElectionName())
                .description(election.getDescription())
                .startTime(election.getStartTime())
                .endTime(election.getEndTime())
                .build();
    }
}