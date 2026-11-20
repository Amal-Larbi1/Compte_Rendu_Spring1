package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Universite;

import java.util.List;

public interface IUniversiteService {
    List<Universite> retrieveAllUniversites();

    Universite retrieveUniversite(Long universiteId);

    Universite addUniversite(Universite u);

    void removeUniversite(Long universiteId);

    Universite modifyUniversite(Universite universite);

    Universite affectFoyerAUniversite(Long idFoyer,String nomUniversite);

    Universite desaffectFoyerAUniversite(Long idUniversite);
}
