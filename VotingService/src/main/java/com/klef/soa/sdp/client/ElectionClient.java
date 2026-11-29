package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
    name = "election-service-client",
    url = "${election.service.url}"
)
public interface ElectionClient {

    @GetMapping("/election/")
    String checkElectionService();
}