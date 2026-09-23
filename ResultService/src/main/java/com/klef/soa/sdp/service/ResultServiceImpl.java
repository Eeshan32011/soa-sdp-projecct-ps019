package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Result;
import com.klef.soa.sdp.repository.ResultRepo;

@Service
public class ResultServiceImpl implements ResultService {

    @Autowired
    private ResultRepo repo;

    @Override
    public Result saveResult(Result result) {

        return repo.save(result);
    }

    @Override
    public Result getById(Long id) {

        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Result> getAll() {

        return repo.findAll();
    }

    @Override
    public Result updateResult(Result r) {

        Optional<Result> optional = repo.findById(r.getId());

        if(optional.isPresent()) {

            Result result = optional.get();

            result.setElectionId(r.getElectionId());
            result.setCandidateId(r.getCandidateId());
            result.setVoteCount(r.getVoteCount());

            return repo.save(result);
        }
        else {

            return null;
        }
    }

    @Override
    public String deleteResult(Long id) {

        boolean found = repo.existsById(id);

        Long displayId = id;

        if(found) {

            repo.deleteById(id);

            return "Result With Id: " + displayId + " deleted successfully";
        }
        else {

            return "Result With ID: " + displayId + " not found.";
        }
    }
}