package com.example.onlinevoting1;



	import jakarta.persistence.*;

	@Entity
	public class Voter {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    @Column(unique = true)
	    private String universityId;

	    private Long candidateId;

	    public Long getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getUniversityId() {
	        return universityId;
	    }

	    public void setUniversityId(String universityId) {
	        this.universityId = universityId;
	    }

	    public Long getCandidateId() {
	        return candidateId;
	    }

	    public void setCandidateId(Long candidateId) {
	        this.candidateId = candidateId;
	    }
	}

