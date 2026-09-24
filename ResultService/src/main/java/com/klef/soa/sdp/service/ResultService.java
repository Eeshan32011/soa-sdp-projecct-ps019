package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.ResultRequest;
import com.klef.soa.sdp.dto.ResultResponse;

public interface ResultService {

    // Saving Result
    ResultResponse saveResult(ResultRequest request);

    // Find Result By Id
    ResultResponse getById(Long id);

    // Get all results
    List<ResultResponse> getAll();

    // Update Result
    ResultResponse updateResult(Long id, ResultRequest request);

    // Delete Result
    String deleteResult(Long id);
}