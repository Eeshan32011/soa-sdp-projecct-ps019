package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Result;

public interface ResultService {

    // Saving Result
    Result saveResult(Result result);

    // Find Result By Id
    Result getById(Long id);

    // Get all results
    List<Result> getAll();

    // Update Result
    Result updateResult(Result result);

    // Delete Result
    String deleteResult(Long id);
}