package com.klef.soa.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.klef.soa.sdp.dto.VoteCountResponse;
import com.klef.soa.sdp.entity.Vote;

@Repository
public interface VoteRepo extends JpaRepository<Vote, Long> {

    // Duplicate vote prevention
    boolean existsByVoterIdAndElectionId(
            Long voterId,
            Long electionId
    );

    // Automatic candidate-wise vote counting
    @Query("""
        SELECT new com.klef.soa.sdp.dto.VoteCountResponse(
            v.candidateId,
            COUNT(v)
        )
        FROM Vote v
        WHERE v.electionId = :electionId
        GROUP BY v.candidateId
        ORDER BY COUNT(v) DESC, v.candidateId ASC
        """)
    List<VoteCountResponse> countVotesByElection(
            @Param("electionId") Long electionId
    );
}