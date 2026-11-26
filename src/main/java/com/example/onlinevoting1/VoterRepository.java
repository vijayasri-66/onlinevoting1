package com.example.onlinevoting1;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository
        extends JpaRepository<Voter, Long> {

    boolean existsByUniversityId(String universityId);
}