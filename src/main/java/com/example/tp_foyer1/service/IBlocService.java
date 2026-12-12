package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Bloc;

import java.util.List;

public interface IBlocService {
    List<Bloc> retrieveAllBlocs();

    Bloc retrieveBloc(Long blocId);

    Bloc addBloc(Bloc b);

    void removeBloc(Long blocId);

    Bloc modifyBloc(Bloc bloc);

    Bloc affecterChambresABloc(List<Long> numchambres, Long idBloc);
    public void listeChambresParBloc();
}
