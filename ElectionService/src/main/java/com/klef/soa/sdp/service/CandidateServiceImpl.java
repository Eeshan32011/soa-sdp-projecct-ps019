package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Candidate;
import com.klef.soa.sdp.repository.CandidateRepo;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepo repo;

    @Override
    public Candidate saveCandidate(Candidate candidate) {

        return repo.save(candidate);
    }

    @Override
    public Candidate getById(Long id) {

        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Candidate> getAll() {

        return repo.findAll();
    }

    @Override
    public Candidate updateCandidate(Candidate c) {

        Optional<Candidate> optional = repo.findById(c.getId());

        if(optional.isPresent()) {

            Candidate candidate = optional.get();

            candidate.setCandidateName(c.getCandidateName());
            candidate.setPartyName(c.getPartyName());
            candidate.setElectionId(c.getElectionId());

            return repo.save(candidate);
        }
        else {

            return null;
        }
    }

    @Override
    public String deleteCandidate(Long id) {

        boolean found = repo.existsById(id);

        Long displayId = id;

        if(found) {

            repo.deleteById(id);

            return "Candidate With Id: " + displayId + " deleted successfully";
        }
        else {

            return "Candidate With ID: " + displayId + " not found.";
        }
    }
}