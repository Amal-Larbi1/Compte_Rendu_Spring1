package com.example.tp_foyer1.mapper;

import com.example.tp_foyer1.dto.EtudiantRequestDto;
import com.example.tp_foyer1.dto.EtudiantResponseDto;
import com.example.tp_foyer1.entity.Etudiant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {
    @Mapping(target = "idEtudiant", ignore = true)//ignore c'est un boolean par défaut reçoit false
    @Mapping(target = "reservations", ignore = true)
    Etudiant toEntity(EtudiantRequestDto dto);//5ater 7acthi b dto validé
    EtudiantResponseDto toResponseDto(Etudiant etudiant);
    default java.sql.Date toSqlDate(LocalDate date) {
        return date == null ? null : java.sql.Date.valueOf(date);
    }
}
