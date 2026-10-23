package controller;

import entity.Chambre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.IChambreService;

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
}
