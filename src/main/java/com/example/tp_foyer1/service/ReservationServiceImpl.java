package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Reservation;
import com.example.tp_foyer1.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImpl implements IReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return List.of();
    }

    @Override
    public Reservation retrieveReservation(String reservationId) {
        return null;
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return null;
    }

    @Override
    public void removeReservation(String reservationId) {

    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return null;
    }
}
