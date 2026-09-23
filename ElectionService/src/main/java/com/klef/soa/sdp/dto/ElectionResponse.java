package com.klef.soa.sdp.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ElectionResponse {

    private Long id;
    private String electionName;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
}