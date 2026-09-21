package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Voter;
import com.klef.soa.sdp.repository.VoterRepo;

@Service
public class VoteServiceImpl implements VoteService {

	@Autowired
    private VoterRepo repo;

    @Override
    public Voter saveVoter(Voter voter) {

        return repo.save(voter);
    }

    @Override
    public Voter getById(Long id) {

        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Voter> getAll() {

        return repo.findAll();
    }

    @Override
    public Voter updateUser(Voter v) {

        Optional<Voter> optional = repo.findById(v.getId());

        if(optional.isPresent()) {

            Voter voter = optional.get();

            voter.setName(v.getName());
            voter.setEmail(v.getEmail());
            voter.setPassword(v.getPassword());
            voter.setContact(v.getContact());
            voter.setAge(v.getAge());

            return repo.save(voter);
        }
        else {

            return null;
        }
    }

    @Override
    public String deleteUser(Long id) {

        boolean found = repo.existsById(id);
        Long displayId = id;

        if(found) {

            repo.deleteById(id);
            return "Voter With Id: " + displayId + " deleted successfully";
        }
        else {

            return "Voter With ID: " + displayId + " not found.";
        }
    }
}