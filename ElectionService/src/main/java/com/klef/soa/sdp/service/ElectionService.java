package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.ElectionRequest;
import com.klef.soa.sdp.dto.ElectionResponse;

public interface ElectionService {

	//save Election 
    ElectionResponse saveElection(ElectionRequest request);

    //Get Election Details by electionId
    ElectionResponse getElectionById(Long id);

    //Get all Election details
    List<ElectionResponse> getAllElections();

    //Update Election Details by using election Id
    ElectionResponse updateElection(Long id, ElectionRequest request);
    
    //Deleting the Election
    String deleteElection(Long id);
    
}