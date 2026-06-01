package com.fighterz.fighterz.service;

import com.fighterz.fighterz.model.Fighter;
import com.fighterz.fighterz.repository.FighterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FighterService {

    private final FighterRepository repository;

    public FighterService(FighterRepository repository) {
        this.repository = repository;
    }

    public List<Fighter> getAllFighters() {
        return repository.findAll();
    }

    public Fighter saveFighter(Fighter fighter) {
        return repository.save(fighter);
    }

    public void deleteFighter(Long id) {
        repository.deleteById(id);
    }
}