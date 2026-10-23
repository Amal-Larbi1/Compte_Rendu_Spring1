package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UniversiteServiceImpl implements IUniversiteService {
    @Autowired
    private IUniversiteService universiteService;
}
