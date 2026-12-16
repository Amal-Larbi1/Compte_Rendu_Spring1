package com.example.tp_foyer1.mapper;

import com.example.tp_foyer1.dto.ReservationResponseDto;
import com.example.tp_foyer1.entity.Etudiant;
import com.example.tp_foyer1.entity.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "chambre.numeroChambre",
            target = "numeroChambre")

    @Mapping(source = "chambre.typeC",
            target = "typeC")

    @Mapping(source = "chambre.bloc.nomBloc",
            target = "nomBloc")

    @Mapping(source = "etudiants",
            target = "etudiants")
    ReservationResponseDto toResponseDto(Reservation reservation);

    // Conversion d'un étudiant en "Nom Prénom"
    default String etudiantToString(Etudiant etudiant) {
        if (etudiant == null) {
            return null;
        }

        return etudiant.getNomEt() + " " + etudiant.getPrenomEt();
    }
}