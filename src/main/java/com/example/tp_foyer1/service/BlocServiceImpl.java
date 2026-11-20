package com.example.tp_foyer1.service;

import com.example.tp_foyer1.controller.BlocRestController;
import com.example.tp_foyer1.entity.Bloc;
import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.repository.BlocRepository;
import com.example.tp_foyer1.repository.ChambreRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@Service
public class BlocServiceImpl implements IBlocService {
    @Autowired
    private BlocRepository blocRepository;
    private ChambreRepository chambreRepository;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return List.of();
    }

    @Override
    public Bloc retrieveBloc(Long blocId) {
        return null;
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return null;
    }

    @Override
    public void removeBloc(Long blocId) {blocRepository.deleteAllById(Collections.singleton(blocId));

    }

    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return null;
    }
    @Override
    @Transactional
    public Bloc affecterChambresABloc(List<Long> numchambres, Long idBloc) {
        Bloc bloc =blocRepository.findById(idBloc).orElseThrow(()-> new EntityNotFoundException("bloc introuvable :" +idBloc
        ));
        List<Chambre>chambres = chambreRepository.findAllByNumeroChambreIn(numchambres);
        if (chambres.size() != new HashSet<>(numchambres).size()) throw new IllegalStateException("Une ou plusieurs chambres sont introuvalbes.");
        for (Chambre chambre : chambres) {
            if (chambre.getBloc() != null &&
                    !chambre.getBloc().getIdBloc().equals(idBloc))
                throw new IllegalStateException(
                        "La chambre " + chambre.getNumeroChambre()
                                + " est déjà affectée à un autre bloc."
                );
        }
        for (Chambre chambre : chambres){
            chambre.setBloc(bloc);
        }
        return bloc;
    }

}
