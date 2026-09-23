package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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

import com.klef.soa.sdp.entity.Vote;
import com.klef.soa.sdp.service.VoteService;

@RestController
@RequestMapping("/vote")
public class VoteController {

    @Autowired
    private VoteService service;

    @GetMapping("/")
    public String check() {

        return "Voting Service is working..!!!";
    }

    @PostMapping("/cast")
    public ResponseEntity<Vote> castVote(@RequestBody Vote vote) {

        Vote v = service.saveVote(vote);

        return ResponseEntity.status(201).body(v);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Vote>> displayAllVotes(){
    	
    	System.out.println("Product Service instance running on port: " + port);

    	
        List<Vote> l = service.getAll();

        return ResponseEntity.ok(l);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id){

        Vote v = service.getById(id);

        if(v != null) {

            return ResponseEntity.ok(v);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Vote Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteVote(@RequestParam Long id) {

        String msg = service.deleteVote(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateVote(@RequestBody Vote vote){

        Vote v = service.updateVote(vote);

        if(v != null) {

            return ResponseEntity.ok(v);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Vote Id not found..!!!");
        }
    }
    @Value("${server.port}")
    private String port;

    @GetMapping("/instance")
    public String instance()
    {
    return "Product Service instance running on port: " + port;
    }
}