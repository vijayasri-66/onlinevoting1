package com.example.onlinevoting1;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VoterController {

    @Autowired
    private VoterRepository voterRepository;

    @GetMapping("/voters/all")
    public List<Voter> getAllVoters() {

        return voterRepository.findAll();
    }
}