package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.entity.Voter;

public interface VoterService {

    VoterResponse saveVoter(VoterRequest voter);

    VoterResponse getById(Long id);

    List<VoterResponse> getAll();
 
    VoterResponse updateVoter(Long id, VoterRequest voter);

    String deleteVoter(Long id);
    
    VoterResponse userLogin(LoginRequest request);
    
    UserDetails loadUserByUsername(String username); 
} 