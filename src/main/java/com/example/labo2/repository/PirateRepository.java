package com.example.labo2.repository;

import com.example.labo2.domain.entity.Pirate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PirateRepository extends JpaRepository<Pirate, UUID> {

    Pirate getPiratesById(UUID id);
}
