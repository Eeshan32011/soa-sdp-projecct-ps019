package com.klef.soa.sdp.controller;

import java.util.List;
import com.klef.soa.sdp.dto.ElectionResultResponse;
import com.klef.soa.sdp.service.ResultCalculationService;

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

import com.klef.soa.sdp.dto.ResultRequest;
import com.klef.soa.sdp.dto.ResultResponse;
import com.klef.soa.sdp.service.ResultService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/result")
public class ResultController {
	
	@Autowired
	private ResultCalculationService calculationService;
	
	@GetMapping("/calculate")
	public ResponseEntity<ElectionResultResponse> calculateResult(
	        @RequestParam Long electionId) {

	    return ResponseEntity.ok(
	        calculationService.calculateResult(electionId)
	    );
	}

    @Autowired
    private ResultService service;

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String check() {

        return "Result Service is working..!!!";
    }

    @PostMapping("/addResult")
    public ResponseEntity<ResultResponse> addResult(
            @Valid @RequestBody ResultRequest request) {

        ResultResponse response = service.saveResult(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<ResultResponse>> displayAllResults() {

        List<ResultResponse> list = service.getAll();

        System.out.println("Result Service running on port: " + port);

        return ResponseEntity.ok(list);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayById(@RequestParam Long id) {

        ResultResponse response = service.getById(id);

        if(response != null) {

            return ResponseEntity.ok(response);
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
    public ResponseEntity<?> updateResult(
            @RequestParam Long id,
            @Valid @RequestBody ResultRequest request) {

        ResultResponse response = service.updateResult(id, request);

        if(response != null) {

            return ResponseEntity.ok(response);
        }
        else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Result Id not found..!!!");
        }
    }
}