package com.example.tp_foyer1.controller;

import com.example.tp_foyer1.dto.EtudiantRequestDto;
import com.example.tp_foyer1.dto.EtudiantResponseDto;
import com.example.tp_foyer1.entity.Etudiant;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.tp_foyer1.service.IEtudiantService;

import java.util.List;

@RestController
public class EtudiantRestController {
    @Autowired
    private IEtudiantService etudiantService;
    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }
    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public EtudiantResponseDto retrieveEtudiant(@PathVariable("etudiant-id") Long eId) {
        return etudiantService.retrieveEtudiant(eId);
    }
    @PostMapping("/add-etudiant")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDto addEtudiant(@Valid @RequestBody EtudiantRequestDto dto) {
        return etudiantService.addEtudiant(dto);
    }
    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long eId) {
        etudiantService.removeEtudiant(eId);
    }
    @PutMapping("/modify-etudiant")
    public Etudiant modifyEtudiant(@RequestBody Etudiant e) {
        return etudiantService.modifyEtudiant(e);
    }
}
