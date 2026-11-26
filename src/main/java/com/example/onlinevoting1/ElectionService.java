package com.example.onlinevoting1;



	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import java.util.List;

	@Service
	public class ElectionService {

	    @Autowired
	    private ElectionRepository electionRepository;

	    public List<Election> getAll() {
	        return electionRepository.findAll();
	    }

	    public Election save(Election election) {
	        return electionRepository.save(election);
	    }
	}