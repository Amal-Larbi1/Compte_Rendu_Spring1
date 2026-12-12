package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.*;
import com.example.tp_foyer1.repository.BlocRepository;
import com.example.tp_foyer1.repository.ChambreRepository;
import com.example.tp_foyer1.repository.EtudiantRepository;
import com.example.tp_foyer1.repository.ReservationRepository;
import com.sun.jdi.connect.IllegalConnectorArgumentsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationServiceImpl implements IReservationService {
    @Autowired
    ReservationRepository reservationRepository;
    @Autowired
    ChambreRepository chambreRepository;
    @Autowired
    BlocRepository blocRepository;
    @Autowired
    EtudiantRepository etudiantRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return List.of();
    }

    @Override
    public Reservation retrieveReservation(String reservationId) {
        return null;
    }

    @Override
    public void removeReservation(String reservationId) {

    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return null;
    }

    @Override
    public Reservation ajouterReservation(Long idBloc, Long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new IllegalArgumentException("Bloc introuvable : " + idBloc));
        Etudiant etudiant=etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null){
            throw new IllegalArgumentException("Etudiant introuvale : " + cinEtudiant);
        }
        final String anneUniversitaire = calculerAnneeUniversitaire(LocalDate.now());

        List<Chambre> chambresBloc = chambreRepository.trouverParBloc(idBloc);
        for (Chambre c : chambresBloc) {
            for (Reservation r : c.getReservations()){
                if (r.getEtudiants().contains(etudiant)){
                    throw new RuntimeException("L'etudiant a deja une " + "reservation dans ce bloc");
                }
            }
        }
        Chambre chambreDisponible = bloc.getChambres().stream()
                .filter(c -> nbReservations(c,anneUniversitaire) < capacite(c.getTypeC()))
                .findFirst()
                .orElseThrow(()-> new IllegalStateException("Aucune chambre disponible dans ce bloc"));
        Reservation reservation = new Reservation();
        reservation.setIdReservation(chambreDisponible.getNumeroChambre() + "-" + bloc.getNomBloc() + "-" + anneUniversitaire +"-" + cinEtudiant);
        reservation.setAnneeUniversitaire(LocalDate.parse(anneUniversitaire));
        reservation.setEstValide(true);
        reservation.getEtudiants().add(etudiant);
        chambreDisponible.getReservations().add(reservation);
        chambreRepository.save(chambreDisponible);
        return reservation;
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return null;
    }

    private String calculerAnneeUniversitaire(LocalDate date) {
        int debut = date.getMonthValue() >= 9 ? date.getYear() : date.getYear()-1;
        return debut + "-" + (debut+1);
    }
    //private Long nbReservations(Chambre chambre, String anneUniversitaire){
       // return chambre.getReservations().stream()
               // .filter(Reservation r -> anneUniversitaire.equals(r.getAnneUniversitaire));
    //}

    private long nbReservations(Chambre chambre, String anneeUniversitaire) {
        return chambre.getReservations().stream()
                .filter(r -> anneeUniversitaire.equals(r.getAnneeUniversitaire()))
                .count();
    }
    private int capacite (TypeChambre type){
        return switch(type){
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };

    }


}
