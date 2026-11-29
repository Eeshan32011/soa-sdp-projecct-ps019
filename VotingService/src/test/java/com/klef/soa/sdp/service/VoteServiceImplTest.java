package com.klef.soa.sdp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

import com.klef.soa.sdp.dto.VotingRequest;
import com.klef.soa.sdp.dto.VotingResponse;
import com.klef.soa.sdp.entity.Vote;
import com.klef.soa.sdp.repository.VoteRepo;
import com.klef.soa.sdp.exception.DuplicateVoteException;
import com.klef.soa.sdp.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class VoteServiceImplTest {

    @Mock
    private VoteRepo repo;

    @InjectMocks
    private VoteServiceImpl service;

    private VotingRequest request;
    private Vote vote;

    @BeforeEach
    void setUp() {

        request = new VotingRequest();

        request.setVoterId(1L);
        request.setElectionId(1L);
        request.setCandidateId(1L);

        vote = Vote.builder()
                .id(1L)
                .voterId(1L)
                .electionId(1L)
                .candidateId(1L)
                .votedAt(LocalDateTime.now())
                .build();
    }

    // Test 1: Successfully cast a vote

    @Test
    void testSaveVoteSuccess() {

        when(repo.existsByVoterIdAndElectionId(1L, 1L))
                .thenReturn(false);

        when(repo.saveAndFlush(any(Vote.class)))
                .thenReturn(vote);

        VotingResponse response = service.saveVote(request);

        assertThat(response).isNotNull();

        assertThat(response.getId()).isEqualTo(1L);

        assertThat(response.getVoterId()).isEqualTo(1L);

        assertThat(response.getElectionId()).isEqualTo(1L);

        assertThat(response.getCandidateId()).isEqualTo(1L);

        verify(repo, times(1))
                .saveAndFlush(any(Vote.class));
    }

    // Test 2: Prevent duplicate voting

    @Test
    void testDuplicateVote() {

        when(repo.existsByVoterIdAndElectionId(1L, 1L))
                .thenReturn(true);

        assertThatThrownBy(() -> service.saveVote(request))
                .isInstanceOf(DuplicateVoteException.class)
                .hasMessage(
                    "You have already voted in this election."
                );

        verify(repo, never())
                .saveAndFlush(any(Vote.class));
    }

    // Test 3: Retrieve vote by ID

    @Test
    void testGetVoteById() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(vote));

        VotingResponse response = service.getById(1L);

        assertThat(response).isNotNull();

        assertThat(response.getId()).isEqualTo(1L);

        assertThat(response.getVoterId()).isEqualTo(1L);
    }

    // Test 4: Vote not found

    @Test
    void testVoteNotFound() {

        when(repo.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // Test 5: Retrieve all votes

    @Test
    void testGetAllVotes() {

        when(repo.findAll())
                .thenReturn(List.of(vote));

        List<VotingResponse> response = service.getAll();

        assertThat(response).hasSize(1);

        assertThat(response.get(0).getId())
                .isEqualTo(1L);
    }

    // Test 6: No votes available

    @Test
    void testGetAllVotesEmpty() {

        when(repo.findAll())
                .thenReturn(List.of());

        List<VotingResponse> response = service.getAll();

        assertThat(response).isEmpty();
    }

    // Test 7: Prevent vote modification

    @Test
    void testUpdateVoteNotAllowed() {

        assertThatThrownBy(
                () -> service.updateVote(1L, request)
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("Submitted votes cannot be modified.");

        verifyNoInteractions(repo);
    }

    // Test 8: Prevent vote deletion

    @Test
    void testDeleteVoteNotAllowed() {

        assertThatThrownBy(
                () -> service.deleteVote(1L)
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("Submitted votes cannot be deleted.");

        verifyNoInteractions(repo);
    }
}