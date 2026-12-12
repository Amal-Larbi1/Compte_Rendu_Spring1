package com.example.tp_foyer1.controller;

import com.example.tp_foyer1.entity.Bloc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.tp_foyer1.service.IBlocService;

import java.util.List;

@RestController
@RequestMapping("/bloc")
public class BlocRestController {
    @Autowired
    private IBlocService blocService;
    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        return blocService.retrieveAllBlocs();
    }
    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long bId) {
        return blocService.retrieveBloc(bId);
    }
    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc b) {
        return blocService.addBloc(b);
    }
    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long bId) {
        blocService.removeBloc(bId);
    }
    @PutMapping("/affect-chambres-a-bloc/{blocId}")
    public Bloc affecterChambresABloc(@PathVariable("blocId") Long idBloc,@RequestBody List<Long> numChambre){
        return blocService.affecterChambresABloc(numChambre, idBloc);
    }
}
