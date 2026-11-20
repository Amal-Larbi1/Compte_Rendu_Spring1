package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Etudiant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.tp_foyer1.repository.EtudiantRepository;

import java.util.List;

@Service
public class EtudiantServiceImpl implements IEtudiantService{
    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return List.of();
    }

    @Override
    public Etudiant retrieveEtudiant(Long etudiantId) {
        return null;
    }

    @Override
    public Etudiant addEtudiant(Etudiant e) {
        return null;
    }

    @Override
    public void removeEtudiant(Long etudiantId) {

    }

    @Override
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return null;
    }
}
