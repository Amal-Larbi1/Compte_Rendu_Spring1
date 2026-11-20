package com.example.tp_foyer1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tp_foyer1.entity.Foyer;
import org.springframework.stereotype.Repository;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> { }