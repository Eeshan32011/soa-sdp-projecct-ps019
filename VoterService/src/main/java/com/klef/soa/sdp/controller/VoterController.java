package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.service.VoterService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/voter")
@CrossOrigin("*")
public class VoterController {

    @Autowired
    private VoterService service;

    @GetMapping("/")
    public String home() {
        return "Voter Service Project";
    }

    @GetMapping("/test")
    public String test() {
        return "Test API Call";
    }

    @PostMapping("/add")
    public ResponseEntity<VoterResponse> saveVoter(
            @Valid @RequestBody VoterRequest request) {

        return new ResponseEntity<>(
                service.saveVoter(request),
                HttpStatus.CREATED
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/displayall")
    public ResponseEntity<List<VoterResponse>> getAllVoters() {

        return ResponseEntity.ok(service.getAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','VOTER','CANDIDATE')")
    @GetMapping("/display/{id}")
    public ResponseEntity<VoterResponse> getVoterById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE')")
    @PutMapping("/update/{id}")
    public ResponseEntity<VoterResponse> updateVoter(
            @PathVariable Long id,
            @Valid @RequestBody VoterRequest request) {

        return ResponseEntity.ok(
                service.updateVoter(id, request)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteVoter(
            @PathVariable Long id) {

        service.deleteVoter(id);

        return ResponseEntity.ok(
                "Voter deleted successfully."
        );
    }

    @PostMapping("/login")
    public ResponseEntity<VoterResponse> voterLogin(
            @Valid @RequestBody LoginRequest request) {

        VoterResponse response = service.userLogin(request);

        return ResponseEntity.ok(response);
    }
}