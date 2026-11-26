package com.example.onlinevoting1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoterService {

    @Autowired
    private VoterRepository repo;

    public boolean hasVoted(String universityId) {
        return repo.existsByUniversityId(universityId);
    }

    public void save(Voter voter) {
        repo.save(voter);
    }
}