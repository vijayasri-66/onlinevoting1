package com.example.onlinevoting1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CandidateController {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private VoterRepository voterRepository;

    /* ================= SAVE CANDIDATE ================= */

    @PostMapping("/candidates/save")
    public String saveCandidate(

            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String electionSymbol) {

        Candidate c = new Candidate();

        c.setFirstName(firstName);
        c.setLastName(lastName);
        c.setElectionSymbol(electionSymbol);
        c.setVotes(0);

        candidateRepository.save(c);

        return "✅ Candidate Added Successfully";
    }

    /* ================= GET CANDIDATES ================= */

    @GetMapping("/candidates/selected")
    public List<Candidate> getCandidates() {

        return candidateRepository.findAll();
    }

    /* ================= VOTE ================= */

    @PostMapping("/candidates/vote")
    public String vote(

            @RequestParam String name,
            @RequestParam String universityId,
            @RequestParam Long candidateId) {

        if (voterRepository.existsByUniversityId(universityId)) {

            return "❌ You Already Voted";
        }

        Candidate candidate =
                candidateRepository.findById(candidateId).orElse(null);

        if (candidate == null) {

            return "❌ Candidate Not Found";
        }

        candidate.setVotes(candidate.getVotes() + 1);

        candidateRepository.save(candidate);

        Voter voter = new Voter();

        voter.setName(name);
        voter.setUniversityId(universityId);
        voter.setCandidateId(candidateId);

        voterRepository.save(voter);

        return "✅ Vote Submitted Successfully";
    }
}