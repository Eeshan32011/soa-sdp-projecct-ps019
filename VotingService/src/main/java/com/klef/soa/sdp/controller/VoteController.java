package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;
import com.klef.soa.sdp.service.VoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/vote")
public class VoteController {

    @Autowired
    private VoteService service;

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String check() {

        return "Voting Service is working..!!!";
    }

    @PostMapping("/cast")
    public ResponseEntity<VotingResponse> castVote(
            @Valid @RequestBody VotingRequest request) {

        VotingResponse response = service.saveVote(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<VotingResponse>> displayAllVotes() {

        System.out.println("Voting Service running on port: " + port);

        List<VotingResponse> list = service.getAll();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id) {

        VotingResponse response = service.getById(id);

        if(response != null) {

            return ResponseEntity.ok(response);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Vote Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteVote(@RequestParam Long id) {

        String msg = service.deleteVote(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateVote(
            @RequestParam Long id,
            @Valid @RequestBody VotingRequest request) {

        VotingResponse response = service.updateVote(id, request);

        if(response != null) {

            return ResponseEntity.ok(response);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Vote Id not found..!!!");
        }
    }

    @GetMapping("/instance")
    public String instance() {

        return "Voting Service instance running on port: " + port;
    }
}