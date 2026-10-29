
package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.soa.sdp.entity.Candidate;

public interface CandidateRepo extends JpaRepository<Candidate, Long> {

    boolean existsByVoterIdAndElectionId(Long voterId, Long electionId);
}
