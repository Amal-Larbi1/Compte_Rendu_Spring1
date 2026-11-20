package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Universite;
import com.example.tp_foyer1.repository.UniversiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversiteServiceImpl implements IUniversiteService {
    @Autowired
    private UniversiteRepository universiteRepository;

    @Override
    public List<Universite> retrieveAllUniversites() {
        return List.of();
    }

    @Override
    public Universite retrieveUniversite(Long universiteId) {
        return null;
    }

    @Override
    public Universite addUniversite(Universite u) {
        return null;
    }

    @Override
    public void removeUniversite(Long universiteId) {

    }

    @Override
    public Universite modifyUniversite(Universite universite) {
        return null;
    }

    @Override
    public Universite affectFoyerAUniversite(Long idFoyer, String nomUniversite) {
        return null;
    }

    @Override
    public Universite desaffectFoyerAUniversite(Long idUniversite) {
        return null;
    }
}
