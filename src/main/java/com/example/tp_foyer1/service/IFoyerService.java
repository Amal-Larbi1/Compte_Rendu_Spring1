package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Foyer;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IFoyerService  {
    List<Foyer> retrieveAllFoyers();

    Foyer retrieveFoyer(Long foyerId);

    Foyer addFoyer(Foyer f);

    void removeFoyer(Long foyerId);

    Foyer modifyFoyer(Foyer foyer);


    Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, Long idUniversite);
}
