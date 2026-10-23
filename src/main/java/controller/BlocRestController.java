package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import service.IBlocService;

@RestController
public class BlocRestController {
    @Autowired
    private IBlocService blocService;
}
