package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Bloc;
import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.Reservation;
import com.example.tp_foyer1.entity.TypeChambre;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.example.tp_foyer1.repository.ChambreRepository;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


@Service
@Slf4j
public class ChambreServiceImpl implements  IChambreService{
    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public List<Chambre> retriveAllchambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retriveChambre(Long ChambreID) {
        return chambreRepository.findById(ChambreID).get();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> trouverChambreParNomUniversitaire(String nomUniversiatire) {
        return chambreRepository.trouverChambreParNomUniversitaire(nomUniversiatire);
    }

    @Override
    public List<Chambre> trouverChambreParBlocandType(Long idBloc, TypeChambre typeC) {
        return chambreRepository.trouverChambreParBlocEtType(idBloc, typeC);
    }

    @Override
    public List<Chambre> trouverChambreParBlocEtType(Long idBloc, TypeChambre typeC) {
        return List.of();
    }
    @Scheduled(cron = "0 */5 * * * *")
    public void pourcentageChambreParTypeChambre() {

        List<Chambre> chambres = chambreRepository.findAll();

        int total = chambres.size();

        log.info("Nombre total des chambre : {}", total);

        if (total == 0) {
            return;
        }

        for (TypeChambre type : TypeChambre.values()) {

            long nombre = chambres.stream()
                    .filter(c -> c.getTypeC() == type)
                    .count();

            double pourcentage = (nombre * 100.0) / total;

            log.info("Le pourcentage des chambres pour le type {} est égal à {}",
                    type, pourcentage);
        }
    }
    @Scheduled(cron = "0 */5 * * * *")
    public void nbPlacesDisponibleParChambreAnneeEnCours() {

        // Récupérer toutes les chambres
        List<Chambre> chambres = chambreRepository.findAll();

        // Récupérer l'année actuelle
        int anneeActuelle = LocalDate.now().getYear();

        // Parcourir toutes les chambres
        for (Chambre chambre : chambres) {

            // Déterminer la capacité selon le type de chambre
            int capacite = 0;

            switch (chambre.getTypeC()) {

                case SIMPLE:
                    capacite = 1;
                    break;

                case DOUBLE:
                    capacite = 2;
                    break;

                case TRIPLE:
                    capacite = 3;
                    break;
            }

            // Compter les étudiants réservés
            int nbEtudiants = 0;

            for (Reservation reservation : chambre.getReservations()) {

                if (reservation.getAnneeUniversitaire() != null
                        && reservation.getAnneeUniversitaire().getYear() == anneeActuelle
                        && reservation.isEstValide()) {

                    nbEtudiants += reservation.getEtudiants().size();
                }
            }

            // Calculer les places disponibles
            int placesDisponibles = capacite - nbEtudiants;

            // Afficher le résultat
            if (placesDisponibles == 0) {

                log.info("La chambre {} {} est complete",
                        chambre.getTypeC(),
                        chambre.getNumeroChambre());

            } else {

                log.info("Le nombre de place disponible pour la chambre {} {} est {}",
                        chambre.getTypeC(),
                        chambre.getNumeroChambre(),
                        placesDisponibles);
            }
        }
    }
}
