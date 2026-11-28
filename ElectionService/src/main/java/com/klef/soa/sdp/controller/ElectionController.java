
package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.ElectionRequest;
import com.klef.soa.sdp.dto.ElectionResponse;
import com.klef.soa.sdp.service.ElectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/election")
public class ElectionController {
	
	@GetMapping("/")
	public String check() {

	    return "Election Service is working..!!!";
	}

    @Autowired
    private ElectionService service;

    // Only ADMIN can create an election
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<ElectionResponse> saveElection(
            @Valid @RequestBody ElectionRequest request) {

        return new ResponseEntity<>(
                service.saveElection(request),
                HttpStatus.CREATED
        );
    }

    // Authenticated users can view an election
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/{id}")
    public ResponseEntity<ElectionResponse> getElectionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getElectionById(id)
        );
    }

    // Authenticated users can view all elections
    @PreAuthorize("hasAnyRole('ADMIN', 'VOTER', 'CANDIDATE')")
    @GetMapping("/all")
    public ResponseEntity<List<ElectionResponse>> getAllElections() {

        return ResponseEntity.ok(
                service.getAllElections()
        );
    }

    // Only ADMIN can update an election
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ElectionResponse> updateElection(
            @PathVariable Long id,
            @Valid @RequestBody ElectionRequest request) {

        return ResponseEntity.ok(
                service.updateElection(id, request)
        );
    }

    // Only ADMIN can delete an election
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteElection(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.deleteElection(id)
        );
    }
}
