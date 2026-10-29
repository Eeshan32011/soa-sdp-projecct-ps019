
package com.klef.soa.sdp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CandidateResponse {

    private Long id;
    private Long voterId;
    private String candidateName;
    private String partyName;
    private Long electionId;
    private String status;
}
