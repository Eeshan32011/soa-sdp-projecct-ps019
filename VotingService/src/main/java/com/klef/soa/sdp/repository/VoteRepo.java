package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.sdp.entity.Vote;

@Repository
public interface VoteRepo extends JpaRepository<Vote, Long> {

    boolean existsByVoterIdAndElectionId(
        Long voterId,
        Long electionId
    );
}