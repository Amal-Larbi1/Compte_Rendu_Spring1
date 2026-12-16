package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.Reservation;
import com.example.tp_foyer1.entity.TypeChambre;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();

    Reservation retrieveReservation(String reservationId);

    //Reservation addReservation(Reservation r);

    void removeReservation(String reservationId);

    Reservation modifyReservation(Reservation reservation);
    Reservation ajouterReservation(Long idBloc, Long cinEtudiant);

    Reservation addReservation(Reservation r);
    Reservation annulerReservation(Long cinEtudiant);

    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);

    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type);


}
