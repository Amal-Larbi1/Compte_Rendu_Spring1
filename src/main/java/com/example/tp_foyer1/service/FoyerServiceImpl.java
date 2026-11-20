package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Foyer;
import com.example.tp_foyer1.repository.FoyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoyerServiceImpl implements IFoyerService {
    @Autowired
    private FoyerRepository foyerRepository;

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return List.of();
    }

    @Override
    public Foyer retrieveFoyer(Long foyerId) {
        return null;
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return null;
    }

    @Override
    public void removeFoyer(Long foyerId) {

    }

    @Override
    public Foyer modifyFoyer(Foyer foyer) {
        return null;
    }
}
