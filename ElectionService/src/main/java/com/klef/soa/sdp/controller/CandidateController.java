package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.klef.soa.sdp.entity.Candidate;
import com.klef.soa.sdp.service.CandidateService;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private CandidateService service;

    @GetMapping("/")
    public String check() {

        return "Candidate Service is working..!!!";
    }

    @PostMapping("/addCandidate")
    public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate) {

        Candidate c = service.saveCandidate(candidate);

        return ResponseEntity.status(201).body(c);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Candidate>> displayAllCandidates(){

        List<Candidate> l = service.getAll();

        return ResponseEntity.ok(l);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id){

        Candidate c = service.getById(id);

        if(c != null) {

            return ResponseEntity.ok(c);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Candidate Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCandidate(@RequestParam Long id) {

        String msg = service.deleteCandidate(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCandidate(@RequestBody Candidate candidate){

        Candidate c = service.updateCandidate(candidate);

        if(c != null) {

            return ResponseEntity.ok(c);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Candidate Id not found..!!!");
        }
    }
}