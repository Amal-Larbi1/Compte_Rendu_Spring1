package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Foyer;
import com.example.tp_foyer1.entity.Universite;
import com.example.tp_foyer1.repository.FoyerRepository;
import com.example.tp_foyer1.repository.UniversiteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoyerServiceImpl implements IFoyerService {
    @Autowired
    private FoyerRepository foyerRepository;
    @Autowired
    private UniversiteRepository universiteRepository;
    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer retrieveFoyer(Long foyerId) {
        return foyerRepository.findById(foyerId).get();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public void removeFoyer(Long foyerId) {
        foyerRepository.deleteById(foyerId);
    }

    @Override
    public Foyer modifyFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }
    @Override
    @Transactional
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer,Long idUniversite){
        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new IllegalStateException(
                        "Universite introuvable avec l'ID :" + idUniversite));
        if(universite.getFoyer() !=null)
            throw new IllegalStateException("L'Universite " + idUniversite +"est deja associee a un foyer."
            );
        if(foyer.getBloc() != null)
            foyer.getBloc().forEach(bloc -> bloc.setFoyer(foyer));
        Foyer savedFoyer = foyerRepository.save(foyer);
        universite.setFoyer(savedFoyer);
        return savedFoyer;

    }
}
