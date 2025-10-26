package com.example.bankservice.repository;

import com.example.bankservice.entitie.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte,Integer> {
}
