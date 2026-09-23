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

import com.klef.soa.sdp.entity.Result;
import com.klef.soa.sdp.service.ResultService;

@RestController
@RequestMapping("/result")
public class ResultController {

    @Autowired
    private ResultService service;

    @GetMapping("/")
    public String check() {

        return "Result Service is working..!!!";
    }

    @PostMapping("/addResult")
    public ResponseEntity<Result> addResult(@RequestBody Result result) {

        Result r = service.saveResult(result);

        return ResponseEntity.status(201).body(r);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Result>> displayAllResults(){

        List<Result> l = service.getAll();
        
        System.out.println("Product Service instance running on port: " + port);

        return ResponseEntity.ok(l);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id){

        Result r = service.getById(id);

        if(r != null) {

            return ResponseEntity.ok(r);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Result Id not found..!!!");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteResult(@RequestParam Long id) {

        String msg = service.deleteResult(id);

        return ResponseEntity.ok(msg);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateResult(@RequestBody Result result){

        Result r = service.updateResult(result);

        if(r != null) {

            return ResponseEntity.ok(r);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Result Id not found..!!!");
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