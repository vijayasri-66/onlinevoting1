package com.example.onlinevoting1;



	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import java.util.List;

	@Service
	public class AdminService {

	    @Autowired
	    private ElectionRepository repo;

	    // CREATE ELECTION
	    public void createElection(Election e) {
	        e.setStatus("CREATED");
	        repo.save(e);
	    }

	    // GET ALL ELECTIONS
	    public List<Election> getAllElections() {
	        return repo.findAll();
	    }

	    // DELETE ELECTION  ✅ FIXED
	    public void deleteElection(Long id) {
	        repo.deleteById(id);
	    }

	    // CLOSE ELECTION (UPDATE STATUS) ✅ FIXED
	    public void closeElection(Long id) {
	        Election e = repo.findById(id).orElse(null);

	        if (e != null) {
	            e.setStatus("CLOSED");
	            repo.save(e);
	        }
	    }
	}

