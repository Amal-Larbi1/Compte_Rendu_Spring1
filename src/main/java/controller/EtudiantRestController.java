package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import service.IEtudiantService;

@RestController
public class EtudiantRestController {
    @Autowired
    private IEtudiantService etudiantService;
}
