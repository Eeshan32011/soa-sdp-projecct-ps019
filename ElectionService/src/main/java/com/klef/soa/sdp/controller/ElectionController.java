package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.ElectionRequest;
import com.klef.soa.sdp.dto.ElectionResponse;
import com.klef.soa.sdp.service.ElectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/election")
public class ElectionController {

    @Autowired
    private ElectionService service;

    @PostMapping("/add")
    public ResponseEntity<ElectionResponse> saveElection(
            @Valid @RequestBody ElectionRequest request) {

        return new ResponseEntity<>(
                service.saveElection(request),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ElectionResponse> getElectionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getElectionById(id)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<ElectionResponse>> getAllElections() {

        return ResponseEntity.ok(
                service.getAllElections()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ElectionResponse> updateElection(
            @PathVariable Long id,
            @Valid @RequestBody ElectionRequest request) {

        return ResponseEntity.ok(
                service.updateElection(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteElection(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.deleteElection(id)
        );
    }
}