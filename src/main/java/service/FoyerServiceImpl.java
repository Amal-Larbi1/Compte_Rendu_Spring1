package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FoyerServiceImpl implements IFoyerService {
    @Autowired
    private IFoyerService foyerService;
}
