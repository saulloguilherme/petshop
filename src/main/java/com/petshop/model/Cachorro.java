package com.petshop.model;

import jakarta.persistence.Entity;

@Entity
public class Cachorro extends Animal {

    private Boolean precisaPassear;

    @Override
    public String emitirSom() {
        return "Au Au!";
    }
}
