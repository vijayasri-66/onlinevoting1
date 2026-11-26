package com.example.onlinevoting1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NominationService {

    @Autowired
    private NominationRepository repo;

    public Nomination save(Nomination n) {
        return repo.save(n);
    }

    public List<Nomination> getAll() {
        return repo.findAll();
    }

    public Nomination getById(Long id) {
        return repo.findById(id).orElse(null);
    }
}