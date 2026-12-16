package com.example.tp_foyer1.dto;

import com.example.tp_foyer1.entity.TypeChambre;
import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class ReservationResponseDto {

    private String idReservation;

    private Date anneeUniversitaire;

    private boolean estValide;

    private Long numeroChambre;

    private TypeChambre typeC;

    private String nomBloc;

    private List<String> etudiants;
}