package com.petshop.repository;

import com.petshop.model.Gato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GatoRepository extends JpaRepository<Gato, UUID> {
}
