package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.sdp.entity.Voter;

@Repository
public interface VoterRepo extends JpaRepository<Voter, Long>{
	
}
