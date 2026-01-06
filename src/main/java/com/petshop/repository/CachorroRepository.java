package com.petshop.repository;

import com.petshop.model.Cachorro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CachorroRepository extends JpaRepository<Cachorro, UUID> {
}
