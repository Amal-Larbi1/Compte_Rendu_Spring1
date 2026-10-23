package service;

import entity.Chambre;

import java.util.List;

public interface IChambreService {
    public List<Chambre> retriveAllchambres();
    public Chambre retriveChambre(Long ChambreID);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long chambreId);
    public Chambre modifyChambre(Chambre chambre);
}
