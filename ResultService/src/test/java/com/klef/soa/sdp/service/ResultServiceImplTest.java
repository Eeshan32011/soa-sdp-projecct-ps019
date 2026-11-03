package com.klef.soa.sdp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klef.soa.sdp.dto.ResultRequest;
import com.klef.soa.sdp.dto.ResultResponse;
import com.klef.soa.sdp.entity.Result;
import com.klef.soa.sdp.repository.ResultRepo;

@ExtendWith(MockitoExtension.class)
public class ResultServiceImplTest
{

    @Mock
    private ResultRepo repo;

    @InjectMocks
    private ResultServiceImpl service;

    private Result result;
    private ResultRequest request;

    @BeforeEach
    public void setData()
    {
        result = Result.builder()
                .id(1L)
                .electionId(101L)
                .candidateId(201L)
                .voteCount(500)
                .build();

        request = new ResultRequest();
        request.setElectionId(101L);
        request.setCandidateId(201L);
        request.setVoteCount(500);
    }

    @Test
    public void testcase1()
    {
        assertNotNull(result);
    }

    @Test
    public void testcase2()
    {
        when(repo.save(any(Result.class))).thenReturn(result);

        ResultResponse response = service.saveResult(request);

        assertNotNull(response);
    }

    @Test
    public void testcase3()
    {
        when(repo.save(any(Result.class))).thenReturn(result);

        ResultResponse response = service.saveResult(request);

        assertEquals(101L, response.getElectionId());
    }

    @Test
    public void testcase4()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));

        ResultResponse response = service.getById(1L);

        assertEquals(201L, response.getCandidateId());
    }

    @Test
    public void testcase5()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));

        ResultResponse response = service.getById(1L);

        assertEquals(500, response.getVoteCount());
    }

    @Test
    public void testcase6()
    {
        when(repo.findAll()).thenReturn(Arrays.asList(result));

        assertEquals(1, service.getAll().size());
    }

    @Test
    public void testcase7()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));
        when(repo.save(any(Result.class))).thenReturn(result);

        ResultResponse response =
                service.updateResult(1L, request);

        assertNotNull(response);
    }

    @Test
    public void testcase8()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));

        String msg = service.deleteResult(1L);

        assertTrue(msg.contains("deleted"));
    }

    @Test
    public void testcase9()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));

        ResultResponse response = service.getById(1L);

        assertNotEquals(999L, response.getCandidateId());
    }

    @Test
    public void testcase10()
    {
        when(repo.findById(1L)).thenReturn(Optional.of(result));

        ResultResponse response = service.getById(1L);

        assertFalse(response.getVoteCount() < 0);
    }
}