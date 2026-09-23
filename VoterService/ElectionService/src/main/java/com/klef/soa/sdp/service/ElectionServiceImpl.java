package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Election;
import com.klef.soa.sdp.repository.ElectionRepo;

@Service
public class ElectionServiceImpl implements ElectionService {

    @Autowired
    private ElectionRepo repo;

    @Override
    public Election saveElection(Election election) {

        return repo.save(election);
    }

    @Override
    public Election getById(Long id) {

        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Election> getAll() {

        return repo.findAll();
    }

    @Override
    public Election updateElection(Election e) {

        Optional<Election> optional = repo.findById(e.getId());

        if(optional.isPresent()) {

            Election election = optional.get();

            election.setElectionName(e.getElectionName());
            election.setDescription(e.getDescription());
            election.setStartTime(e.getStartTime());
            election.setEndTime(e.getEndTime());
 
            return repo.save(election);
        }
        else {

            return null;
        }
    }

    @Override
    public String deleteElection(Long id) {

        boolean found = repo.existsById(id);

        Long displayId = id;

        if(found) {

            repo.deleteById(id);

            return "Election With Id: " + displayId + " deleted successfully";
        }
        else {

            return "Election With ID: " + displayId + " not found.";
        }
    }
}