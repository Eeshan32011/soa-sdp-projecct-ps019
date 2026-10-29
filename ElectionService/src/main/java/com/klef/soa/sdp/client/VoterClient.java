package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.soa.sdp.dto.VoterResponse;

@FeignClient(name = "VoterService")
public interface VoterClient {

    @GetMapping("/voter/display/{id}")
    VoterResponse getVoterById(@PathVariable("id") Long id);
}