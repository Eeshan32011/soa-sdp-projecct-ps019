package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.entity.Election;
import com.klef.soa.sdp.service.ElectionService;

@RestController
@RequestMapping("/election")
public class ElectionController {

    @Autowired
    private ElectionService service;

    @GetMapping("/")
    public String check() {

        return "Election Service is working..!!!";
    }

    @PostMapping("/addElection")
    public ResponseEntity<Election> addElection(@RequestBody Election election) {

        Election e = service.saveElection(election);

        return ResponseEntity.status(201).body(e);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Election>> displayAllElections(){

        List<Election> l = service.getAll();

        return ResponseEntity.ok(l);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id){

        Election e = service.getById(id);

        if(e != null) {

            return ResponseEntity.ok(e);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Election Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteElection(@RequestParam Long id) {

        String msg = service.deleteElection(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateElection(@RequestBody Election election){

        Election e = service.updateElection(election);

        if(e != null) {

            return ResponseEntity.ok(e);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Election Id not found..!!!");
        }
    }
}