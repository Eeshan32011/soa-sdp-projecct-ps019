package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Election;

public interface ElectionService {

    // Saving Election
    Election saveElection(Election election);

    // Find Election By Id
    Election getById(Long id);

    // Get all elections
    List<Election> getAll();

    // Update Election
    Election updateElection(Election election);

    // Delete Election
    String deleteElection(Long id);
}