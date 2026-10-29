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

    // Only ADMIN can add a candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<CandidateResponse> saveCandidate(
            @Valid @RequestBody CandidateRequest request) {

        return new ResponseEntity<>(
                service.saveCandidate(request),
                HttpStatus.CREATED
        );
    }

    // Authenticated users can view a candidate
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponse> getCandidateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getCandidateById(id)
        );
    }

    // Authenticated users can view all candidates
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/all")
    public ResponseEntity<List<CandidateResponse>> getAllCandidates() {

        return ResponseEntity.ok(
                service.getAllCandidates()
        );
    }

    // Only ADMIN can update a candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponse> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequest request) {

        return ResponseEntity.ok(
                service.updateCandidate(id, request)
        );
    }

    // Only ADMIN can delete a candidate
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCandidate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.deleteCandidate(id)
        );
    }
}