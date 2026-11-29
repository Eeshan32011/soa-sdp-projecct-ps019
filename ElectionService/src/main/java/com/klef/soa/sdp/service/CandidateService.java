package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.CandidateRequest;
import com.klef.soa.sdp.dto.CandidateResponse;

public interface CandidateService {

    CandidateResponse saveCandidate(
            CandidateRequest request);

    CandidateResponse getCandidateById(Long id);

    List<CandidateResponse> getAllCandidates();

    CandidateResponse updateCandidate(
            Long id, CandidateRequest request);

    String deleteCandidate(Long id);

    CandidateResponse approveCandidate(Long id);

    CandidateResponse rejectCandidate(Long id);
}