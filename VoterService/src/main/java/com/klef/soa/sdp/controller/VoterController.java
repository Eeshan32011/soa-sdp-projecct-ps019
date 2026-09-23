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

import com.klef.soa.sdp.entity.Voter;
import com.klef.soa.sdp.service.VoterService;

@RestController
@RequestMapping("/voter")
public class VoterController {

    @Autowired
    private VoterService service;

    @GetMapping("/")
    public String check() {

        return "Voter Service is working..!!!";
    }

    @PostMapping("/addVoter")
    public ResponseEntity<Voter> addVoter(@RequestBody Voter voter) {

        Voter v = service.saveVoter(voter);

        return ResponseEntity.status(201).body(v);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Voter>> displayAllVoters(){

        List<Voter> l = service.getAll();

        return ResponseEntity.ok(l);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id){

        Voter v = service.getById(id);

        if(v != null) {

            return ResponseEntity.ok(v);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Voter Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteVoter(@RequestParam Long id){

        String msg = service.deleteVoter(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateVoter(@RequestBody Voter voter){

        Voter v = service.updateVoter(voter);

        if(v != null) {

            return ResponseEntity.ok(v);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Voter Id not found..!!!");
        }
    }
}