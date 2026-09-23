package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.CandidateRequest;
import com.klef.soa.sdp.dto.CandidateResponse;

public interface CandidateService {

	//Creating Voter as candidate
    CandidateResponse saveCandidate(CandidateRequest request);

    //Getting candidate by ID
    CandidateResponse getCandidateById(Long id);

    //Get all candidate details
    List<CandidateResponse> getAllCandidates();

    //Updating candidate details by id
    CandidateResponse updateCandidate(Long id, CandidateRequest request);

    //Delete candidate
    String deleteCandidate(Long id);
    
}