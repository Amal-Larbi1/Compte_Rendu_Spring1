package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

@Service
public class BlocServiceImpl implements IBlocService {
    @Autowired
    private IBlocService blocService;
}
