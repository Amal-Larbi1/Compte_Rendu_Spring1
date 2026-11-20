package com.example.tp_foyer1.repository;

import com.example.tp_foyer1.entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findAllByNumeroChambreIn(List<Long> numchambres);
}