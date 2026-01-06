package com.petshop.model;

import jakarta.persistence.Entity;

@Entity
public class Gato extends Animal{

    private Boolean usaCaixaAreia;

    @Override
    public String emitirSom() {
        return "Miau!";
    }
}
