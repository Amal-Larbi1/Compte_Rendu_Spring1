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
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String reservationId) {
        return reservationRepository.findById(Long.valueOf(reservationId))
                .orElseThrow(() ->
                        new IllegalArgumentException("Reservation introuvable"));
    }

    @Override
    public void removeReservation(String reservationId) {
        reservationRepository.deleteById(Long.valueOf(reservationId));

    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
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
        return reservationRepository.save(r);
    }

    @Override
    public Reservation annulerReservation(Long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);

        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant introuvable");
        }

        Reservation reservation = etudiant.getReservations().stream()
                .filter(Reservation::isEstValide)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Aucune réservation valide pour cet étudiant"));

        reservation.setEstValide(false);

        reservation.getEtudiants().remove(etudiant);
        etudiant.getReservations().remove(reservation);

        reservationRepository.save(reservation);
        etudiantRepository.save(etudiant);

        return reservation;
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
            LocalDate date = new java.sql.Date(anneeUniversite.getTime())
                    .toLocalDate();

        return reservationRepository.findAll().stream()
                .filter(r -> r.getAnneeUniversitaire() != null
                        && r.getAnneeUniversitaire().getYear() == date.getYear())
                .filter(r -> r.getEtudiants() != null
                        && r.getEtudiants().stream().anyMatch(e ->
                        e.getEcole() != null
                                && e.getEcole().equals(nomUniversite)))
                .collect(Collectors.toList());
    }
    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
            LocalDate dateActuelle = LocalDate.now();

            int debut = dateActuelle.getMonthValue() >= 9
                    ? dateActuelle.getYear()
                    : dateActuelle.getYear() - 1;

            return chambreRepository.findAll().stream()

                    .filter(c -> c.getTypeC() == type)

                    .filter(c -> c.getBloc() != null
                            && c.getBloc().getFoyer() != null
                            && c.getBloc().getFoyer().getUniversite() != null
                            && c.getBloc().getFoyer().getUniversite()
                            .getNomUniversite().equals(nomUniversite))

                    .filter(c -> c.getReservations().stream()
                            .noneMatch(r -> r.isEstValide()
                                    && r.getAnneeUniversitaire() != null
                                    && r.getAnneeUniversitaire().getYear() == debut))

                    .collect(Collectors.toList());;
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
