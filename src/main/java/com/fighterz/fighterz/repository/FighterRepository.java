package com.fighterz.fighterz.repository;

import com.fighterz.fighterz.model.Fighter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FighterRepository extends JpaRepository<Fighter, Long> {
}