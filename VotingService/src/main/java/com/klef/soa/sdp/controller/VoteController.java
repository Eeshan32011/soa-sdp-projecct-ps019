package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.client.ElectionClient;
import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;
import com.klef.soa.sdp.service.VoteService;

import feign.FeignException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/vote")
public class VoteController {

    @Autowired
    private ElectionClient electionClient;

    @Autowired
    private VoteService service;

    @Value("${server.port}")
    private String port;

    // Voting Service health check
    @GetMapping("/")
    public String check() {

        return "Voting Service is working..!!!";
    }

    // OpenFeign inter-service communication
    @GetMapping("/check-election-service")
    public ResponseEntity<String> checkElectionService() {

        try {

            String response =
                    electionClient.checkElectionService();

            return ResponseEntity.ok(response);

        } catch (FeignException ex) {

            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Election Service is unavailable.");
        }
    }

    // Cast a vote
    @PostMapping("/cast")
    public ResponseEntity<VotingResponse> castVote(
            @Valid @RequestBody VotingRequest request) {

        VotingResponse response = service.saveVote(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Display all votes
    @GetMapping("/displayall")
    public ResponseEntity<List<VotingResponse>> displayAllVotes() {

        return ResponseEntity.ok(service.getAll());
    }

    // Display vote by ID
    @GetMapping("/display")
    public ResponseEntity<VotingResponse> displayById(
            @RequestParam Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    // Service instance information
    @GetMapping("/instance")
    public String instance() {

        return "Voting Service instance running on port: " + port;
    }
}