
package com.klef.soa.sdp.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VoterResponse {

    private Long id;
    private String name;
    private String email;
    private String contact;
    private int age;
    private String role;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String token;
}
