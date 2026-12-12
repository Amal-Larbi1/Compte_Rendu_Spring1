package com.example.tp_foyer1.repository;

import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findAllByNumeroChambreIn(List<Long> numchambres);

    @Query("SELECT c " +
            " FROM Chambre c " +
            "WHERE c.bloc.foyer.universite.nomUniversite = : nomUniversite")

    List<Chambre> trouverChambreParNomUniversitaire(@Param("nomUniversite")String nomUniversite);
    //méthode par keyword
    List<Chambre> findAllByBlocFoyerUniversiteNomUniversite(String nomUniversite);
    @Query("SELECT c " +
            "FROM Chambre c " +
            "WHERE c.bloc.idBloc = ?1 " +
            "AND c.typeC = ?2")
    List<Chambre> trouverChambreParBlocEtType(Long idBloc, TypeChambre typeC);
    List<Chambre> findAllByBlocIdBlocAndTypeC(Long blocIdBloc, TypeChambre typeC);
    @Query("SELECT c " + "FROM Chambre c "+ "WHERE c.bloc.idBloc= ?1")
    List<Chambre> trouverParBloc(Long idBloc);

}
