package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.sdp.entity.Candidate;

@Repository
public interface CandidateRepo extends JpaRepository<Candidate, Long>{
	
}