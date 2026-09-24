package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.VoterRequest;
import com.klef.soa.sdp.dto.VoterResponse;
import com.klef.soa.sdp.entity.Voter;
import com.klef.soa.sdp.exception.UnauthorizedException;
import com.klef.soa.sdp.repository.VoterRepo;
import com.klef.soa.sdp.security.JwtUtil;

@Service
public class VoterServiceImpl implements VoterService {

    private final VoterRepo repo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public VoterServiceImpl(
            VoterRepo repo,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {

        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public VoterResponse saveVoter(VoterRequest request) {

        Voter voter = Voter.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .contact(request.getContact())
                .age(request.getAge())
                .role(request.getRole() != null
                        ? com.klef.soa.sdp.entity.Role.valueOf(
                                request.getRole().toUpperCase())
                        : com.klef.soa.sdp.entity.Role.VOTER)
                .build();

        Voter savedVoter = repo.save(voter);

        return mapToResponse(savedVoter);
    }

    @Override
    public List<VoterResponse> getAll() {

        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VoterResponse getById(Long id) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter not found with id: " + id));

        return mapToResponse(voter);
    }

    @Override
    public VoterResponse updateVoter(
            Long id,
            VoterRequest request) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter not found with id: " + id));

        voter.setName(request.getName());
        voter.setEmail(request.getEmail());
        voter.setPassword(
                passwordEncoder.encode(request.getPassword()));
        voter.setContact(request.getContact());
        voter.setAge(request.getAge());

        if (request.getRole() != null) {
            voter.setRole(
                    com.klef.soa.sdp.entity.Role.valueOf(
                            request.getRole().toUpperCase()));
        }

        Voter updatedVoter = repo.save(voter);

        return mapToResponse(updatedVoter);
    }

    @Override
    public String deleteVoter(Long id) {

        Voter voter = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter not found with id: " + id));

        repo.delete(voter);

        return "Voter with id: " + id
                + " deleted successfully";
    }

    private VoterResponse mapToResponse(Voter voter) {

        return VoterResponse.builder()
                .id(voter.getId())
                .name(voter.getName())
                .email(voter.getEmail())
                .contact(voter.getContact())
                .age(voter.getAge())
                .role(voter.getRole().name())
                .build();
    }

    private VoterResponse mapToResponseWithToken(
            Voter voter,
            String token) {

        return VoterResponse.builder()
                .id(voter.getId())
                .name(voter.getName())
                .email(voter.getEmail())
                .contact(voter.getContact())
                .age(voter.getAge())
                .role(voter.getRole().name())
                .token(token)
                .build();
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        Voter voter = repo.findByEmail(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Voter not found with email: "
                                        + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(voter.getEmail())
                .password(voter.getPassword())
                .authorities(
                        new SimpleGrantedAuthority(
                                "ROLE_" +
                                voter.getRole().name()))
                .build();
    }

    @Override
    public VoterResponse userLogin(LoginRequest request) {

        Voter voter = repo.findByEmail(request.getEmail())
                .filter(foundVoter ->
                        passwordEncoder.matches(
                                request.getPassword(),
                                foundVoter.getPassword()))
                .orElseThrow(() ->
                        new UnauthorizedException(
                                "Invalid Email or Password"));

        UserDetails userDetails =
                loadUserByUsername(voter.getEmail());

        String token =
                jwtUtil.generateToken(userDetails);

        return mapToResponseWithToken(voter, token);
    }
}