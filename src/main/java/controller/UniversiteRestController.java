package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import service.IUniversiteService;

@RestController
public class UniversiteRestController {
    @Autowired
    private IUniversiteService universiteService;
}
