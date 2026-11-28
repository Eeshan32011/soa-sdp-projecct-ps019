package com.klef.soa.sdp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "votesdb",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_voter_election",
            columnNames = {"voter_id", "election_id"}
        )
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "voter_id", nullable = false)
    private Long voterId;

    @Column(name = "election_id", nullable = false)
    private Long electionId;

    @Column(nullable = false)
    private Long candidateId;

    @Column(nullable = false)
    private LocalDateTime votedAt;
}