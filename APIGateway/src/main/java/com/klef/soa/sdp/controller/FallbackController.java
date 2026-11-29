package com.klef.soa.sdp.controller;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @RequestMapping("/voter")
    public ResponseEntity<Map<String, Object>> voterFallback() {

        return fallbackResponse("Voter Service");
    }

    @RequestMapping("/election")
    public ResponseEntity<Map<String, Object>> electionFallback() {

        return fallbackResponse("Election Service");
    }

    @RequestMapping("/candidate")
    public ResponseEntity<Map<String, Object>> candidateFallback() {

        return fallbackResponse("Candidate Service");
    }

    @RequestMapping("/voting")
    public ResponseEntity<Map<String, Object>> votingFallback() {

        return fallbackResponse("Voting Service");
    }

    @RequestMapping("/result")
    public ResponseEntity<Map<String, Object>> resultFallback() {

        return fallbackResponse("Result Service");
    }

    private ResponseEntity<Map<String, Object>> fallbackResponse(
            String serviceName) {

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("timestamp", Instant.now().toString());
        response.put("status", 503);
        response.put("error", "Service Unavailable");
        response.put("service", serviceName);

        response.put(
            "message",
            serviceName + " is temporarily unavailable."
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(response);
    }
}