package com.example.tp_foyer1.service;

import com.example.tp_foyer1.controller.BlocRestController;
import com.example.tp_foyer1.entity.Bloc;
import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.repository.BlocRepository;
import com.example.tp_foyer1.repository.ChambreRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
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
        return blocRepository.save(b);
    }

    @Override
    public void removeBloc(Long blocId) {blocRepository.deleteAllById(Collections.singleton(blocId));

    }

    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return blocRepository.save(bloc);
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
    @Scheduled(cron="*/15 * * * * * ")

    public void listeChambresParBloc() {

        List<Bloc> blocs =blocRepository.findAll();
        if(!blocs.isEmpty())
            for (Bloc bloc :blocs){
                log.info("Bloc => {} ayant une capacité {}", bloc.getNomBloc(), bloc.getCapaciteBloc());
                if (bloc.getChambres()==null || bloc.getChambres().isEmpty())
                    log.info("Pas de chambre disponible dans ce bloc");
                else{
                    log.info("La liste des chambres pour ce bloc :");
                    bloc.getChambres().forEach(chambre -> {
                        log.info("NumChambre: " + chambre.getNumeroChambre() + "type " + chambre.getTypeC());
                    });

                }
                log.info("********************");
            }
        else{
            log.info("Aucun bloc enregistré dans la base de données");
        }

        /*blocRepository.findAll().forEach(bloc -> {

            log.info("Bloc => {} ayant une capacité {}",
                    bloc.getNomBloc(), bloc.getCapaciteBloc());

            if (bloc.getChambres() == null || bloc.getChambres().isEmpty()) {
                log.info("Pas de chambre disponible dans ce bloc");
            } else {
                bloc.getChambres().forEach(chambre ->
                        log.info("NumChambre: {} type: {}",
                                chambre.getNumeroChambre(),
                                chambre.getTypeC())
                );
            }

            log.info("********************");
        });*/


    };

}
