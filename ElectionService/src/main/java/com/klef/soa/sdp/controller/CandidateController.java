package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.CandidateRequest;
import com.klef.soa.sdp.dto.CandidateResponse;
import com.klef.soa.sdp.service.CandidateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private CandidateService service;

    // Health check
    @GetMapping("/")
    public String check() {

        return "Candidate API is working..!!!";
    }

    // Register candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<CandidateResponse> saveCandidate(
            @Valid @RequestBody CandidateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.saveCandidate(request));
    }

    // Get candidate by ID
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponse> getCandidateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            service.getCandidateById(id)
        );
    }

    // Get all candidates
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/all")
    public ResponseEntity<List<CandidateResponse>> getAllCandidates() {

        return ResponseEntity.ok(
            service.getAllCandidates()
        );
    }

    // Update candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponse> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequest request) {

        return ResponseEntity.ok(
            service.updateCandidate(id, request)
        );
    }

    // Approve candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/approve")
    public ResponseEntity<CandidateResponse> approveCandidate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            service.approveCandidate(id)
        );
    }

    // Reject candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/reject")
    public ResponseEntity<CandidateResponse> rejectCandidate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            service.rejectCandidate(id)
        );
    }

    // Delete candidate
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCandidate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            service.deleteCandidate(id)
        );
    }
}