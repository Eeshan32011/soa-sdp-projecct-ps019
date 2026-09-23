package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.service.VoterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/voter")
@CrossOrigin
public class VoterController {

    @Autowired
    private VoterService service;

    // Add Voter
    @PostMapping("/add")
    public ResponseEntity<VoterResponse> saveVoter(@Valid @RequestBody VoterRequest request) {

        VoterResponse response = service.saveVoter(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Voter By ID
    @GetMapping("/{id}")
    public ResponseEntity<VoterResponse> getById(@PathVariable Long id) {

        VoterResponse response = service.getById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get All Voters
    @GetMapping("/all")
    public ResponseEntity<List<VoterResponse>> getAll() {

        List<VoterResponse> response = service.getAll();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Update Voter
    @PutMapping("/{id}")
    public ResponseEntity<VoterResponse> updateVoter(@PathVariable Long id, @Valid @RequestBody VoterRequest request) {

        VoterResponse response = service.updateVoter(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Delete Voter
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVoter(
            @PathVariable Long id) {

        String response = service.deleteVoter(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}