package com.example.tp_foyer1.service;

import com.example.tp_foyer1.entity.Chambre;
import com.example.tp_foyer1.entity.TypeChambre;

import java.util.List;

public interface IChambreService {
    public List<Chambre> retriveAllchambres();
    public Chambre retriveChambre(Long ChambreID);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long chambreId);
    public Chambre modifyChambre(Chambre chambre);
    public List<Chambre> trouverChambreParNomUniversitaire(String nomUniversiatire);
    public List<Chambre> trouverChambreParBlocandType(Long idBloc, TypeChambre typeC);

    List<Chambre> trouverChambreParBlocEtType(Long idBloc, TypeChambre typeC);
}
