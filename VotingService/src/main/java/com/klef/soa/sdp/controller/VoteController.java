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
import com.klef.soa.sdp.dto.VoteCountResponse;
import com.klef.soa.sdp.repository.VoteRepo;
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

    @Autowired
    private VoteRepo repo;

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String check() {

        return "Voting Service is working..!!!";
    }

    @GetMapping("/check-election-service")
    public ResponseEntity<String> checkElectionService() {

        try {

            return ResponseEntity.ok(
                electionClient.checkElectionService()
            );

        } catch (FeignException ex) {

            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Election Service is unavailable.");
        }
    }

    @PostMapping("/cast")
    public ResponseEntity<VotingResponse> castVote(
            @Valid @RequestBody VotingRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.saveVote(request));
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<VotingResponse>> displayAllVotes() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/display")
    public ResponseEntity<VotingResponse> displayById(
            @RequestParam Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/instance")
    public String instance() {

        return "Voting Service instance running on port: " + port;
    }

    // New automatic vote count API
    @GetMapping("/counts")
    public ResponseEntity<List<VoteCountResponse>> getVoteCounts(
            @RequestParam Long electionId) {

        if (electionId <= 0) {

            throw new IllegalArgumentException(
                "Election ID must be positive"
            );
        }

        return ResponseEntity.ok(
            repo.countVotesByElection(electionId)
        );
    }
}