package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.sdp.entity.Voter;
import java.util.List;
import java.util.Optional;


@Repository
public interface VoterRepo extends JpaRepository<Voter, Long>{
	
	Optional<Voter> findByEmail(String email);
}