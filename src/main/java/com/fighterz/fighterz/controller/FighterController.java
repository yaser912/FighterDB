package com.fighterz.fighterz.controller;

import com.fighterz.fighterz.model.Fighter;
import com.fighterz.fighterz.service.FighterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fighters")
public class FighterController {

    private final FighterService service;

    public FighterController(FighterService service) {
        this.service = service;
    }

    @GetMapping
    public List<Fighter> getAll() {
        return service.getAllFighters();
    }

    @PostMapping
    public Fighter create(@RequestBody Fighter fighter) {
        return service.saveFighter(fighter);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteFighter(id);
    }
}