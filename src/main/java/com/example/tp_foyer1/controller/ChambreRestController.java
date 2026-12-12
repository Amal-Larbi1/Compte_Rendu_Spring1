package com.example.tp_foyer1.controller;

import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.TypeChambre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.tp_foyer1.service.IChambreService;

import java.util.List;

@RestController
@RequestMapping("/chambre")
public class ChambreRestController {
    @Autowired
    private IChambreService chambreService;
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres(){
        List<Chambre> listChambres= chambreService.retriveAllchambres();
        return listChambres;
    }
    @GetMapping("/retieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chId){
        Chambre chambre =chambreService.retriveChambre(chId);
        return chambre;
    }
    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c){
        Chambre chambre =chambreService.addChambre(c);
        return chambre;
    }
    @DeleteMapping("/remove-chambre")
    public void removeChambre(@PathVariable("chambre-id") Long chId){
        chambreService.removeChambre(chId);
    }
    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c){
        Chambre chambre=chambreService.modifyChambre(c);
        return chambre;
    }
    @GetMapping("/getChambrePArNomUniversite/{nomUniv}")
    public List<Chambre> getChambreParNomUniversité(
            @PathVariable("nomUniv") String nomUniversite){
        return chambreService.trouverChambreParNomUniversitaire(nomUniversite);
    }
    @GetMapping("/getChambreParBlocAndType/{blocid}/{typec}")
    public List<Chambre> getChambreParBlocAndType(
            @PathVariable("blocid") Long idBloc,
            @PathVariable("typec") TypeChambre typeC) {

        return chambreService.trouverChambreParBlocEtType(idBloc, typeC);
    }
}
