package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.entity.Voter;
import com.klef.soa.sdp.repository.VoterRepo;

@Service
public class VoterServiceImpl implements VoterService {

    @Autowired
    private VoterRepo repo;

    @Override
    public VoterResponse saveVoter(VoterRequest request) {

        Voter voter = Voter.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .contact(request.getContact())
                .age(request.getAge())
                .build();

        Voter savedVoter = repo.save(voter);

        return mapToResponse(savedVoter);
    }

    @Override
    public List<VoterResponse> getAll() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VoterResponse getById(Long id) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Voter not found with id: " + id));

        return mapToResponse(voter);
    }

    @Override
    public VoterResponse updateVoter(Long id, VoterRequest request) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Voter not found with id: " + id));

        voter.setName(request.getName());
        voter.setEmail(request.getEmail());
        voter.setPassword(request.getPassword());
        voter.setContact(request.getContact());
        voter.setAge(request.getAge());

        Voter updatedVoter = repo.save(voter);

        return mapToResponse(updatedVoter);
    }

    @Override
    public String deleteVoter(Long id) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Voter not found with id: " + id));

        repo.delete(voter);

        return "Voter with id: " + id + " deleted successfully";
    }

    private VoterResponse mapToResponse(Voter voter) {

        return VoterResponse.builder()
                .id(voter.getId())
                .name(voter.getName())
                .email(voter.getEmail())
                .contact(voter.getContact())
                .age(voter.getAge())
                .build();
    }
}