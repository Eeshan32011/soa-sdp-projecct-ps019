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

import org.springframework.security.crypto.password.PasswordEncoder;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.entity.Role;
import com.klef.soa.sdp.entity.Voter;
import com.klef.soa.sdp.repository.VoterRepo;
import com.klef.soa.sdp.security.JwtUtil;

@ExtendWith(MockitoExtension.class)
public class VoterServiceImplTest {

    @Mock
    private VoterRepo repo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private VoterServiceImpl service;

    private Voter voter;
    private VoterRequest request;

    @BeforeEach
    public void setData() {

        voter = Voter.builder()
                .id(1L)
                .name("Surendra")
                .email("surendra@gmail.com")
                .password("encodedPassword")
                .contact("9876543210")
                .age(21)
                .role(Role.VOTER)
                .build();

        request = new VoterRequest();
        request.setName("Surendra");
        request.setEmail("surendra@gmail.com");
        request.setPassword("12345");
        request.setContact("9876543210");
        request.setAge(21);
        request.setRole("VOTER");
    }

    @Test
    public void testcase1() {
        assertNotNull(voter);
    }

    @Test
    public void testcase2() {

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        when(repo.save(any(Voter.class)))
                .thenReturn(voter);

        VoterResponse response = service.saveVoter(request);

        assertNotNull(response);
    }

    @Test
    public void testcase3() {

        when(repo.save(any(Voter.class)))
                .thenReturn(voter);

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        VoterResponse response = service.saveVoter(request);

        assertEquals("Surendra", response.getName());
    }

    @Test
    public void testcase4() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        VoterResponse response = service.getById(1L);

        assertEquals("surendra@gmail.com",
                response.getEmail());
    }

    @Test
    public void testcase5() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        VoterResponse response = service.getById(1L);

        assertEquals(21, response.getAge());
    }

    @Test
    public void testcase6() {

        when(repo.findAll())
                .thenReturn(Arrays.asList(voter));

        assertEquals(1,
                service.getAll().size());
    }

    @Test
    public void testcase7() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        when(repo.save(any(Voter.class)))
                .thenReturn(voter);

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        VoterResponse response =
                service.updateVoter(1L, request);

        assertNotNull(response);
    }

    @Test
    public void testcase8() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        String msg = service.deleteVoter(1L);

        assertTrue(msg.contains("deleted"));
    }

    @Test
    public void testcase9() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        VoterResponse response =
                service.getById(1L);

        assertNotEquals("admin@gmail.com",
                response.getEmail());
    }

    @Test
    public void testcase10() {

        when(repo.findById(1L))
                .thenReturn(Optional.of(voter));

        VoterResponse response =
                service.getById(1L);

        assertFalse(response.getAge() < 18);
    }
}