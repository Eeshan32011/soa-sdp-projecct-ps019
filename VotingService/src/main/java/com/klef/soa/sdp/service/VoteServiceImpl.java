package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Vote;
import com.klef.soa.sdp.repository.VoteRepo;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepo repo;

    @Override
    public Vote saveVote(Vote vote) {

        return repo.save(vote);
    }

    @Override
    public Vote getById(Long id) {

        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Vote> getAll() {

        return repo.findAll();
    }

    @Override
    public Vote updateVote(Vote v) {

        Optional<Vote> optional = repo.findById(v.getId());

        if(optional.isPresent()) {

            Vote vote = optional.get();

            vote.setVoterId(v.getVoterId());
            vote.setElectionId(v.getElectionId());
            vote.setCandidateId(v.getCandidateId());
            vote.setVotedAt(v.getVotedAt());

            return repo.save(vote);
        }
        else {

            return null;
        }
    }

    @Override
    public String deleteVote(Long id) {

        boolean found = repo.existsById(id);

        if(found) {

            repo.deleteById(id);
            return "Vote With Id: " + id + " deleted successfully";
        }
        else {

            return "Vote With ID: " + id + " not found.";
        }
    }
}