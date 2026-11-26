package com.example.onlinevoting1;
  import org.springframework.data.jpa.repository.JpaRepository;

	public interface CandidateRepository extends JpaRepository<Candidate, Long> {
	}

