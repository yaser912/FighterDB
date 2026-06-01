package com.fighterz.fighterz.model;

import jakarta.persistence.*;

@Entity
public class Fighter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String division;
    private int wins;
    private int losses;

    // Constructors
    public Fighter() {}

    public Fighter(String name, String division, int wins, int losses) {
        this.name = name;
        this.division = division;
        this.wins = wins;
        this.losses = losses;
    }

    // Getters & Setters
    public String getName() { 
    	return name; 
    	}
    
    public void setName(String name) { 
    	this.name = name; 
    	}
}