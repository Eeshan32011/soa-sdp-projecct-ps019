package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @PostMapping("/add")
    public ResponseEntity<CandidateResponse> saveCandidate(
            @Valid @RequestBody CandidateRequest request) {

        return new ResponseEntity<>(
                service.saveCandidate(request),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponse> getCandidateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getCandidateById(id)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<CandidateResponse>> getAllCandidates() {

        return ResponseEntity.ok(
                service.getAllCandidates()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponse> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequest request) {

        return ResponseEntity.ok(
                service.updateCandidate(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCandidate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.deleteCandidate(id)
        );
    }
}