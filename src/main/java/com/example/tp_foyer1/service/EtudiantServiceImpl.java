package com.example.tp_foyer1.service;

import com.example.tp_foyer1.dto.EtudiantRequestDto;
import com.example.tp_foyer1.dto.EtudiantResponseDto;
import com.example.tp_foyer1.entity.Etudiant;
import com.example.tp_foyer1.mapper.EtudiantMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.tp_foyer1.repository.EtudiantRepository;

import java.util.List;

@Service
public class EtudiantServiceImpl implements IEtudiantService{
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private EtudiantMapper etudiantMapper;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return List.of();
    }

    @Override
    public EtudiantResponseDto retrieveEtudiant(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable : " + etudiantId));
        return etudiantMapper.toResponseDto(etudiant);
    }

    @Override
    public EtudiantResponseDto addEtudiant(EtudiantRequestDto dto) {
        Etudiant etudiant = etudiantMapper.toEntity(dto);//requestdto temchi entité
        Etudiant saved = etudiantRepository.save(etudiant);
        return etudiantMapper.toResponseDto(saved);//entite twali responsedto
    }

    @Override
    public void removeEtudiant(Long etudiantId) {
        etudiantRepository.deleteById(etudiantId);
    }

    @Override
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
}
