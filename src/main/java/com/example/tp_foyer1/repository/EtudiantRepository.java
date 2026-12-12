package com.example.tp_foyer1.repository;

import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    @Query("SELECT e " +
            "FROM Etudiant e " +
            "WHERE e.ecole = ?1 " +
            "AND e.dateNaissance > ?2")
    List<Etudiant> trouverEtudiant(String ecole, Date date);

    Etudiant findByCin(Long cinEtudiant);//or declare Optional<Etudiant>

    //methods by keyword

    //List<Etudiant> findAllByEcoleAndDateNaissanceBefore(String ecole, LocalDate dateNaissance);
}
