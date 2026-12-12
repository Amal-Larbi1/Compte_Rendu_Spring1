package com.example.tp_foyer1.service;

import com.example.tp_foyer1.dto.EtudiantRequestDto;
import com.example.tp_foyer1.dto.EtudiantResponseDto;
import com.example.tp_foyer1.entity.Etudiant;

import java.util.List;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();

    EtudiantResponseDto retrieveEtudiant(Long etudiantId);

    EtudiantResponseDto  addEtudiant(EtudiantRequestDto dto);

    void removeEtudiant(Long etudiantId);

    Etudiant modifyEtudiant(Etudiant etudiant);
}
