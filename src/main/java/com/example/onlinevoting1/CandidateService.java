package com.example.onlinevoting1;


	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import java.util.List;

	@Service
	public class CandidateService {

	    @Autowired
	    private CandidateRepository candidateRepo;

	    @Autowired
	    private VoterService voterService;

	    // SAVE
	    public Candidate save(Candidate c) {

	        return candidateRepo.save(c);
	    }

	    // GET ALL
	    public List<Candidate> getAll() {

	        return candidateRepo.findAll();
	    }

	    // VOTE
	    public String vote(String name,
	                       String universityId,
	                       Long candidateId) {

	        if (voterService.hasVoted(universityId)) {

	            return "❌ You already voted!";
	        }

	        Candidate c = candidateRepo.findById(candidateId)
	                .orElse(null);

	        if (c == null) {

	            return "Candidate not found";
	        }

	        c.setVotes(c.getVotes() + 1);

	        candidateRepo.save(c);

	        Voter v = new Voter();

	        v.setName(name);
	        v.setUniversityId(universityId);
	        v.setCandidateId(candidateId);

	        voterService.save(v);

	        return "✅ Vote submitted successfully!";
	    }
	}

